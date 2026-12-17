package com.swftcoin.infrastructure.blockchain.eth.vana;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class VANABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.vana.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "vanaApi";
    }
}