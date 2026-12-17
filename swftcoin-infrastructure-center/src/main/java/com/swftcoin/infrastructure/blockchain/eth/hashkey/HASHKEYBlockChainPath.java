package com.swftcoin.infrastructure.blockchain.eth.hashkey;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HASHKEYBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.hashkey.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "hashkeyApi";
    }
}