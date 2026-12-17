/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.hpb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HPB20BlockChainPath extends HPBBlockChainPath {

    @Override
    @Value("${blockchain.hpb20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.hpb20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.hpb20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getPrefixField(){
        return "hpbApi";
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
    public String getTransactionReceipt() {
        return super.getDomain() + "/" + super.getPrefix() + "/" + super.getTransactionReceipt();
    }

    @Override
    public String getCurrencyBlockNumber() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getCurrencyBlockNumberField();
    }

    @Override
    public String getBlock() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getBlockField();
    }
}
