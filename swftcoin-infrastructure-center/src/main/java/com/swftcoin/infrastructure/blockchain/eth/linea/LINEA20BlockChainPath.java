package com.swftcoin.infrastructure.blockchain.eth.linea;

import com.swftcoin.infrastructure.blockchain.eth.cfx.CFXBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LINEA20BlockChainPath extends LINEABlockChainPath{
    @Override
    @Value("${blockchain.linea20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.linea20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.linea20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
