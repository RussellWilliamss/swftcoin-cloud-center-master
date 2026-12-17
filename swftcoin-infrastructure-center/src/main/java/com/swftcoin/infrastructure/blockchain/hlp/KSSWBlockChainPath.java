package com.swftcoin.infrastructure.blockchain.hlp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component(value = "KSS_WBlockChainPath")
public class KSSWBlockChainPath extends HLPBlockChainPath {
    @Override
    @Value("${blockchain.kss_w.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
