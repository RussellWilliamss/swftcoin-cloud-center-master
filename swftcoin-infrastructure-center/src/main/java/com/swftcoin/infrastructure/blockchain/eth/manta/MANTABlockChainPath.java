package com.swftcoin.infrastructure.blockchain.eth.manta;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MANTABlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.manta.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "mantaApi";
    }
}
