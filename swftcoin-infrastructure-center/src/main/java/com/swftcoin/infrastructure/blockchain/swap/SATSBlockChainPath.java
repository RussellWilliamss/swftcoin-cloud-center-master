package com.swftcoin.infrastructure.blockchain.swap;

import org.springframework.stereotype.Component;

@Component
public class SATSBlockChainPath extends SWAPBlockChainPath{
    @Override
    public String getType() {
        return "1000SATS";
    }
    @Override
    public String getAddressRegex() {
        return "^[13][a-km-zA-HJ-NP-Z1-9]{25,34}$|^(bc1)[0-9A-Za-z]{39,59}$";
    }
}
