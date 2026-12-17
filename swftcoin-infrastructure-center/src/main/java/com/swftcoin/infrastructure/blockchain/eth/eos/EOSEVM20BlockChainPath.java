package com.swftcoin.infrastructure.blockchain.eth.eos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EOSEVM20BlockChainPath extends EOSEVMBlockChainPath {
    @Override
    @Value("${blockchain.eosevm20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.eosevm20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.eosevm20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
