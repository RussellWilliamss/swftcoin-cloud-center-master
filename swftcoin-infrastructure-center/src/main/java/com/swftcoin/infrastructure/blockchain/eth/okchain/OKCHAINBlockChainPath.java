package com.swftcoin.infrastructure.blockchain.eth.okchain;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OKCHAINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.okchain.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "okchainApi";
    }
}
