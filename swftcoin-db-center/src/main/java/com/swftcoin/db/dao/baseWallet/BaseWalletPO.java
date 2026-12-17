package com.swftcoin.db.dao.baseWallet;

import java.util.Date;

public class BaseWalletPO {
    private Long id;

    private String coinCode;

    private String address;

    private String label;

    private String balance;

    private String accountId;

    private Date createTime;

    private Date updateTime;

    private String bridgersAddress;

    private String bridgersBalance;
    private String bridgersAddress2;
    private String bridgersBalance2;
    private String aggregatorAddress;
    private String aggregatorBalance;
    private String crosschainxAddress;
    private String crosschainxBalance;
    private String isAvail;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label == null ? null : label.trim();
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance == null ? null : balance.trim();
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId == null ? null : accountId.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getBridgersAddress() {
        return bridgersAddress;
    }

    public void setBridgersAddress(String bridgersAddress) {
        this.bridgersAddress = bridgersAddress;
    }

    public String getBridgersBalance() {
        return bridgersBalance;
    }

    public void setBridgersBalance(String bridgersBalance) {
        this.bridgersBalance = bridgersBalance;
    }

    public String getAggregatorAddress() {
        return aggregatorAddress;
    }

    public void setAggregatorAddress(String aggregatorAddress) {
        this.aggregatorAddress = aggregatorAddress;
    }

    public String getAggregatorBalance() {
        return aggregatorBalance;
    }

    public void setAggregatorBalance(String aggregatorBalance) {
        this.aggregatorBalance = aggregatorBalance;
    }

    public String getIsAvail() {
        return isAvail;
    }

    public void setIsAvail(String isAvail) {
        this.isAvail = isAvail;
    }

    public String getBridgersAddress2() {
        return bridgersAddress2;
    }

    public void setBridgersAddress2(String bridgersAddress2) {
        this.bridgersAddress2 = bridgersAddress2;
    }

    public String getBridgersBalance2() {
        return bridgersBalance2;
    }

    public void setBridgersBalance2(String bridgersBalance2) {
        this.bridgersBalance2 = bridgersBalance2;
    }

    public String getCrosschainxAddress() {
        return crosschainxAddress;
    }

    public void setCrosschainxAddress(String crosschainxAddress) {
        this.crosschainxAddress = crosschainxAddress;
    }

    public String getCrosschainxBalance() {
        return crosschainxBalance;
    }

    public void setCrosschainxBalance(String crosschainxBalance) {
        this.crosschainxBalance = crosschainxBalance;
    }
}