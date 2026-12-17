package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ESNBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.esn.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
