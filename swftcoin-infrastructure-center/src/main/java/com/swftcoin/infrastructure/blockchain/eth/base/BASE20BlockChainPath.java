package com.swftcoin.infrastructure.blockchain.eth.base;

import com.swftcoin.infrastructure.blockchain.eth.cfx.CFXBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BASE20BlockChainPath extends BASEBlockChainPath{
    @Override
    @Value("${blockchain.base20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.base20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.base20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
