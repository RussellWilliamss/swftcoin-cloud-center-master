package com.swftcoin.infrastructure.blockchain.aurora;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AURORA20BlockChainPath extends AURORABlockChainPath{
    @Override
    @Value("${blockchain.aurora20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.aurora20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.aurora20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
