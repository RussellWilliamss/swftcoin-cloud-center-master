package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class ZENBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "ZEN";
    }
    @Override
    public String getAddressRegex() {
        return "^(z)[0-9A-za-z]{34}$";
    }
}
