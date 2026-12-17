package com.swftcoin.infrastructure.blockchain.eth.kcc;


import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KCCBlockChainPath extends ETHBlockChainPath {

    @Override
    @Value("${blockchain.kcc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "kccApi";
    }
}
