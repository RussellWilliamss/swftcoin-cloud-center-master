package com.swftcoin.infrastructure.blockchain.eth.ape;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class APECHAINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ape.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "apeApi";
    }
}