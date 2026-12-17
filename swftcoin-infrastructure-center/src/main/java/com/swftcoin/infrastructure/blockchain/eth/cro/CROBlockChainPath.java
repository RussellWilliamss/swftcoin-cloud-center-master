package com.swftcoin.infrastructure.blockchain.eth.cro;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class CROBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.cro.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "croApi";
    }
}
