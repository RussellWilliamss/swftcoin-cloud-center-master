package com.swftcoin.infrastructure.blockchain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * 区块链接口路径
 */
@Component
public class BaseBlockChainPath implements Serializable {
    @Value("${blockchain.default.prefix}")
    private String prefix;   //访问的api前缀
    @Value("${blockchain.default.domain}")
    private String domain;   //访问的域名或者IP  和 端口
    @Value("${blockchain.default.address}")
    private String address; // 获取新地址接口
    @Value("${blockchain.default.balance}")
    private String balance; // 获取余额接口
    @Value("${blockchain.default.send}")
    private String send; // 发送货币接口
    @Value("${blockchain.default.transaction}")
    private String tx; // 根据交易id查询查询
    private String type;//币种类型 ETH BTC MOBI
    @Value("${blockchain.default.confirm}")
    private String confirm; // 获取区块确认数
    @Value("${blockchain.default.balancebyaccount}")
    private String balanceByAccountId;

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getAddressField(){
        return this.address;
    }

    public String getTxField(){
        return this.tx;
    }

    public String getAddress() {
        return this.domain + "/" + this.prefix + "/" + this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBalance() {
        return this.domain + "/" + this.prefix + "/" + this.balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getSend() {
        return this.domain + "/" + this.prefix + "/" + this.send;
    }

    public void setSend(String send) {
        this.send = send;
    }

    public String getTx() {
        return this.domain + "/" + this.prefix + "/" + this.tx;
    }

    public String getConfirm() {
        return this.domain + "/" + this.prefix + "/" + this.confirm;
    }
    public String getBalanceByAccountId() {
        return this.domain + "/" + this.prefix + "/" + this.balanceByAccountId;
    }

    public void setConfirm(String confirm) {
        this.confirm = confirm;
    }

    public void setTx(String tx) {
        this.tx = tx;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBalanceByAccountId(String balanceByAccountId) {
        this.balanceByAccountId = balanceByAccountId;
    }
    
}
