/*
 * Copyright (C) 2022 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.nadu;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NDAUBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.ndau.blockcount}")
    private String blockCount;
    @Value("${blockchain.ndau.block}")
    private String block;
    @Value("${blockchain.ndau.confirm}")
    private String confirm;


    @Override
    public String getType() {
        return "NDAU";
    }

    @Override
    @Value("${blockchain.ndau.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.ndau.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.ndau.send}")
    public void setSend(String send) {
        super.setSend(send);
    }

    public String getPrefixField() {
        return "ndauApi";
    }
    public String getConfirmField(){
        return this.confirm;
    }


    public String getBlockCountField(){
        return this.blockCount;
    }

    public String getBlockField() {
        return this.block;
    }

    public String getBlockCount() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + blockCount;
    }

    public void setBlockCount(String blockCount) {
        this.blockCount = blockCount;
    }

    public String getBlock() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + confirm;
    }

    public void setConfirm(String confim) {
        this.confirm = confim;
    }

}
