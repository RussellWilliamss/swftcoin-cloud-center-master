/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.eth.avax;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AVAXCCHAIN20BlockChainPath extends AVAXCCHAINBlockChainPath {
    @Override
    @Value("${blockchain.avaxcchain20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.avaxcchain20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.avaxcchain20.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    @Override
    public String getAddress() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getAddressField();
    }

    @Override
    public String getConfirm() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getConfirmField();
    }

    @Override
    public String getTx() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getTxField();
    }

    @Override
    public String getTransactionReceipt() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getTransactionReceiptField();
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
