/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.trx;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class TRX20BlockChainPath extends TRXBlockChainPath {
    @Override
    @Value("${blockchain.trx20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.trx20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.trx20.send}")
    public void setSend(String send) {
        super.setSend(send);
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
