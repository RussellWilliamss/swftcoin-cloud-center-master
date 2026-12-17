package com.swftcoin.infrastructure.blockchain.eth.moonriver;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MOONRIVERBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.moonriver.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "moonriverApi";
    }
}
