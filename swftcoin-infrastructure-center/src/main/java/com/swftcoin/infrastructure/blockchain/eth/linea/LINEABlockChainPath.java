package com.swftcoin.infrastructure.blockchain.eth.linea;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LINEABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.linea.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "lineaApi";
    }
}
