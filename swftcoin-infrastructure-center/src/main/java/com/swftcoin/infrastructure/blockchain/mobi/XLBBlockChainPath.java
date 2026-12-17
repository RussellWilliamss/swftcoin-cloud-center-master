package com.swftcoin.infrastructure.blockchain.mobi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XLBBlockChainPath extends MOBIBlockChainPath {

    @Override
    @Value("${blockchain.xlb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
