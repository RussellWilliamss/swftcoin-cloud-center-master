package com.swftcoin.infrastructure.blockchain.eth.patex;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PATEX20BlockChainPath extends PATEXBlockChainPath {
    @Override
    @Value("${blockchain.patex20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.patex20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.patex20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
