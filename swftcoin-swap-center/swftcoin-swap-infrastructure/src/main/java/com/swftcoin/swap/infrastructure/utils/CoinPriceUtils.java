package com.swftcoin.swap.infrastructure.utils;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.common.Constants;


public class CoinPriceUtils {

    public static String hgetCoinPrice(String coinCode){
        String key = Constants.COIN_PRICE_V2;
        String price = ServiceUtilMS.getManagerUtils().getRedisUtil().hget(key,coinCode);
        return price;
    }

    public static Map<String,String> hgetAllCoinPrice(){
        String key = Constants.COIN_PRICE_V2;
        Map map = ServiceUtilMS.getManagerUtils().getRedisUtil().hmget(key);
        return map;
    }
}
