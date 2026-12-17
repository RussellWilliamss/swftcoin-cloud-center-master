package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class KSMBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "KSM";
    }
    @Override
    public String getAddressRegex() {
        return "^[0-9a-z-A-Z]{44,50}$";
    }
}
