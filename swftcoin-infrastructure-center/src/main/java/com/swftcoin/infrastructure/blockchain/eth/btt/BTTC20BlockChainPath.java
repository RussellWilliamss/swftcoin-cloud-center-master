package com.swftcoin.infrastructure.blockchain.eth.btt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BTTC20BlockChainPath extends BTTCBlockChainPath {

    @Override
    @Value("${blockchain.bttc20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.bttc20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.bttc20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
