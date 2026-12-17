package com.swftcoin.infrastructure.blockchain.etp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DNABlockChainPath extends ETPBlockChainPath {
    @Override
    @Value("${blockchain.dna.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
}
