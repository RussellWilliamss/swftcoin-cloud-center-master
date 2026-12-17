package com.swftcoin.infrastructure.blockchain.eth.merlin;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MERLINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.merlin.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "merlinApi";
    }
}