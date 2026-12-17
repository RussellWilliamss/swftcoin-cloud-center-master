package com.swftcoin.infrastructure.blockchain.eth.ame;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class AMEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.ame.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "ameApi";
    }
}
