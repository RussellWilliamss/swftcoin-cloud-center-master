package com.swftcoin.infrastructure.blockchain.eos;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EOSBlockChainPath extends VAULTABlockChainPath {

    @Override
    @Value("${blockchain.eos.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.eos.confirm}")
    public void setConfirm(String confirm) {
        super.setConfirm(confirm);

    }
}
