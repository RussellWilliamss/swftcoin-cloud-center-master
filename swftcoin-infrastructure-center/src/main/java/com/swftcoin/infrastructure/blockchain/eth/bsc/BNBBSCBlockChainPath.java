package com.swftcoin.infrastructure.blockchain.eth.bsc;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BNBBSCBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.bnbbsc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "bscApi";
    }
}
