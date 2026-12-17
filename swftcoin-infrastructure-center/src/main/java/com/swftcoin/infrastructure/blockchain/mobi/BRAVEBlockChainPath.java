package com.swftcoin.infrastructure.blockchain.mobi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BRAVEBlockChainPath extends MOBIBlockChainPath {

    @Override
    @Value("${blockchain.brave.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
