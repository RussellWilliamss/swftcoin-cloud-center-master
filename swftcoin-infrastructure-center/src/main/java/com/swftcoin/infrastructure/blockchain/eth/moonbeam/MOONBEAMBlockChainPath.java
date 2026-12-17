package com.swftcoin.infrastructure.blockchain.eth.moonbeam;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MOONBEAMBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.moonbeam.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "moonbeamApi";
    }
}
