package com.swftcoin.infrastructure.utils;

public class SHA1 extends BaseMessageDigest {
    private static final String ENC_NAME = "SHA1";

    @Override
    public String getAlgorithm() {
        return ENC_NAME;
    }

}
