package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class STXBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "STX";
    }
    @Override
    public String getAddressRegex() {
        return "^(SP)([0123456789ABCDEFGHJKMNPQRSTVWXYZ]+)$";
    }
}
