package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class ONEBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "ONE";
    }
    @Override
    public String getAddressRegex() {
        return "^(one1)[a-z0-9]{38}$";
    }
}
