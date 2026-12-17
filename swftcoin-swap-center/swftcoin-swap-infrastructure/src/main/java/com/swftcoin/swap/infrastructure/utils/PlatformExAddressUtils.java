package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlatformExAddressUtils {





    // 交易所模式币种
    public static List<String> getPlatformExCoins(String exName) {
        List<String> exList = new ArrayList<String>();
        if (StringUtils.isEmpty(exName)) {
            return exList;
        }
        String exNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_EX_COINS + "_" + exName);
        exList = new ArrayList<String>(Arrays.asList(exNames.split(",")));
        return exList;
    }

    // 多交易所模式币种
    public static List<String> getPlatformMultiExCoins(String exName) {
        List<String> exList = new ArrayList<String>();
        if (StringUtils.isEmpty(exName)) {
            return exList;
        }
        String exNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_EX_COINS + "_" + exName);
        if(!ObjectUtil.isEmpty(exNames)){
            exList = new ArrayList<String>(Arrays.asList(exNames.split(",")));
        }
        return exList;
    }

    // dex模式币种
    public static List<String> getPlatformMultiDexCoins(String dexName) {
        List<String> dexList = new ArrayList<String>();
        if (StringUtils.isEmpty(dexName)) {
            return dexList;
        }
        String dexNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_DEX_COINS + "_" + dexName);
        dexList = new ArrayList<String>(Arrays.asList(dexNames.split(",")));
        return dexList;
    }



    public static List<String> getPlatformExNames() {
        String exNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_EX_NAMES);
        List<String> exList = new ArrayList<String>(Arrays.asList(exNames.split(",")));
        return exList;
    }
    public static List<String> getPlatformMultiExNames() {
        String exNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_EX_NAMES);
        List<String> exList = new ArrayList<String>(Arrays.asList(exNames.split(",")));
        return exList;
    }
    public static List<String> getPlatformMultiDexNames() {
        String dexNames = DataUtils.getConfig(RedisKeyContants.PLATFORM_MULTI_DEX_NAMES);
        List<String> exList = new ArrayList<String>(Arrays.asList(dexNames.split(",")));
        return exList;
    }

    public static List<String> getTibiExNames() {
        String exNames = DataUtils.getConfig(RedisKeyContants.TIBI_EX_NAMES);
        List<String> exList = new ArrayList<>(Arrays.asList(exNames.split(",")));
        return exList;
    }

    public static List<String> getTibiExCoins(String exName) {
        List<String> exList = new ArrayList<>();
        if (StringUtils.isEmpty(exName)) {
            return exList;
        }
        String exNames = DataUtils.getConfig(RedisKeyContants.TIBI_EX_COINS + exName);
        if(!ObjectUtil.isEmpty(exNames)){
            exList = new ArrayList<>(Arrays.asList(exNames.split(",")));
        }
        return exList;
    }

}
