package com.swftcoin.infrastructure.blockchain.nas;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NAXBlockChainPath extends NASBlockChainPath {


    @Override
    public String getType() {
        return "NAX";
    }

    @Override
    @Value("${blockchain.nax.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.nax.confirm}")
    public void setConfirm(String confim) {
        super.setConfirm(confim);
    }
}
