package com.swftcoin.infrastructure.blockchain.eth.pls;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PLSBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.pls.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "plsApi";
    }
}
