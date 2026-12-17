/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.blockchain.algo;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;

import com.swftcoin.infrastructure.blockchain.swap.SWAPBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ALGOBlockChainPath extends SWAPBlockChainPath {

    @Value("${blockchain.algo.confirm}")
    private String confirm;                        //根据交易id查询区块确认数
    @Value("${blockchain.algo.blockcount}")
    private String currencyBlockNumber;           //获取ALGO当前的区块高度
    @Value("${blockchain.algo.block}")
    private String block;                          //获取ALGO当前的区块上的交易信息
    @Value("${blockchain.algo.checkaddr}")
    private String validateAddress;

    @Override
    public String getType() {
        return "ALGO";
    }
    @Override
    public String getAddressRegex(){
        return "^[A-Z0-9]{58,58}$";
    }

    @Override
    @Value("${blockchain.algo.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.algo.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.algo.send}")
    public void setSend(String send) {
        super.setSend(send);
    }




    public String getPrefixField(){
        return "algoApi";
    }
    public String getConfirmField(){
        return this.confirm;
    }
    public String getCurrencyBlockNumberField(){
        return this.currencyBlockNumber;
    }
    public String getBlockField(){
        return this.block;
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + confirm;
    }

    public void setBlocknum(String confirm) {
        this.confirm = confirm;
    }

    public String getCurrencyBlockNumber() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + currencyBlockNumber;
    }

    public void setCurrencyBlockNumber(String currencyBlockNumber) {
        this.currencyBlockNumber = currencyBlockNumber;
    }

    public String getBlock() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }

    public String getValidateAddress() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + validateAddress;
    }
}
