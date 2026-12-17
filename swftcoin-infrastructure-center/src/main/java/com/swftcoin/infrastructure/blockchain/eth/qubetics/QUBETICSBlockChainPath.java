package com.swftcoin.infrastructure.blockchain.eth.qubetics;

import com.swftcoin.infrastructure.blockchain.eth.ETHBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class QUBETICSBlockChainPath extends ETHBlockChainPath {
    @Override
    @Value("${blockchain.qubetics.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    public String getPrefixField(){
        return "qubeticsApi";
    }
}