package com.swftcoin.infrastructure.blockchain.eth.xlayer;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XLAYERBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.xlayer.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "xlayerApi";
    }
}