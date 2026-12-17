package com.swftcoin.infrastructure.blockchain.eth.pego;

import com.swftcoin.infrastructure.blockchain.eth.base.BASEBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PEGO20BlockChainPath extends PEGOBlockChainPath{
    @Override
    @Value("${blockchain.pego20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.pego20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.pego20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
