package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WHIVEBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.whive.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
