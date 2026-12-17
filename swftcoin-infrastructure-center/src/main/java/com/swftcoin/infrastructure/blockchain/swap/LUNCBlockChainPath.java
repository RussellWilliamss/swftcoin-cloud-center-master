package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class LUNCBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "LUNC";
    }
    @Override
    public String getAddressRegex() {
        return "^(terra1)[0-9a-z]{38}$";
    }
}