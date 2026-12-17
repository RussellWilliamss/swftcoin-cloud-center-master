package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class XVGBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "XVG";
    }
    @Override
    public String getAddressRegex() {
        return "^(D)[A-Za-z0-9]{33}$";
    }
}
