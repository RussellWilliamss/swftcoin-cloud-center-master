package com.swftcoin.swap.service;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.protobuf.InvalidProtocolBufferException;
import com.swftcoin.swap.infrastructure.utils.TronUtils;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.util.encoders.Hex;
import org.junit.Test;
import org.springframework.util.StringUtils;
import org.tron.common.crypto.ECKey;
import org.tron.common.utils.ByteArray;
import org.tron.common.utils.Sha256Hash;
import org.tron.core.Wallet;
import org.tron.core.capsule.TransactionCapsule;
import org.tron.protos.Protocol;
import org.tron.trident.core.ApiWrapper;
import org.tron.trident.core.key.KeyPair;
import org.tron.trident.crypto.SECP256K1;
import org.tron.trident.crypto.tuwenitypes.Bytes;
import org.tron.trident.crypto.tuwenitypes.Bytes32;
import org.tron.trident.proto.Chain;
import org.tron.trident.proto.Contract;
import org.tron.trident.utils.Base58Check;
import org.web3j.crypto.Credentials;
import org.web3j.crypto.WalletUtils;
import org.web3j.utils.Numeric;
import org.tron.core.services.http.JsonFormat;
import java.io.File;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.*;

import org.tron.core.services.http.Util;
import org.tron.common.utils.Base58;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import org.tron.common.crypto.ECKey;
import org.tron.protos.Protocol;
import org.tron.protos.Contract.TriggerSmartContract;
import org.tron.protos.Protocol.Transaction;

import static org.web3j.utils.Numeric.hexStringToByteArray;


//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = {SwftcoinSwapStarterApplication.class})
@Slf4j
public class TronTest {

    private final static String keyStorePath = "/Users/wangxiaozheng/ideaProject/swftcoin-cloud-center/swftcoin-swap-center/swftcoin-swap-starter/src/test/java/com/swftcoin/swap/service";

    private final static String url = "https://api.trongrid.io";
//    @Test
    public void createAddress() throws Exception {
        String flag = getSerialNo("").substring(0,10);
        String password = getMD5(flag + "21312432423423432").substring(2, 12);
        String fileName = WalletUtils.generateNewWalletFile(password, new File(keyStorePath), false);
        File addressFile = new File(keyStorePath,fileName);
        Credentials ALICE = WalletUtils.loadCredentials(password, addressFile);
        String value = addressFile.getAbsolutePath();
        String ethAddress = ALICE.getAddress();
        String substring = "41" + ethAddress.substring(2);
        String  tronAddress =   Wallet.encode58Check(ByteArray.fromHexString(substring));
        String str =  tronAddress + "@" + value;
        System.out.println(str);
    }

//    @Test
    public void send() throws Exception {
//        String createResult = transferContract("TR7NHqjeKQxGTCi8q8ZY4pL8otSzgjLj6t",
//                "TMroyVfwCjMvo9vSAYY2ceqcVJMQShBueL",
//                "TRjsYPP8DZZ8pds7Uw9ghFZYAGe6ZfCyTH",
//                "0.1","USDT(TRON)",
//                6);

//        String a = "{\"signature\":[\"4a17cf63a4a36edfa586afa86e398a9c174b17f3cd647141df4696773f28d7317592d9f42b9242d052c1e8a8b8b79a4275100e4428676deabef16a5830d2e81f01\"],\"txID\":\"d5f1721967d6bcd39259c75914022c5366a9e309fd6c0a2e8625794c79c0392d\",\"raw_data\":{\"contract\":[{\"parameter\":{\"value\":{\"data\":\"a9059cbb0000000000000000000000418f98067f659bfdf94da7ffc08fbaa90e585a776e0000000000000000000000000000000000000000000000000000000002625a00\",\"owner_address\":\"41ead9108798fdd4fe2b7a5b53b6e95214dea8b521\",\"contract_address\":\"41a614f803b6fd780986a42c78ec9c7f77e6ded13c\"},\"type_url\":\"type.googleapis.com/protocol.TriggerSmartContract\"},\"type\":\"TriggerSmartContract\"}],\"ref_block_bytes\":\"abc9\",\"ref_block_hash\":\"22c149aa0bc45afe\",\"expiration\":1688433723000,\"fee_limit\":20000000,\"timestamp\":1688433063365},\"raw_data_hex\":\"0a02abc9220822c149aa0bc45afe40f88cf8f391315aae01081f12a9010a31747970652e676f6f676c65617069732e636f6d2f70726f746f636f6c2e54726967676572536d617274436f6e747261637412740a1541ead9108798fdd4fe2b7a5b53b6e95214dea8b521121541a614f803b6fd780986a42c78ec9c7f77e6ded13c2244a9059cbb0000000000000000000000418f98067f659bfdf94da7ffc08fbaa90e585a776e0000000000000000000000000000000000000000000000000000000002625a0070c5ebcff39131900180dac409\"}";
//        String createResult = "{\"visible\":false,\"txID\":\"d5f1721967d6bcd39259c75914022c5366a9e309fd6c0a2e8625794c79c0392d\",\"raw_data\":{\"contract\":[{\"parameter\":{\"value\":{\"data\":\"a9059cbb0000000000000000000000418f98067f659bfdf94da7ffc08fbaa90e585a776e0000000000000000000000000000000000000000000000000000000002625a00\",\"owner_address\":\"41ead9108798fdd4fe2b7a5b53b6e95214dea8b521\",\"contract_address\":\"41a614f803b6fd780986a42c78ec9c7f77e6ded13c\"},\"type_url\":\"type.googleapis.com/protocol.TriggerSmartContract\"},\"type\":\"TriggerSmartContract\"}],\"ref_block_bytes\":\"abc9\",\"ref_block_hash\":\"22c149aa0bc45afe\",\"expiration\":1688433723000,\"fee_limit\":20000000,\"timestamp\":1688433063365},\"raw_data_hex\":\"0a02abc9220822c149aa0bc45afe40f88cf8f391315aae01081f12a9010a31747970652e676f6f676c65617069732e636f6d2f70726f746f636f6c2e54726967676572536d617274436f6e747261637412740a1541ead9108798fdd4fe2b7a5b53b6e95214dea8b521121541a614f803b6fd780986a42c78ec9c7f77e6ded13c2244a9059cbb0000000000000000000000418f98067f659bfdf94da7ffc08fbaa90e585a776e0000000000000000000000000000000000000000000000000000000002625a0070c5ebcff39131900180dac409\"}";
//        log.info("createResult is:{}", createResult);
//        JSONObject createObject = JSONObject.parseObject(createResult);
//        if (null != createObject.getString("Error")){
//            log.info("createObject Error is:{}", createObject.getString("Error"));
//            throw new RuntimeException(createObject.getString("Error"));
//        }
//
//        JSONObject jsonTransaction = JSONObject.parseObject(createResult);
//        String txId = jsonTransaction.getString("txID");
//        createResult = jsonTransaction.toJSONString();

//        String signResult = getTransactionSign(createResult, "");
//        log.info("signResult is:{}", signResult);


        String signResult = "{\"visible\":false,\"txID\":\"fb5e0d8131e0b2f34ec86381b619fe8b042b6bfbc4bb7a27b44facc7b9b2839e\",\"raw_data\":{\"contract\":[{\"parameter\":{\"value\":{\"data\":\"a9059cbb000000000000000000000041979bcb6836603654123eec015ad8f31dace64eca000000000000000000000000000000000000000000000002c6097ba741079000\",\"owner_address\":\"41c72f10f6cde64c8eefd29a58eebf545f3d47fa33\",\"contract_address\":\"4183c91bfde3e6d130e286a3722f171ae49fb25047\"},\"type_url\":\"type.googleapis.com/protocol.TriggerSmartContract\"},\"type\":\"TriggerSmartContract\"}],\"ref_block_bytes\":\"c5f3\",\"ref_block_hash\":\"77d101d67b2a9211\",\"expiration\":1688453838000,\"fee_limit\":30000000,\"timestamp\":1688453178674},\"raw_data_hex\":\"0a02c5f3220877d101d67b2a921140b0e9c3fd91315aae01081f12a9010a31747970652e676f6f676c65617069732e636f6d2f70726f746f636f6c2e54726967676572536d617274436f6e747261637412740a1541c72f10f6cde64c8eefd29a58eebf545f3d47fa3312154183c91bfde3e6d130e286a3722f171ae49fb250472244a9059cbb000000000000000000000041979bcb6836603654123eec015ad8f31dace64eca000000000000000000000000000000000000000000000002c6097ba74107900070b2ca9bfd913190018087a70e\",\"signature\":[\"db57966094466b955f60ad900667e72da188ecfe64f2f14bcdc778beb216845af90442885f8806b6040e4b295ba822c1300f87cb29bbfce64c4b7608b534587f00\"]}";
        String broadResult = broadCastTransaction(JSON.parseObject(signResult).toJSONString());
        log.info("broadResult is:{}", broadResult);

        JSONObject object = JSONObject.parseObject(broadResult);
        if (null == object.getString("code") && object.getBoolean("result") == true){
        }

    }


//    @Test
    public void checkSign() throws Exception {
        boolean verify = verify("f62203553616ffde1dc79e7dc8a754be2752a8978f3727849958d547b9a7dc76",
                "682e6f580fa8cd97a2dc9b6cb593afdb699f00cdc5975b8fcecfb515d211f53b135ef7934f12a24bab532ca29fdd87c4acffb40ecbfe69baa61111d512d9b5d301",
                "TXNy9riVhkczqJwPKUdE6HyvshF4CA6KZL");

        System.out.println(verify);

    }

//    @Test
    public void getAccount() throws Exception {
        JSONObject account = TronUtils.getaccount("TJ8ccnsLqPb8nomkotsq7M3sTmWavnhLWg");
        boolean flag = TronUtils.checkOwner(account, "TJ8ccnsLqPb8nomkotsq7M3sTmWavnhLWg");
        System.out.println();
    }

    /**
     * 签名验证
     * @param txid 交易hash
     * @param signature  签名字符串
     * @param owner  地址
     * @return true 通过
     */
    public static boolean verify(byte[] txid, byte[] signature, byte[] owner) {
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
        byte[] txidBytes = Hex.decode(txid);
        byte[] sig = Hex.decode(signature);
        byte[] ownerBytes = parseAddress(owner).toByteArray();

        return verify(txidBytes, sig, ownerBytes);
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


    public String broadCastTransaction(String transStr){

        String GET_ACCOUNT_RESOURCE = "/wallet/broadcasttransaction";
        JSONObject transaction = JSONObject.parseObject(transStr);

        String finalUrl = url + GET_ACCOUNT_RESOURCE;
        log.info("finalUrl:{}, transStr:{}", finalUrl, transStr);
        String result = HttpUtil.post(finalUrl, transaction.toJSONString());
        log.info("finalUrl:{}, transStr:{}, result:{}", finalUrl, transStr, result);
        return result;
    }

    public String getTransactionSign(String transStr,String privateKey){

        Map<String,Object> param = new HashMap<>();
        Wallet wallet = new Wallet();
        param.put("privateKey",privateKey);
        JSONObject jsonTransaction1 = JSONObject.parseObject(transStr);
        param.put("transaction", jsonTransaction1);

        JSONObject input = JSONObject.parseObject(JSONObject.toJSONString(param));
        String strTransaction = input.getJSONObject("transaction").toJSONString();
        Protocol.Transaction transaction = Util.packTransaction(strTransaction);
        JSONObject jsonTransaction = JSONObject.parseObject(JsonFormat.printToString(transaction));

        input.put("transaction", jsonTransaction);
        Protocol.TransactionSign.Builder build = Protocol.TransactionSign.newBuilder();
        try {
            JsonFormat.merge(input.toJSONString(), build);
        } catch (JsonFormat.ParseException e) {
            log.error("Json Format ERROR:{}", JSONObject.toJSONString(param));
            e.printStackTrace();
        }
        TransactionCapsule reply = wallet.getTransactionSign(build.build());

        String result = (Util.printTransaction(reply.getInstance()));

        return result;
    }








    public String transferContract(String contractAddress, String sourceAddress, String toAddress, String amount, String coinCode, Integer precision){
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
        int feeLimit = 20000000;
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

        String result = this.tiggerContract(params);
        return result;
    }


    public String buildTransData(String toAddress, String amount, String coinCode, Integer precision) {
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


    private static String getZeroByCount(int count) {
        StringBuffer sb = new StringBuffer("");
        for(int i = 0 ; i < 64 - count ; i++) {
            sb.append("0");
        }
        return sb.toString();
    }
    public String tiggerContract(Map<String,Object> params ){
        String prefix = "/wallet/triggersmartcontract";
        String finalUrl = url + prefix;
        return HttpUtil.post(finalUrl, JSON.toJSONString(params));
    }

    public static BigDecimal toWei(String number, Integer precision) {

        BigDecimal bigDecimal = new BigDecimal(number).multiply(BigDecimal.TEN.pow(precision));
        return bigDecimal;
    }

    public static String getSerialNo(String currency) {
        String current = System.currentTimeMillis() + "";
        String salt = current.substring(current.length() - 5,current.length());
        return currency + getMD5(getNowDateStrByPattern("yyyyMMddHHmmss") + salt);
    }

    public static String getMD5(String param) {
        if(param == null || "".equals(param)) {
            return "";
        }
        byte[] source = param.getBytes();
        String s = null;
        char hexDigits[] = { // 用来将字节转换成 16 进制表示的字符
                '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            md.update(source);
            byte tmp[] = md.digest();          // MD5 的计算结果是一个 128 位的长整数
            // 用字节表示就是 16 个字节
            char str[] = new char[16 * 2];   // 每个字节用 16 进制表示的话，使用两个字符
            // 所以表示成 16 进制需要 32 个字符
            int k = 0;                                // 表示转换结果中对应的字符位置
            for (int i = 0; i < 16; i++) {    // 从第一个字节开始，对 MD5 的每一个字节
                // 转换成 16 进制字符的转换
                byte byte0 = tmp[i];  // 取第 i 个字节
                str[k++] = hexDigits[byte0 >>> 4 & 0xf];  // 取字节中高 4 位的数字转换
                // >>> 为逻辑右移，将符号位一起右移
                str[k++] = hexDigits[byte0 & 0xf];   // 取字节中低 4 位的数字转换
            }
            s = new String(str);  //换后的结果转换为字符串
        } catch (Exception e) {
            e.printStackTrace();
        }
        return s.toUpperCase();
    }

    public static String getNowDateStrByPattern(String datePattern) {
        Date currentTime = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
        String dateString = formatter.format(currentTime);
        return dateString;
    }

}
