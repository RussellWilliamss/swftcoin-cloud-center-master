package com.swftcoin.infrastructure.blockchain.eth.scroll;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SCROLL20BlockChainPath extends SCROLLBlockChainPath {
    @Override
    @Value("${blockchain.scroll20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.scroll20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.scroll20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
