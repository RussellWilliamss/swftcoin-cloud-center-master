package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class ADABlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "ADA";
    }
    @Override
    public String getAddressRegex() {
        return "^(([0-9A-Za-z]{57,59})|([0-9A-Za-z]{100,104}))$";
    }
}
