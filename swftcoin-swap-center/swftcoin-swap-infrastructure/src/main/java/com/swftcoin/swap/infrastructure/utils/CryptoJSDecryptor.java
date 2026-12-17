package com.swftcoin.swap.infrastructure.utils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;

public class CryptoJSDecryptor {

    public static final String password = "qukuailiulanqi#1217";

    public static String decrypt(String ciphertextBase64) throws Exception {
        byte[] ciphertext = Base64.getDecoder().decode(ciphertextBase64);

        // 检查是否以 "Salted__" 开头 (ASCII: Salted__)
        if (ciphertext.length < 16 || !new String(ciphertext, 0, 8).equals("Salted__")) {
            throw new IllegalArgumentException("Invalid ciphertext format: missing 'Salted__'");
        }

        // 提取 salt (8 bytes after "Salted__")
        byte[] salt = new byte[8];
        System.arraycopy(ciphertext, 8, salt, 0, 8);

        // 生成 key 和 iv：AES-256-CBC -> key=32, iv=16
        byte[] keyIv = evpKDF(password.getBytes("UTF-8"), 32, 16, salt);
        byte[] key = new byte[32];
        byte[] iv = new byte[16];
        System.arraycopy(keyIv, 0, key, 0, 32);
        System.arraycopy(keyIv, 32, iv, 0, 16);

        // 密文数据（从第16字节开始）
        byte[] encryptedData = new byte[ciphertext.length - 16];
        System.arraycopy(ciphertext, 16, encryptedData, 0, encryptedData.length);

        // 解密
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

        byte[] decrypted = cipher.doFinal(encryptedData);
        return new String(decrypted, "UTF-8");
    }

    /**
     * 正确实现 evpKDF (OpenSSL 兼容)
     * @param password 密码字节数组
     * @param keySize key 大小（字节）
     * @param ivSize iv 大小（字节）
     * @param salt salt（8字节）
     * @return key + iv 拼接数组（长度 = keySize + ivSize）
     */
    private static byte[] evpKDF(byte[] password, int keySize, int ivSize, byte[] salt) {
        try {
            int targetKeySize = keySize + ivSize;
            int hashLen = 16; // MD5 输出长度
            int numRounds = (targetKeySize + hashLen - 1) / hashLen; // 向上取整
            byte[] result = new byte[targetKeySize];

            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] digest = new byte[0];

            for (int i = 0; i < numRounds; i++) {
                md5.reset();
                // digest_prev + password + salt
                md5.update(digest);
                md5.update(password);
                md5.update(salt);
                digest = md5.digest();

                // 拷贝到 result
                System.arraycopy(digest, 0, result, i * hashLen,
                        Math.min(digest.length, targetKeySize - i * hashLen));
            }

            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}