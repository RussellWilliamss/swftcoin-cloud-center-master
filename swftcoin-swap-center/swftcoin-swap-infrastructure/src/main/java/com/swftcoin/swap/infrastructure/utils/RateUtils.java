package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.converter.RateConverter;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
public class RateUtils {


    public static String getNewRate(String coinA, String coinB) {
        RateConverter rateConverterA = new RateConverter(coinA, coinB);
        return rateConverterA.calculateCoinToCoinRate();
    }

    public static String getNewRate(String coinA, String coinB, String depositAmt,  String sourceFlag) {
        RateConverter rateConverterA = new RateConverter(coinA, coinB, depositAmt, sourceFlag);
        return rateConverterA.calculateCoinToCoinRate();
    }

    /**
     * 校验差值
     * @param oldRate
     * @param newRate
     * @return
     */
    public static boolean checkRate(String oldRate, String newRate, String num, String coinA, String coinB) {
        //全部使用新汇率
        String isUseNewRate = ServiceUtilMS.getManagerUtils().getRedisUtil().get("use-new-rate");
        if(ObjectUtil.isEmpty(isUseNewRate) || isUseNewRate.equalsIgnoreCase("true")){
            return true;
        }
        try {
            if(ObjectUtil.isEmpty(newRate) || ObjectUtil.isEmpty(oldRate)){
                return false;
            }
            if(ObjectUtil.isEmpty(num)){
                num = "0.05";
            }

            JSONObject oldRateJson = JSON.parseObject(oldRate).getJSONObject("depth");
            JSONObject newRateJson = JSON.parseObject(newRate).getJSONObject("depth");

            JSONArray jsonArrayA = oldRateJson.getJSONArray("5");
            JSONArray jsonArrayB = newRateJson.getJSONArray("5");

            String priceA = jsonArrayA.getString(1);
            String priceB = jsonArrayB.getString(1);

            String multiply = NumberValidationUtils.multiply(priceA, num, Constants.SYS_DECIMAL_NUMBER_18);
            String sub = NumberValidationUtils.subtract(priceA, priceB, Constants.SYS_DECIMAL_NUMBER_18);

            RedisUtil redisUtil = ServiceUtilMS.getManagerUtils().getRedisUtil();
            String isOpenNewRate = redisUtil.get("isOpenNewRate");
            if(ObjectUtil.isEmpty(isOpenNewRate) && NumberValidationUtils.compareAbs(sub, multiply) > 0){
                log.info("RateUtils.checkRate: " +
                        "The old rate is {} higher than the new exchange rate, " +
                        "the pair is {} , " +
                        "the oldRate is {} , " +
                        "the newRate is {}",
                        num,
                        coinA + "to" + coinB,
                        oldRateJson,
                        newRateJson);
                return false;
            }
            return true;
        } catch (Exception e) {
            log.error("RateUtils.checkRate has error oldRate is {} ; newRate is {}", oldRate, newRate, e);
            return false;
        }
    }
}
