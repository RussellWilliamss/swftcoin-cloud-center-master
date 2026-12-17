package com.swftcoin.infrastructure.blockchain.hlp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GMBlockChainPath extends HLPBlockChainPath {
    @Override
    @Value("${blockchain.gm.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
