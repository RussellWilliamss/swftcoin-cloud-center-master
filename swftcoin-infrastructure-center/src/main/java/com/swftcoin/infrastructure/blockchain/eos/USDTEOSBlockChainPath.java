package com.swftcoin.infrastructure.blockchain.eos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class USDTEOSBlockChainPath extends VAULTABlockChainPath {
    @Override
    @Value("${blockchain.usdteos.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
