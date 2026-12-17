package com.swftcoin.infrastructure.blockchain.eth.heco;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HTHECOBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.htheco.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "hecoApi";
    }
}
