package com.swftcoin.infrastructure.blockchain.aelf;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class USDTAELFBlockChainPath extends AELFBlockChainPath{
    @Override
    @Value("${blockchain.usdtAelf.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.usdtAelf.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
}
