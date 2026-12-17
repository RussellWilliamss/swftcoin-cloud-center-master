package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class DASHBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "DASH";
    }
    @Override
    public String getAddressRegex() {
        return "^[X|7][0-9A-Za-z]{33}$";
    }
}
