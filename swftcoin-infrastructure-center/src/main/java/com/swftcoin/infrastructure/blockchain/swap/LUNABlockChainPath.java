package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class LUNABlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "LUNA";
    }
    @Override
    public String getAddressRegex() {
        return "^(terra1)[0-9a-z]{38}$";
    }
}