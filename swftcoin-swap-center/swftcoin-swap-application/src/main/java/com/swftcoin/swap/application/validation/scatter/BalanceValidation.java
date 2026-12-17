package com.swftcoin.swap.application.validation.scatter;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.ScatterOrderDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.repository.UserAssetsInfoRepository;
import com.swftcoin.swap.infrastructure.utils.RateUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.SwapApplicationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Order(1)
public class BalanceValidation implements ScatterSwapValidation{

    @Autowired
    private UserAssetsInfoRepository userAssetsInfoRepository;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;


    @Override
    public void verify(List<ScatterOrderDO> scatterOrderDOList) {
        BusinessException.thorwExceptionIfTrue(CollectionUtils.isEmpty(scatterOrderDOList), ResponseErrorCodeEnum.PARAMS_NOT_NULL);

        //查询用户所有资产
        List<UserAssetsInfoDO> userAssetsInfoDOList = userAssetsInfoRepository.find(scatterOrderDOList.get(0).getUserDO());
        Map<String, UserAssetsInfoDO> userAssetsInfoDOMap = userAssetsInfoDOList.stream()
                .collect(Collectors.toMap(UserAssetsInfoDO::getCoinCode, Function.identity()));

        String totalUsdtAmt = "0";
        for (ScatterOrderDO scatterOrderDO : scatterOrderDOList) {
            UserAssetsInfoDO userAssetsInfoDO = userAssetsInfoDOMap.get(scatterOrderDO.getDepositCoinCodeString());
                    BusinessException.thorwExceptionIfTrue(
                            ObjectUtil.isEmpty(userAssetsInfoDO),
                            ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                    );

            //校验可用余额
            if(NumberValidationUtils.compare(scatterOrderDO.getDepositCoinAmt(), userAssetsInfoDO.getAvailableAmount()) > 0){
                throw new BusinessException(ResponseErrorCodeEnum.INSUFFICIENT_ACCOUNT_BALANCE);
            }

            //是否超过限额
            String usdtRedisVal = redisUtil.get(scatterOrderDO.getDepositCoinCode().getTransferCoinCode() + "to" + "USDT");
            String newRate = RateUtils.getNewRate(
                    scatterOrderDO.getDepositCoinCode().getTransferCoinCode(),
                    "USDT"
            );
            if(RateUtils.checkRate(usdtRedisVal, newRate, "0.05", scatterOrderDO.getDepositCoinCode().getTransferCoinCode(), "USDT")){
                usdtRedisVal = newRate;
            }
            BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(usdtRedisVal), ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

            JSONObject usdtDepth = JSON.parseObject(usdtRedisVal).getJSONObject("depth");
            BusinessException.thorwExceptionIfTrue(
                    ObjectUtil.isEmpty(usdtDepth) || CollectionUtils.isEmpty(usdtDepth.getJSONArray("10"))
                    , ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
            );

            String usdtRate = usdtDepth.getJSONArray("10").getString(1);
            String usdtAmt = NumberValidationUtils.multiply(scatterOrderDO.getDepositCoinAmt(), usdtRate, Constants.NUMBER_6);
            BusinessException.thorwExceptionIfTrue(
                    NumberValidationUtils.compare(usdtAmt, swapApplicationUtils.getScatterLimitAmt()) > 0,
                    ResponseErrorCodeEnum.OVER_QUOTA
            );

            totalUsdtAmt = NumberValidationUtils.add(totalUsdtAmt, usdtAmt, Constants.NUMBER_6);
        }

        //超过总额
        BusinessException.thorwExceptionIfTrue(
                NumberValidationUtils.compare(totalUsdtAmt, swapApplicationUtils.getScatterLimitToalAmt()) > 0,
                ResponseErrorCodeEnum.OVER_QUOTA
        );
    }
}
