package com.swftcoin.infrastructure.blockchain.eth.cfx;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CFX20BlockChainPath extends CFXBlockChainPath{
    @Override
    @Value("${blockchain.cfx20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.cfx20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.cfx20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
