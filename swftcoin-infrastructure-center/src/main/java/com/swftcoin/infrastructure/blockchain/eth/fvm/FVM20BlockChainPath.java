package com.swftcoin.infrastructure.blockchain.eth.fvm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FVM20BlockChainPath extends FVMBlockChainPath {
    @Override
    @Value("${blockchain.fvm20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.fvm20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.fvm20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
