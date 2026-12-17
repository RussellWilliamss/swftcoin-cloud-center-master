package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class HBARBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "HBAR";
    }
    @Override
    public String getAddressRegex() {
        return "^0[.]0[.]\\d{1,7}$";
    }
}
