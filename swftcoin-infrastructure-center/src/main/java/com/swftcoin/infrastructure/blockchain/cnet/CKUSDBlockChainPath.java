package com.swftcoin.infrastructure.blockchain.cnet;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CKUSDBlockChainPath extends CNETBlockChainPath {
    @Override
    @Value("${blockchain.ckusd.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
}
