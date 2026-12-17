package com.swftcoin.infrastructure.blockchain.eth.onchain;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ONCHAINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.onchain.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "onchainApi";
    }
}