package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class AVAXBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "AVAX";
    }
    @Override
    public String getAddressRegex() {
        return "^(X-avax)[0-9A-za-z]{39}$";
    }
}