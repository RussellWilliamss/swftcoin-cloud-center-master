package com.swftcoin.infrastructure.blockchain.eth.DC;


import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DCBlockChainPath extends ETHBlockChainPath {

    @Override
    @Value("${blockchain.dc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "dcApi";
    }

}
