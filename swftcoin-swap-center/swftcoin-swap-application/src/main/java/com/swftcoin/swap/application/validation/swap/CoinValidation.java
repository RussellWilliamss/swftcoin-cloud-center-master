package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoMapper;
import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.CoinBalanceUtils;
import com.swftcoin.swap.infrastructure.utils.CoinListUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import com.swftcoin.swap.infrastructure.utils.SendEmailUtils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
@Order(2)
@Slf4j
public class CoinValidation implements SwapValidation{

    @Autowired
    private CoinListMapper coinListMapper;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private ManagerUtils managerUtils;
    @Autowired
    private UserAssetsInfoMapper userAssetsInfoMapper;

    @Override
    public void verify(OrderDO orderDO) {
        try {

            //call_dex模式不校验
            if(!ObjectUtil.isEmpty(orderDO.getDepositModel()) && orderDO.getDepositModel().getCode().equals(Constants.ORDER_MODEL_CALL_DATA)){
                return;
            }

            log.info("CoinValidation.verify begin, orderId is {}", orderDO.getOrderId());
            String depositCoinCode = orderDO.getDepositCoinCode().getCoinCode();
            String depositAmt = orderDO.getDepositCoinAmt();
            String reveiveAmt = orderDO.getReceiveCoinAmt();
            switch (depositCoinCode) {
                case Constants.COIN_CODE_ONT:
                case Constants.COIN_CODE_TSC:
                case Constants.COIN_CODE_MERC:
                case Constants.COIN_CODE_LIBRA:
                    BusinessException.thorwExceptionIfTrue(depositAmt.contains("."), ResponseErrorCodeEnum.COIN_AMT_MUST_BE_INTEGER);
                    break;
                case Constants.COIN_CODE_KOLIN:
                    BusinessException.thorwExceptionIfTrue(
                            depositAmt.contains(".") && depositAmt.split("\\.")[1].length() > Constants.SYS_DECIMAL_NUMBER_2,
                            ResponseErrorCodeEnum.COIN_DECIMAL_CANNOT_EXCEED_2
                    );
                    break;
                case Constants.COIN_CODE_TYPE:
                case Constants.COIN_CODE_STX:
                    BusinessException.thorwExceptionIfTrue(
                            depositAmt.contains(".") && depositAmt.split("\\.")[1].length() > Constants.SYS_DECIMAL_NUMBER_4,
                            ResponseErrorCodeEnum.COIN_DECIMAL_CANNOT_EXCEED_4
                    );
                    break;
                case Constants.COIN_CODE_999:
                    BusinessException.thorwExceptionIfTrue(
                            depositAmt.contains(".") && depositAmt.split("\\.")[1].length() > Constants.SYS_DECIMAL_NUMBER_3,
                            ResponseErrorCodeEnum.COIN_DECIMAL_CANNOT_EXCEED_3
                    );
                    break;
                default:
            }

            String sourceCoin = DataUtils.getConfig(Constants.NOT_BE_SOURCE_COIN);
            String targetCoin = DataUtils.getConfig(Constants.NOT_BE_TARGET_COIN);
            List<String> sourceCoinList = Arrays.asList(sourceCoin.split(","));
            List<String> targetCoinList = Arrays.asList(targetCoin.split(","));
            if (sourceCoinList.contains(depositCoinCode) || targetCoinList.contains(orderDO.getReceiveCoinCode().getCoinCode()) ){
                throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
            }


            // CUBE链限制
            String receiveCoinCode = orderDO.getReceiveCoinCode().getCoinCode();
            if (CoinListUtils.getCube20TokenList().contains(depositCoinCode) && !CoinListUtils.getCube20TokenList().contains(receiveCoinCode)){
                String key = Constants.COIN_CODE_CUBE+ RedisKeyContants.EXCHANGE_LIMIT;
                String quota = redisUtil.get(key);
                if (!StringUtils.isEmpty(quota)){
                    String allCubeQuota = DataUtils.getConfig(Constants.EXCHANGE_LIMIT_CUBE_TO_USDT);
                    String cubeToUsdt = CoinBalanceUtils.transferCoinBalance(depositCoinCode,
                            Constants.COIN_CODE_USDT, depositAmt);
                    quota = NumberValidationUtils.add(quota,cubeToUsdt,Constants.SYS_DECIMAL_NUMBER_6);
                    if (NumberValidationUtils.compare(quota,allCubeQuota) >= 0){
                        String title = "生产高级兑换每日CUBE链代币量已达最大值";
                        String content = "今日已累计兑换CUBE链代币达到目前配置最大可换"
                                        + allCubeQuota
                                        + "USDT。CUBE链代币累计USDT量key："+key+"<br/>"
                                        + "CUBE每日总可兑换USDT量key："+Constants.EXCHANGE_LIMIT_CUBE_TO_USDT+",此key DB和redis同步";
                        SendEmailUtils.sendOnDutyALLLevel(title, content,managerUtils);

                        throw new BusinessException(ResponseErrorCodeEnum.CODE1147);
                    }
                }
            }

            String config = DataUtils.getConfig(Constants.DEDUCT_ACCOUNT_COIN + depositCoinCode,false);
            if (!StringUtils.isEmpty(config)){
                JSONObject deductJson = JSONObject.parseObject(config);
                // 获得账户
                String deductUserNo = deductJson.keySet().iterator().next();
                // 对冲的币种
                String deductRealCoin = deductJson.getString(deductUserNo);

                UserAssetsInfoPO deductRealPo = userAssetsInfoMapper.selectByUserNoAndCoin(deductUserNo,deductRealCoin);
                if (NumberValidationUtils.compare(depositAmt,deductRealPo.getAvailableAmount())>0){
                    throw new BusinessException(ResponseErrorCodeEnum.CODE1159);
                }
            }

            String receiveCoinConfig = DataUtils.getConfig(Constants.DEDUCT_ACCOUNT_COIN + receiveCoinCode,false);
            if (!StringUtils.isEmpty(receiveCoinConfig)){
                JSONObject deductJson = JSONObject.parseObject(receiveCoinConfig);
                // 获得账户
                String deductUserNo = deductJson.keySet().iterator().next();

                UserAssetsInfoPO depositPo = userAssetsInfoMapper.selectByUserNoAndCoin(deductUserNo,receiveCoinCode);

                if (NumberValidationUtils.compare(reveiveAmt,depositPo.getAvailableAmount())>0){
                    throw new BusinessException(ResponseErrorCodeEnum.CODE1159);
                }
            }
            if (depositCoinCode.equals(Constants.COIN_CODE_LCT) || receiveCoinCode.equals(Constants.COIN_CODE_LCT)) {
                String key = managerUtils.getRedisUtil().get("EX_MARKET_lct(bsc)_usdt");
                if (depositCoinCode.equals(Constants.COIN_CODE_LCT)) {
                    String amount = orderDO.getDepositCoinAmt();
                    String num = "0";
                    JSONArray bids = JSONObject.parseObject(key).getJSONArray("bids");
                    for (int i = 0; i < bids.size(); i++) {
                        JSONArray jsonArray = bids.getJSONArray(i);
                        num = NumberValidationUtils.add(jsonArray.getString(1), num, Constants.SYS_DECIMAL_NUMBER_18);
                    }
                    if (NumberValidationUtils.compare(amount, num) > 0){
                        throw new BusinessException(ResponseErrorCodeEnum.CODE1159);
                    }
                }
                if (receiveCoinCode.equals(Constants.COIN_CODE_LCT)) {
                    String amount = orderDO.getReceiveCoinAmt();
                    String num = "0";
                    JSONArray asks = JSONObject.parseObject(key).getJSONArray("asks");
                    for (int i = 0; i < asks.size(); i++) {
                        JSONArray jsonArray = asks.getJSONArray(i);
                        num = NumberValidationUtils.add(jsonArray.getString(1), num, Constants.SYS_DECIMAL_NUMBER_18);
                    }
                    if (NumberValidationUtils.compare(amount, num) > 0){
                        throw new BusinessException(ResponseErrorCodeEnum.CODE1159);
                    }
                }
            }

            if (Constants.COIN_CODE_BTC.equals(orderDO.getDepositCoinCode().getCoinCode())) {
                String origin = orderDO.getUserDO().getRequest().getHeader("Origin");
                boolean flag = false;
                String memoFlag = DataUtils.getConfig(Constants.BTC_MEMO_FLAG);
                if (!StringUtils.isEmpty(memoFlag) && memoFlag.equals("Y")) {
                    List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.BTC_SOURCE_FLAG).split(",")));
                    for (String s : domainName) {
                        if ((!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(orderDO.getSourceFlag()) && s.equals(orderDO.getSourceFlag()))) {
                            flag = true;
                            break;
                        }
                    }
                } else  {
                    flag = true;
                }
                if (!flag) {
                    throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
                }

                String memo = "";
                if (Constants.COIN_CODE_BTC.equals(orderDO.getDepositCoinCode().getCoinCode())) {
                    memo = "to:" + orderDO.getReceiveCoinCode().getCoinCode() + ":" + orderDO.getDestinationAddr().getAddr();
                    if (memo.length()> 80) {
                        throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
                    }
                }
                if (Constants.COIN_CODE_BTC.equals(orderDO.getReceiveCoinCode().getCoinCode())) {
                    memo = "from:" + orderDO.getDepositCoinAmt() + orderDO.getDepositCoinCode().getCoinCode() + ":" + orderDO.getRefundAddr().getAddr();
                    if (memo.length() > 80) {
                        memo = "from:" + orderDO.getDepositCoinCode().getCoinCode() + ":" + orderDO.getRefundAddr().getAddr();
                    }
                    if (memo.length()> 80) {
                        throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
                    }
                }
                orderDO.setBtcMemo(memo);
            }

            List<String> testCode = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.TEST_COIN_CODES).split(",")));
            if (testCode.contains(orderDO.getDepositCoinCode().getCoinCode()) || testCode.contains(orderDO.getReceiveCoinCode().getCoinCode())) {
                if (!"coinTest".equals(orderDO.getSourceFlag())) {
                    throw new BusinessException(ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
                }
            }

            //判断币种是否支持高级兑换
            CoinListExtPO coinListPO = new CoinListExtPO();
            coinListPO.setCoinCodeIn(Arrays.asList(orderDO.getDepositCoinCode().getCoinCode(), orderDO.getReceiveCoinCode().getCoinCode()));
            coinListPO.setIsSupportAdvanced(Constants.FLAG_Y);
            List<CoinListPO> coinListPOS = coinListMapper.selectByParams(coinListPO);

            String omniSameCurrencyExchange = DataUtils.getConfig(Constants.OMNI_SAME_CURRENCY_EXCHANGE);
            if(!ObjectUtil.isEmpty(omniSameCurrencyExchange)
                    && new ArrayList<>(Arrays.asList(omniSameCurrencyExchange.split(","))).contains(orderDO.getDepositCoinCode().getCoinCode())
                    && orderDO.getDepositCoinCode().getCoinCode().equals(orderDO.getReceiveCoinCode().getCoinCode())){
                BusinessException.thorwExceptionIfTrue(
                        coinListPOS.size() != 1,
                        ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                );
            }else {
                BusinessException.thorwExceptionIfTrue(
                        coinListPOS.size() != 2,
                        ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP
                );
            }
            log.info("CoinValidation.verify end, orderId is {}", orderDO.getOrderId());
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("CoinValidation.verify has error", e);
            throw e;
        }
    }
}
