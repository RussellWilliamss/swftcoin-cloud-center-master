package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class DCRBlockChainPath extends SWAPBlockChainPath {
    @Override
    public String getType() {
        return "DCR";
    }
    @Override
    public String getAddressRegex() {
        return "^(Ds|Dc)[0-9A-Za-z]{33}$";
    }
}
