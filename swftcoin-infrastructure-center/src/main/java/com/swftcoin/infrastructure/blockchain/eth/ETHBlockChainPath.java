package com.swftcoin.infrastructure.blockchain.eth;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ETHBlockChainPath extends BaseBlockChainPath {
    @Value("${blockchain.eth.confirm}")
    private String confirm;                        //根据交易id查询区块确认数
    @Value("${blockchain.eth.transactionReceipt}")
    private String transactionReceipt;            //根据交易id查询Receipt
    @Value("${blockchain.eth.currencyBlockNumber}")
    private String currencyBlockNumber;           //获取ETH当前的区块高度
    @Value("${blockchain.eth.block}")
    private String block;                          //获取ETH当前的区块上的交易信息
    @Value("${blockchain.eth.addressCode}")
    private String addressCode;

    @Override
    public String getType() {
        return "ETH";
    }

    @Override
    @Value("${blockchain.eth.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    @Value("${blockchain.eth.balance}")
    public void setBalance(String balance) {
        super.setBalance(balance);
    }

    @Override
    @Value("${blockchain.eth.send}")
    public void setSend(String send) {
        super.setSend(send);
    }


    public String getTransactionReceiptField(){
        return this.transactionReceipt;
    }
    public String getPrefixField(){
        return "ethApi";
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

    public String getTransactionReceipt() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + transactionReceipt;
    }

    public void setTransactionReceipt(String transactionReceipt) {
        this.transactionReceipt = transactionReceipt;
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

    public String getAddressCode() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + addressCode;
    }

    public void setAddressCode(String addressCode) {
        this.addressCode = addressCode;
    }
}
