package com.swftcoin.swap.api.vo.staking;

import java.io.Serializable;

public class PositionListVo implements Serializable {
    private String orderId;
    private String coinCode;
    private String redemptionDays;
    private String interestRate;
    private String amount;
    private String status;
    private String totalRevenue;
    private String unreceivedRevenue;
    private String ransomTime;
    private String createTime;
    private String minWithdrawAmt;
    private String isRenewal;
    private String configId;
    private String renewalDays;


    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getRedemptionDays() {
        return redemptionDays;
    }

    public void setRedemptionDays(String redemptionDays) {
        this.redemptionDays = redemptionDays;
    }

    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public String getUnreceivedRevenue() {
        return unreceivedRevenue;
    }

    public void setUnreceivedRevenue(String unreceivedRevenue) {
        this.unreceivedRevenue = unreceivedRevenue;
    }


    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getRansomTime() {
        return ransomTime;
    }

    public void setRansomTime(String ransomTime) {
        this.ransomTime = ransomTime;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getMinWithdrawAmt() {
        return minWithdrawAmt;
    }

    public void setMinWithdrawAmt(String minWithdrawAmt) {
        this.minWithdrawAmt = minWithdrawAmt;
    }

    public String getIsRenewal() {
        return isRenewal;
    }

    public void setIsRenewal(String isRenewal) {
        this.isRenewal = isRenewal;
    }

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getRenewalDays() {
        return renewalDays;
    }

    public void setRenewalDays(String renewalDays) {
        this.renewalDays = renewalDays;
    }
}
