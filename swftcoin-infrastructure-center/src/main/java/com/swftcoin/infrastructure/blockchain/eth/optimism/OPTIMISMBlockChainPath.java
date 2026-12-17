package com.swftcoin.infrastructure.blockchain.eth.optimism;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;

@Component
public class OPTIMISMBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.optimism.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "optimismApi";
    }
}
