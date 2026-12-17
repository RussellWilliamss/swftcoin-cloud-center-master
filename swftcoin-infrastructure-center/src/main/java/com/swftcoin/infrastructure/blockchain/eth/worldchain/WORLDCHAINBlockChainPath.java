package com.swftcoin.infrastructure.blockchain.eth.worldchain;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WORLDCHAINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.worldchain.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "worldchainApi";
    }
}