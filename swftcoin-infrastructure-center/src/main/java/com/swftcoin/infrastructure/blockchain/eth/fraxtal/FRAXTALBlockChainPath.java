package com.swftcoin.infrastructure.blockchain.eth.fraxtal;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FRAXTALBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.fraxtal.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "fraxtalApi";
    }
}