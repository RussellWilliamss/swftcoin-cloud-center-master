package com.swftcoin.infrastructure.blockchain.btc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class USDTBlockChainPath extends BTCBlockChainPath {
    @Override
    @Value("${blockchain.usdt.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.usdt.checkaddr}")
    public void setCheckaddr(String checkaddr) {
        super.setCheckaddr(checkaddr);
    }


}
