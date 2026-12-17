package com.swftcoin.infrastructure.blockchain.eth.zkSync;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ZKSYNC20BlockChainPath extends ZKSYNCBlockChainPath {
    @Override
    @Value("${blockchain.zkSync20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.zkSync20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.zkSync20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
