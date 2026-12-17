package com.swftcoin.infrastructure.blockchain.eth.tt;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TTBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.tt.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }
    
    public String getPrefixField(){
        return "ttApi";
    }
}
