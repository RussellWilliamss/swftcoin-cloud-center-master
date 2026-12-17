package com.swftcoin.infrastructure.utils;

public class PasswordSecurityHelper {


    /** 采用谷壳宝的加密方式对密码进行加密
     * @param password
     * @return
     */
    public static String goocoinEncode(String password){
        SHA256 sha256Hash = new SHA256();
        String encode = sha256Hash.encode(password);
        return encryptPassword(encode);
    }

    public static String encryptPassword(String password) {
        MD5 md5 = new MD5();
        SHA1 sha1 = new SHA1();
        SHA256 sha256 = new SHA256();
        return md5.encode(md5.encode(reOrganizeString(sha256.encode(md5.encode(sha1.encode(md5.encode(sha256.encode(reOrganizeString(password)))))))));
    }


    public static String reOrganizeString(String s) {
        int primeInt = 17;
        StringBuilder sb = new StringBuilder();
        for (int i=0 ;i < primeInt; i++) {
            for(int j = i; j < s.length();j+=primeInt) {
                sb.append(s.charAt(j));
            }
        }
        return sb.toString();
    }

}
