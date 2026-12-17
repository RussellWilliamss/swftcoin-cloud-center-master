/*
 */
package com.swftcoin.swap.infrastructure.utils;

import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class SignatureUtil {

    // accesskey长度
    private static final int AK_LEN = 20;
    // secretkey长度
    private static final int SK_LEN = 40;

    private static final char[] Base62 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
            'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f',
            'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y',
            'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    // sha-256加密
    private static final String HmacSHA256 = "HmacSHA256";
    private static final String SHA_256 = "SHA-256";
    private static final String MD5 = "MD5";
    private static final String UTF_8 = "UTF-8";
    
    public static void main(String[] args) {
        System.err.println(randomString(20));
        System.err.println(randomString(20));
        System.err.println(randomString(20));
        System.err.println(randomString(20));
    }
    /**
     * 生成一对accesskey和secretkey
     *
     * @return
     */
    public static String[] createAKAndSk() {
        String ak = randomString(AK_LEN);
        String sk = randomString(SK_LEN);
        return new String[] {ak, sk};
    }

    public static String generateSignValue(Map<String, String> paramMap, String sk) {

        Map<String, String> paramMapNew = new TreeMap<String, String>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                // 升序排序
                return o1.compareTo(o2);
            }
        });
        paramMapNew.putAll(paramMap);

        StringBuffer buffer = new StringBuffer();
        for (Iterator<String> iter = paramMapNew.keySet().iterator(); iter.hasNext(); ) {
            String key = iter.next();
            buffer.append(key + "=").append(paramMapNew.get(key));
        }
        buffer.append(sk);

        return DigestUtils.md5Hex(buffer.toString());
    }

    private static String randomString(int len) {
        Random random = new Random();
        StringBuffer buf = new StringBuffer();

        for (int i = 0; i < len; i++) {
            int num = random.nextInt(Base62.length);
            buf.append(Base62[num]);
        }
        return buf.toString();
    }

    /**
     * SHA-256方式加密
     * @param str
     * @return
     */
    public static String getSHA256Str(String str) {
    	MessageDigest messageDigest;
        String encdeStr = "";
        try {
            messageDigest = MessageDigest.getInstance(SHA_256);
            byte[] hash = messageDigest.digest(str.getBytes(UTF_8));
            encdeStr = Hex.encodeHexString(hash);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return encdeStr;
    }
    /**
     * java自带类实现SHA-256方式加密
     * @param str
     * @return
     */
    public static String getSHA256StrJava(String str){
        MessageDigest messageDigest;
        String encodeStr = "";
        try {
            messageDigest = MessageDigest.getInstance(SHA_256);
            messageDigest.update(str.getBytes(UTF_8));
            encodeStr = byte2Hex(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return encodeStr;
    }
    /**
     * 将byte转为16进制
     * @param bytes
     * @return
     */
    private static String byte2Hex(byte[] bytes){
        StringBuffer stringBuffer = new StringBuffer();
        String temp = null;
        for (int i=0;i<bytes.length;i++){
            temp = Integer.toHexString(bytes[i] & 0xFF);
            if (temp.length()==1){
                //1得到一位的进行补0操作
                stringBuffer.append("0");
            }
            stringBuffer.append(temp);
        }
        return stringBuffer.toString();
    }
    
    /**
     * sha56_Hmac加密
     * @param message
     * @param secret
     * @return
     * @throws Exception
     */
    public static String sha256_HMAC(String message, String secret) throws Exception{
    	Mac mac = Mac.getInstance(HmacSHA256);
    	SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(), HmacSHA256);
    	mac.init(keySpec);
    	byte[] bs = mac.doFinal(message.getBytes());
    	return byte2Hex(bs);
    }
    
    /**
     * MD5对字符串进行加密
     * @param str
     * @return
     * @throws NoSuchAlgorithmException
     */
    public static String getMD5Str(String str) throws NoSuchAlgorithmException{
    	MessageDigest md = MessageDigest.getInstance(MD5);
    	byte[] bytes = md.digest(str.getBytes());
    	return byte2Hex(bytes).toUpperCase();
    }
}
