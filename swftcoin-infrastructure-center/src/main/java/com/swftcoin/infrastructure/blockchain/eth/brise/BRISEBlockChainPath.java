package com.swftcoin.infrastructure.blockchain.eth.brise;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BRISEBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.brise.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "briseApi";
    }
}
