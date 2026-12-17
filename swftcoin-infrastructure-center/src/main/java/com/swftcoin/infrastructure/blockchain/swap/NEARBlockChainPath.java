package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class NEARBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "NEAR";
    }
    @Override
    public String getAddressRegex() {
        return "^[a-z0-9_-]{1}[a-z0-9_.-]{0,62}[a-z0-9_-]{1}$";
    }
}
