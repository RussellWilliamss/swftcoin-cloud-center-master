package com.swftcoin.infrastructure.blockchain.mobi;

import com.swftcoin.infrastructure.blockchain.eos.EOSBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class USDCXLMBlockChainPath extends MOBIBlockChainPath {
    @Override
    @Value("${blockchain.usdcxlm.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

}
