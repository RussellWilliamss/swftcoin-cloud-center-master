package com.swftcoin.infrastructure.utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

public class MD5 extends BaseMessageDigest {
    private static final String ENC_NAME = "MD5";
    @Override
    public String getAlgorithm() {
        return ENC_NAME;
    }

    public static byte[] createChecksum(String filename) throws Exception {
        InputStream fis =  new FileInputStream(filename);
        byte[] buffer = new byte[1024];
        MessageDigest complete = MessageDigest.getInstance(ENC_NAME);
        int numRead;

        do {
            numRead = fis.read(buffer);
            if (numRead > 0) {
                complete.update(buffer, 0, numRead);
            }
        } while (numRead != -1);

        fis.close();
        return complete.digest();
    }

    public static String getMD5Checksum(String filename) throws Exception {
        byte[] b = createChecksum(filename);

        return bytesToHexString(b);
    }

    public static String md5(String s) {
        try {
            MessageDigest complete = MessageDigest.getInstance(ENC_NAME);
            complete.update(s.getBytes("UTF-8"));
            return bytesToHexString(complete.digest());
        } catch(Exception e) {
            return null;
        }
    }
}
