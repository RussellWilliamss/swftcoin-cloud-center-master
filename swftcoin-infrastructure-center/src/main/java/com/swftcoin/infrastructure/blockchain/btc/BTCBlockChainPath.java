package com.swftcoin.infrastructure.blockchain.btc;

import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BTCBlockChainPath extends BaseBlockChainPath {

    @Value("${blockchain.btc.checkaddr}")
    private String checkaddr; // 检查是否为BTC地址接口
    @Value("${blockchain.btc.confirm}")
    private String confirm; // 交易确认的区块数量
    @Value("${blockchain.btc.list.accounts}")
    private String listAccounts; // 查询所有账户
    @Value("${blockchain.btc.listtransactions}")
    private String listTransactions;	//根据账户ID获取交易列表
    @Value("${blockchain.btc.balancebyaccountid}")
    private String balanceByAccountId;	//根据账户ID查询余额

    @Value("${blockchain.btc.sendByPKMemo}")
    private String sendByPKMemo;	//离线发布
    @Value("${blockchain.btc.getBalanceOffline}")
    private String getBalanceOffline;

    @Override
    @Value("${blockchain.btc.prefix}")
    public void setPrefix(String prefix) {
        super.setPrefix(prefix);
    }

    @Override
    public String getType() {
        return "BTC";
    }

    public String getCheckaddr() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + checkaddr;
    }

    public void setCheckaddr(String checkaddr) {
        this.checkaddr = checkaddr;
    }

    public String getConfirm() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + confirm;
    }

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }

    public String getListAccounts() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + listAccounts;
    }

    public void setListAccounts(String listAccounts) {
        this.listAccounts = listAccounts;
    }

    public String getListTransactions() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + listTransactions;
    }

    public void setListTransactions(String listTransactions) {
        this.listTransactions = listTransactions;
    }

    public String getBalanceByAccountId() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + balanceByAccountId;
    }

    public void setBalanceByAccountId(String balanceByAccountId) {
        this.balanceByAccountId = balanceByAccountId;
    }

    public String getSendByPKMemo() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + sendByPKMemo;
    }

    public void setSendByPKMemo(String sendByPKMemo) {
        this.sendByPKMemo = sendByPKMemo;
    }

    public String getGetBalanceOffline() {
        return this.getDomain() + "/" + this.getPrefix() + "/" + getBalanceOffline;
    }

    public void setGetBalanceOffline(String getBalanceOffline) {
        this.getBalanceOffline = getBalanceOffline;
    }
}
