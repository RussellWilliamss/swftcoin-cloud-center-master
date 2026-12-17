package com.swftcoin.infrastructure.blockchain.eth.patex;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PATEXBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.patex.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "patexApi";
    }
}
