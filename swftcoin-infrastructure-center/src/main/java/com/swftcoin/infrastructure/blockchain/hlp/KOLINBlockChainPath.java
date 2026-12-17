package com.swftcoin.infrastructure.blockchain.hlp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KOLINBlockChainPath extends HLPBlockChainPath {
    @Override
    @Value("${blockchain.kolin.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
