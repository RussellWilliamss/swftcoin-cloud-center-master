package com.swftcoin.infrastructure.blockchain.eth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PIBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.pi.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.eth.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }
}
