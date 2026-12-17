package com.swftcoin.db.dao.stakingOrder;

import java.util.Date;

public class StakingOrderPO {
    private Long id;

    private String orderId;

    private String address;

    private String coinCode;

    private String amount;

    private String hash;

    private String toAddress;

    private String interestRate;

    private String nonce;

    private Date depositTime;

    private Date ransomTime;

    private String totalRevenue;

    private String unreceivedRevenue;

    private String lastRevenue;

    private String status;

    private String source;

    private String ipAddress;

    private String port;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private String redemptionDays;

    private String utmSource;
    private String platformSource;

    private String stakingAddress;
    private String resourceCode;
    private String renewalDays;

    public String getResourceCode() {
        return resourceCode;
    }

    public void setResourceCode(String resourceCode) {
        this.resourceCode = resourceCode;
    }

    public String getStakingAddress() {
        return stakingAddress;
    }

    public void setStakingAddress(String stakingAddress) {
        this.stakingAddress = stakingAddress;
    }

    public String getToAddress() {
        return toAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount == null ? null : amount.trim();
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash == null ? null : hash.trim();
    }

    public String getNonce() {
        return nonce;
    }

    public void setNonce(String nonce) {
        this.nonce = nonce == null ? null : nonce.trim();
    }

    public Date getDepositTime() {
        return depositTime;
    }

    public void setDepositTime(Date depositTime) {
        this.depositTime = depositTime;
    }

    public Date getRansomTime() {
        return ransomTime;
    }

    public void setRansomTime(Date ransomTime) {
        this.ransomTime = ransomTime;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue == null ? null : totalRevenue.trim();
    }

    public String getUnreceivedRevenue() {
        return unreceivedRevenue;
    }

    public void setUnreceivedRevenue(String unreceivedRevenue) {
        this.unreceivedRevenue = unreceivedRevenue == null ? null : unreceivedRevenue.trim();
    }

    public String getLastRevenue() {
        return lastRevenue;
    }

    public void setLastRevenue(String lastRevenue) {
        this.lastRevenue = lastRevenue == null ? null : lastRevenue.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public String getRedemptionDays() {
        return redemptionDays;
    }

    public void setRedemptionDays(String redemptionDays) {
        this.redemptionDays = redemptionDays;
    }

    public String getUtmSource() {
        return utmSource;
    }

    public void setUtmSource(String utmSource) {
        this.utmSource = utmSource;
    }

    public String getPlatformSource() {
        return platformSource;
    }

    public void setPlatformSource(String platformSource) {
        this.platformSource = platformSource;
    }

    public String getRenewalDays() {
        return renewalDays;
    }

    public void setRenewalDays(String renewalDays) {
        this.renewalDays = renewalDays;
    }
}