package com.swftcoin.infrastructure.blockchain.ton;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TON20BlockChainPath extends TONBlockChainPath {
    @Override
    @Value("${blockchain.ton20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.ton20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
