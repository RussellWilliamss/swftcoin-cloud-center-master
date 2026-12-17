package com.swftcoin.infrastructure.blockchain.eth.opbnb;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OPBNBBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.opbnb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "opbnbApi";
    }
}
