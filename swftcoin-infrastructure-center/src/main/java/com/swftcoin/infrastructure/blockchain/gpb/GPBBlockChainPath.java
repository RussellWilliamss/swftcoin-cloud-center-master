/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.gpb;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GPBBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.gpb.confirm}")
    private String confirm;

    @Value("${blockchain.gpb.validateAddress}")
    private String validateAddress;


    @Override
    public String getType() {
        return "GPB";
    }

    @Override
    @Value("${blockchain.gpb.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.gpb.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.gpb.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix()  + "/" + confirm;
    }

    public String getValidateAddress() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAddress;
    }
}
