package com.swftcoin.infrastructure.blockchain.kaspa;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KASPA20BlockChainPath extends KASPABlockChainPath {
    @Override
    @Value("${blockchain.kaspa20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.kaspa20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }
    @Override
    @Value("${blockchain.kaspa20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    public String getAddress() {
        return super.getDomain() + "/" + super.getPrefix() + "/" + super.getAddressField();
    }

    @Override
    public String getConfirm() {
        return super.getDomain() + "/" + super.getPrefix() + "/" + super.getConfirm();
    }

    @Override
    public String getTx() {
        return super.getDomain() + "/" + super.getPrefix() + "/" + super.getTxField();
    }

    @Override
    public String getBlock() {
        return super.getDomain() + "/" + super.getPrefix() + "/" + super.getBlock();
    }
}
