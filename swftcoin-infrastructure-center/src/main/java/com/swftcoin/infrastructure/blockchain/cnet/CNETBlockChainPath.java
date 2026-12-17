package com.swftcoin.infrastructure.blockchain.cnet;

import com.swftcoin.infrastructure.blockchain.btc.USDTBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CNETBlockChainPath extends USDTBlockChainPath {
    @Override
    @Value("${blockchain.cnet.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
}
