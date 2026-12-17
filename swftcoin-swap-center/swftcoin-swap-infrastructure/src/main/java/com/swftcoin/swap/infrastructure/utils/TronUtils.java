package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.protobuf.ByteString;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.util.encoders.Hex;
import org.tron.common.utils.ByteArray;
import org.tron.core.Wallet;
import org.tron.trident.core.key.KeyPair;
import org.tron.trident.crypto.SECP256K1;
import org.tron.trident.crypto.tuwenitypes.Bytes;
import org.tron.trident.crypto.tuwenitypes.Bytes32;
import org.tron.trident.utils.Base58Check;
import org.web3j.utils.Numeric;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
public class TronUtils {

    /**
     * 签名验证
     * @param txid 交易hash
     * @param signature  签名字符串
     * @param owner  地址
     * @return true 通过
     */
    private static boolean verify(byte[] txid, byte[] signature, byte[] owner) {
        SECP256K1.Signature sig = SECP256K1.Signature.decode(Bytes.wrap(signature));
        //decode a public key from the signature
        SECP256K1.PublicKey pubKey = SECP256K1.PublicKey.recoverFromSignature(Bytes32.wrap(txid), sig).get();

        final byte[] addressFromPubKey = KeyPair.publicKeyToAddress(pubKey);
        String aaaa = Base58Check.bytesToBase58(addressFromPubKey);
        return Arrays.equals(addressFromPubKey, owner);
    }

    /**
     *
     * 签名验证
     * @param txid 交易hash
     * @param signature  签名字符串
     * @param owner  地址
     *   @return            true 通过
     */
    public static boolean verify(String txid, String signature, String owner) {
        try {
            if(ObjectUtil.isEmpty(txid) || ObjectUtil.isEmpty(signature) || ObjectUtil.isEmpty(owner)){
                return false;
            }
            byte[] txidBytes = Hex.decode(txid);
            byte[] sig = Hex.decode(signature);
            byte[] ownerBytes = parseAddress(owner).toByteArray();

            return verify(txidBytes, sig, ownerBytes);
        } catch (Exception e) {
            return false;
        }
    }


    public static ByteString parseAddress(String address) {
        byte[] raw;
        if (address.startsWith("T")) {
            raw = Base58Check.base58ToBytes(address);
        } else if (address.startsWith("41")) {
            raw = Hex.decode(address);
        } else if (address.startsWith("0x")) {
            raw = Hex.decode(address.substring(2));
        } else {
            try {
                raw = Hex.decode(address);
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid address: " + address);
            }
        }
        return ByteString.copyFrom(raw);
    }



    public static String transferContract(String contractAddress, String sourceAddress, String toAddress, String amount, String coinCode, Integer precision, Long feeLimit, String orderId){
        try {
            // hexString 格式的合约地址
            contractAddress = ByteArray.toHexString(Wallet.decodeFromBase58Check(contractAddress));
            //  执行函数的签名
            String functionSelector = "transfer(address,uint256)";

            toAddress = ByteArray.toHexString(Wallet.decodeFromBase58Check(toAddress));

            //  调用参数[1,2]的虚拟机格式，使用remix提供的js工具，将合约调用者调用的参数数组[1,2]转化为虚拟机所需要的参数格式
            //  一个参数的二进制长度为64
            String parameter = buildTransData(toAddress,amount,coinCode,precision);
            //        String parameter = "00000000000000000000004129f496e3d1e6ea0574ede096edc142d39612199a" + "00000000000000000000000000000000000000000000000000000000018";
            //  最大消耗的SUN（1TRX = 1,000,000SUN）
//        int feeLimit = 100000000;
            //  本次调用往合约转账的SUN（1TRX = 1,000,000SUN）
            int callValue = 0; // 10 TRX
            //  hexString格式 执行者的账户地址
            String ownerAddress = sourceAddress;
            ownerAddress = ByteArray.toHexString(Wallet.decodeFromBase58Check(ownerAddress));
            //  本次调用往合约中转账10币的数量，如果不设置token_id，这项设置为0或者不设置
            String callTokenValue = "";
            //  本次调用往合约中转账10币的id，如果没有，不需要设置
            String tokenId = "";
            //  多重签名时使用，设置交易多重签名时使用的permissionId
            String permissionId = "";

            Map<String,Object> params = new HashMap<>();
            params.put("contract_address",contractAddress);
            params.put("function_selector",functionSelector);
            params.put("parameter",parameter);
            params.put("fee_limit",feeLimit);
            params.put("call_value",callValue);
            params.put("owner_address",ownerAddress);

            String result = tiggerContract(params);
           return Optional.ofNullable(result)
                   .map(JSON::parseObject)
                   .map(x -> x.getJSONObject("transaction"))
                   .map(x -> {
                       DexClient dexClient = ServiceUtilMS.getManagerUtils().getDexClient();
                       String transaction = dexClient.extendExpiration(x.toJSONString());
                       return transaction;
                   })
                   .orElse(null);

        } catch (Exception e) {
            log.error("TronUtils.transferContract has error, orderId is {}", orderId, e);
            return null;
        }
    }


    private static String getZeroByCount(int count) {
        StringBuffer sb = new StringBuffer("");
        for(int i = 0 ; i < 64 - count ; i++) {
            sb.append("0");
        }
        return sb.toString();
    }
    public static String tiggerContract(Map<String,Object> params ){
        String prefix = "/wallet/triggersmartcontract";
        ApplicationUtils applicationUtils = ServiceUtilMS.getManagerUtils().getApplicationUtils();
        String finalUrl = applicationUtils.getNoGasTronNodeUrl() + prefix;
        return HttpUtil.post(finalUrl, JSON.toJSONString(params));
    }

    public static BigDecimal toWei(String number, Integer precision) {

        BigDecimal bigDecimal = new BigDecimal(number).multiply(BigDecimal.TEN.pow(precision));
        return bigDecimal;
    }

    public static String buildTransData(String toAddress, String amount, String coinCode, Integer precision) {
        // 根据地址算出的字符串
        /**1.去0x*/
        String _tmpAddr = toAddress;
        /**2.前补0*/
        String addressStr = getZeroByCount(_tmpAddr.length());

        // 计算金额对应的字符串
        BigDecimal decimal = (BigDecimal) toWei(amount, precision);
        /**2.去掉小数*/
        String decimalStr = decimal.toString().split("\\.")[0];

        /**3.转十六进制*/
        String hexVal = Numeric.toHexStringWithPrefix(new BigInteger(decimalStr));
        /**4.去0x*/
        String _tmphexVal = hexVal.substring(2);
        /**5.前补0*/
        String amountStr = getZeroByCount(_tmphexVal.length());

        return (addressStr + _tmpAddr) + (amountStr + _tmphexVal);
    }

    public static JSONObject getaccount(String addr) {
        if(ObjectUtil.isEmpty(addr)){
            return null;
        }

        try {
            Map<String,Object> params = new HashMap<>();
            params.put("address",addr);
            params.put("visible",true);
            String prefix = "/walletsolidity/getaccount";
            ApplicationUtils applicationUtils = ServiceUtilMS.getManagerUtils().getApplicationUtils();
            String finalUrl = applicationUtils.getNoGasTronNodeUrl() + prefix;
//            String finalUrl = "https://api.trongrid.io" + prefix;
            String post = HttpUtil.post(finalUrl, JSON.toJSONString(params));
            JSONObject jsonObject = JSON.parseObject(post);
            if(JSONUtil.isNull(jsonObject) || jsonObject.size() == 0){
                return null;
            }
            return jsonObject;
        } catch (Exception e) {
            log.error("TronUtils.getaccount has error, addr is {}", addr , e);
            return null;
        }
    }

    public static boolean checkOwner(JSONObject account, String address) {
        if(ObjectUtil.isEmpty(address)){
            return false;
        }
        if (ObjectUtil.isEmpty(account)) {
            account = getaccount(address);
            if(ObjectUtil.isEmpty(account)){
                return false;
            }
        }

        try {
            String ownerAddress = account.getJSONObject("owner_permission")
                    .getJSONArray("keys")
                    .getJSONObject(0)
                    .getString("address");
            if(ownerAddress.equalsIgnoreCase(address)){
                return true;
            }
        } catch (Exception e) {
            log.error("TronUtils.checkOwner has error, addr is {}", address, e);
        }
        return false;
    }
}
