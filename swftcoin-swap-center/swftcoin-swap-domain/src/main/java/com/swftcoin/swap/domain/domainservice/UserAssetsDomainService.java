package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.UserAssetsInfoRepository;
import com.swftcoin.swap.infrastructure.converter.RateConverter;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserAssetsDomainService {


    @Autowired
    private UserAssetsInfoRepository userAssetsInfoRepository;
    @Autowired
    private CoinDomainService coinDomainService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private ApplicationUtils applicationUtils;
    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    /**
     * 查询碎币兑换列表
     * @param userLoginDO
     * @return
     */
    public List<UserAssetsInfoDO> queryScatterAvailableList(UserLoginDO userLoginDO) {
        String scatterLimitAmt = swapApplicationUtils.getScatterLimitAmt();

        List<UserAssetsInfoDO> list = new ArrayList<>();
        //查询用户所有资产
        List<UserAssetsInfoDO> userAssetsInfoList = userAssetsInfoRepository.find(userLoginDO);
        Map<String, UserAssetsInfoDO> userAssetsInfoMap = userAssetsInfoList.stream()
                .filter(x -> !x.getCoinCode().equals(Constants.COIN_CODE_SWFTC))
                .filter(x -> NumberValidationUtils.compare(x.getAvailableAmount(), "0") > 0)
                .collect(Collectors.toMap(UserAssetsInfoDO::getCoinCode, Function.identity()));

        //过滤不支持兑换的币种
        Map<String, CoinDO> coinListMap = coinDomainService.findAvailableMap();

        userAssetsInfoMap.forEach((k, v) ->{
            if(coinListMap.containsKey(k)){
                CoinDO depositCoinCode = new CoinDO(k);
                String usdtRedisVal = redisUtil.get(depositCoinCode.getTransferCoinCode() + "to" + "USDT");
                String swftcRedisVal = redisUtil.get(depositCoinCode.getTransferCoinCode() + "to" + "SWFTC");

                //新汇率
                String usdtRedisValNew = RateUtils.getNewRate(depositCoinCode.getTransferCoinCode(), "USDT");
                String swftcRedisValNew = RateUtils.getNewRate(depositCoinCode.getTransferCoinCode(), "SWFTC");
                if(RateUtils.checkRate(usdtRedisVal, usdtRedisValNew, "0.05", depositCoinCode.getTransferCoinCode(), "USDT")){
                    usdtRedisVal = usdtRedisValNew;
                }
                if(RateUtils.checkRate(swftcRedisVal, swftcRedisValNew, "0.05", depositCoinCode.getTransferCoinCode(), "SWFTC")){
                    swftcRedisVal = swftcRedisValNew;
                }

                //是否符合要求
                if(!ObjectUtil.isEmpty(usdtRedisVal) && !ObjectUtil.isEmpty(swftcRedisVal)){
                    JSONObject usdtDepth = JSON.parseObject(usdtRedisVal).getJSONObject("depth");
                    JSONObject swftcDepth = JSON.parseObject(swftcRedisVal).getJSONObject("depth");

                    try {
                        Optional.ofNullable(usdtDepth)
                                .filter(x -> !ObjectUtil.isEmpty(swftcDepth))
                                .filter(x -> !CollectionUtils.isEmpty(usdtDepth.getJSONArray("10"))
                                        && !CollectionUtils.isEmpty(swftcDepth.getJSONArray("10")) )
                                .ifPresent(x ->{
                                    String usdtRate = usdtDepth.getJSONArray("10").getString(1);
                                    String swftcRate = swftcDepth.getJSONArray("10").getString(1);

                                    String usdtAmt = NumberValidationUtils.multiply(v.getAvailableAmount(), usdtRate, Constants.NUMBER_6);
                                    String swftcAmt = NumberValidationUtils.multiply(v.getAvailableAmount(), swftcRate, Constants.NUMBER_6);

                                    if(NumberValidationUtils.compare(usdtAmt, "0") > 0
                                            && NumberValidationUtils.compare(swftcAmt, "0") > 0
                                            && NumberValidationUtils.compare(usdtAmt, scatterLimitAmt) <= 0){

                                        v.setUsdtAmount(usdtAmt);
                                        v.setSwftcAmount(swftcAmt);
                                        list.add(v);
                                    }
                                });
                    } catch (Exception e) {
                        log.error("queryScatterAvailableList has error", e);
                    }
                }
            }
        });
        return list;
    }
}
