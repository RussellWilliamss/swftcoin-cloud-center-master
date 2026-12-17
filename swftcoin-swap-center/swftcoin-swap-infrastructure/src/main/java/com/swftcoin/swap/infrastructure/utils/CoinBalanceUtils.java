package com.swftcoin.swap.infrastructure.utils;

import java.util.Map;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import org.springframework.util.StringUtils;

public class CoinBalanceUtils {



    public static String convertUsdcPrice(String coinCode, String coinTotalCoinAmt) {

        return convertUsdcPrice(coinCode, coinTotalCoinAmt, ServiceUtilMS.getManagerUtils());
    }

    public static String convertUsdcPrice(String coinCode, String coinTotalCoinAmt, Map<String,String> priceMap) {
        return convertUsdcPrice(coinCode, coinTotalCoinAmt, priceMap, ServiceUtilMS.getManagerUtils());
    }

    public static String convertUsdcPrice(String coinCode, String coinTotalCoinAmt, ManagerUtils managerUtils) {
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        return convertUsdcPrice(coinCode, coinTotalCoinAmt, priceMap);
    }

        /**
         * 转换 usdc 价格
         * @param coinCode
         * @param coinTotalCoinAmt
         * @param managerUtils
         * @return
         */
    public static String convertUsdcPrice(String coinCode, String coinTotalCoinAmt, Map<String,String> priceMap, ManagerUtils managerUtils) {

        if(ObjectUtil.isEmpty(coinCode)
                || ObjectUtil.isEmpty(coinTotalCoinAmt)
                || ObjectUtil.isEmpty(managerUtils)){

            return "0";
        }


        if(coinCode.equals("USDC")){
            return coinTotalCoinAmt;
        }

        String usdcPrice = priceMap.get("USDC");
        String coinCodePrice = priceMap.get(coinCode);
        if(StringUtils.isEmpty(coinCodePrice)){
            return "0";
        }
        String coinTotalPrice = NumberValidationUtils.multiply(coinCodePrice, coinTotalCoinAmt, 6);
        String usdcTotalAmt = "0";
        if(!coinTotalPrice.equals("0")){
            usdcTotalAmt = NumberValidationUtils.divide(coinTotalPrice, usdcPrice, 6);
        }

        return usdcTotalAmt;
    }


    public static String transferCoinBalance(Map<String,String> priceMap, String originalCoinCode,
                                             String targetCoinCode,
                                             String originalNum){
        if (originalCoinCode.equals(targetCoinCode)) {
            return originalNum;
        }

        originalCoinCode = ExchangeUtils.transferCoinCode(originalCoinCode);
        targetCoinCode = ExchangeUtils.transferCoinCode(targetCoinCode);

        // 原币种价格
        String originalPrice = priceMap.get(originalCoinCode.toUpperCase());
        // 目标价格
        String targetPrice = priceMap.get(targetCoinCode.toUpperCase());
        BusinessException.thorwExceptionIfTrue(StringUtils.isEmpty(targetPrice), ResponseErrorCodeEnum.REQUEST_LIMIT);
        // 总价
        originalPrice = originalPrice == null ? "0" : originalPrice;
        String balance = NumberValidationUtils.multiply(originalNum, originalPrice, Constants.SYS_DECIMAL_NUMBER_8);
        // 转换结果
        return NumberValidationUtils.divide(balance, targetPrice, Constants.SYS_DECIMAL_NUMBER_8);
    }

    public static String transferCoinBalance(String originalCoinCode, String targetCoinCode, String originalNum) {
        Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
        return transferCoinBalance(priceMap, originalCoinCode, targetCoinCode, originalNum);
    }
}
