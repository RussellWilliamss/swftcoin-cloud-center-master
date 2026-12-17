package com.swftcoin.infrastructure.blockchain.eth.blast;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BLASTBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.blast.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "blastApi";
    }
}