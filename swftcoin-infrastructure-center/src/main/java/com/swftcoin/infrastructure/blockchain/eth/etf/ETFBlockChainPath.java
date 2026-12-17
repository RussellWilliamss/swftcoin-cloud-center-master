package com.swftcoin.infrastructure.blockchain.eth.etf;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ETFBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.etf.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "etfApi";
    }
}
