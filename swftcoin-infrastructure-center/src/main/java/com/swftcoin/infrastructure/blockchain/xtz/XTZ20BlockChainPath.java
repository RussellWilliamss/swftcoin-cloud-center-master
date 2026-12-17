/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.xtz;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class XTZ20BlockChainPath extends XTZBlockChainPath {


    @Override
    @Value("${blockchain.xtz20.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.xtz20.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.xtz20.send}")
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
    public String getCheckaddrField() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getCheckaddrField();
    }

    @Override
    public String getBlockCountField() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getBlockCountField();
    }

    @Override
    public String getBlock() {
        return super.getDomain() + "/" + super.getPrefixField() + "/" + super.getBlockField();
    }


}
