package com.swftcoin.swap.infrastructure.utils;

import com.swftcoin.infrastructure.common.Constants;

import java.util.regex.Pattern;

/**
 * @author lty
 * 校验hash工具类
 */
public class HashVerifyUtils {

    private static final String HASH_REGEX_EVM = "^0x[0-9a-fA-F]{64}$";
    private static final String HASH_REGEX_NOT_EVM = "^[0-9a-zA-Z]{10,}$";

    private static final String HASH_REGEX_TRON = "^(?!0x)^[0-9a-zA-Z]{64}$";

    private static final String HASH_REGEX_NULS = "^(?!0x)^[0-9a-zA-Z]{64}$";
    private static final String HASH_REGEX_BTC = "^(?!0x)^[0-9a-z]{64}$";
    private static final String HASH_REGEX_SOL = "^(?!0x)^[0-9a-zA-Z]{86,89}$";

    /**
     * 校验evm链hash
     */
    public static boolean checkEvmHash(String hash) {
        return Pattern.compile(HASH_REGEX_EVM).matcher(hash).matches();
    }

    /**
     * 校验非evm链hash
     */
    public static boolean checkNotEvmHash(String hash) {
        return Pattern.compile(HASH_REGEX_NOT_EVM).matcher(hash).matches();
    }

    /**
     * 校验Tron链hash
     */
    public static boolean checkTronHash(String hash) {
        return Pattern.compile(HASH_REGEX_TRON).matcher(hash).matches();
    }

    /**
     * 校验NULS链hash
     */
    public static boolean checkNulsHash(String hash) {
        return Pattern.compile(HASH_REGEX_NULS).matcher(hash).matches();
    }

    public static boolean checkBtcHash(String hash) {
        return Pattern.compile(HASH_REGEX_BTC).matcher(hash).matches();
    }

    public static boolean checkSolHash(String hash) {
        return Pattern.compile(HASH_REGEX_SOL).matcher(hash).matches();
    }

    public static boolean hashVerify(String coinCode, String hash){
        if (CoinListUtils.getEvmTokenList().contains(coinCode)){
            return checkEvmHash(hash);
        }else if (CoinListUtils.getTrx20TokenList().contains(coinCode)){
            return checkTronHash(hash);
        }else if (Constants.COIN_CODE_BTC.equals(coinCode)){
            return checkBtcHash(hash);
        }else if (CoinListUtils.getSol20TokenList().contains(coinCode)){
            return checkSolHash(hash);
        }else if ("NULS".equals(coinCode)){
            return checkNulsHash(hash);
        }  else  {
            return checkNotEvmHash(hash);
        }
    }
}
