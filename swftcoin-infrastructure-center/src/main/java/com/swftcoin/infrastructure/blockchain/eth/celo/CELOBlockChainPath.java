package com.swftcoin.infrastructure.blockchain.eth.celo;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CELOBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.celo.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "celoApi";
    }
}