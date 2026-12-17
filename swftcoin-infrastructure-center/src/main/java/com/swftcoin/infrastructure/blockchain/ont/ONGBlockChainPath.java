package com.swftcoin.infrastructure.blockchain.ont;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ONGBlockChainPath extends ONTBlockChainPath {
    @Override
    @Value("${blockchain.ong.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
