package com.swftcoin.infrastructure.blockchain.eth.etc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class ETCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.etc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.eth.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }
}
