package com.swftcoin.infrastructure.blockchain.eth.meer;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class QITMEERBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.meer.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "meerApi";
    }
}
