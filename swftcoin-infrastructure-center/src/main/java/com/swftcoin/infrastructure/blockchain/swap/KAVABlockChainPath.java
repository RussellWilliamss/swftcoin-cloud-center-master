package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class KAVABlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "KAVA";
    }
    @Override
    public String getAddressRegex() {
        return "^(kava1)[0-9a-z]{38}$";
    }
}
