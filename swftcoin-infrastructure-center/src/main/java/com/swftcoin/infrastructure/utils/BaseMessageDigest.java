package com.swftcoin.infrastructure.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public abstract class BaseMessageDigest {

    /**
     * convert the byte array to be Hex display string.
     * @param src
     * @return
     */
    public static String bytesToHexString(byte[] src){
        StringBuilder stringBuilder = new StringBuilder("");
        if (src == null || src.length <= 0) {
            return null;
        }

        for (int i=0; i < src.length; i++) {
            stringBuilder.append(Integer.toString( ( src[i] & 0xff ) + 0x100, 16).substring( 1 ));
        }
        return stringBuilder.toString().toUpperCase();
    }

    /**
     * Encode the source string to be a byte array.
     * @param strSrc
     * @return
     */
    public byte[] encodeToBytes(String strSrc) {
        byte[] bt = strSrc.getBytes();
        return encodeToBytes(bt);
    }

    public byte[] encodeToBytes(byte[] bytes) {
        try {
            MessageDigest md = MessageDigest.getInstance(getAlgorithm());
            md.update(bytes);
            return md.digest();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    /**
     * Used for bitcoin like address encoding.
     * @param input
     * @return
     */
    public byte[] doubleDegist(byte[] input) {
        return doubleDigest(input, 0, input.length);
    }

    /**
     * Calculates the SHA-256 hash of the given byte range, and then hashes the resulting hash again. This is
     * standard procedure in Bitcoin. The resulting hash is in big endian form.
     */
    public byte[] doubleDigest(byte[] input, int offset, int length) {
        try {
            MessageDigest md = MessageDigest.getInstance(getAlgorithm());
            md.reset();
            md.update(input, offset, length);
            return md.digest(md.digest());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return null;
    }


    /**
     * Encode the source string to be a Hex formatted String.
     * @param strSrc
     * @return
     */
    public String encode(String strSrc) {
        return bytesToHexString(encodeToBytes(strSrc));
    }

    public abstract String getAlgorithm();
}
