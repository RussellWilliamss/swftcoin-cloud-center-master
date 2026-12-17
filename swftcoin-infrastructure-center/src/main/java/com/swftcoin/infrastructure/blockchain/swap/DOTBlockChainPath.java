package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class DOTBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "DOT";
    }
    @Override
    public String getAddressRegex() {
        return "^(1)[0-9a-z-A-Z]{44,50}$";
    }
}
