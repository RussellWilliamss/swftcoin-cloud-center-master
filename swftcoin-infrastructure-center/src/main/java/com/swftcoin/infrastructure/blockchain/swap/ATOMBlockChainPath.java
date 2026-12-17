package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class ATOMBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "ATOM";
    }
    @Override
    public String getAddressRegex() {
        return "^(cosmos1)[0-9a-z]{38}$";
    }
}
