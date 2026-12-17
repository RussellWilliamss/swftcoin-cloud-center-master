package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class STRKBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType() {
        return "STRK";
    }
    @Override
    public String getAddressRegex() {
        return "^(0x)[0-9A-Za-z]{64}$";
    }
}
