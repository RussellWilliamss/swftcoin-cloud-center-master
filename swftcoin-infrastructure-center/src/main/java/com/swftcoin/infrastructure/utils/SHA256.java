package com.swftcoin.infrastructure.utils;


public class SHA256 extends BaseMessageDigest{
	private static final String ENC_NAME = "SHA-256";

    @Override
    public String getAlgorithm() {
        return ENC_NAME;
    }
}
