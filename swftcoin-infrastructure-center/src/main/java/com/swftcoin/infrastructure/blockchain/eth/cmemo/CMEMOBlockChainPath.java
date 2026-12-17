package com.swftcoin.infrastructure.blockchain.eth.cmemo;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CMEMOBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.cmemo.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "cmemoApi";
    }
}
