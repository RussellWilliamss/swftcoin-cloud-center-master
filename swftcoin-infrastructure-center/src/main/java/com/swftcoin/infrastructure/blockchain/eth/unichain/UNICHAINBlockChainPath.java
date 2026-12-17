package com.swftcoin.infrastructure.blockchain.eth.unichain;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UNICHAINBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.unichain.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "unichainApi";
    }
}