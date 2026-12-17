package com.swftcoin.swap.api.vo.staking;

import java.io.Serializable;

public class ProjectListVo implements Serializable {
    private String id;
    private String coinCode;
    private String interestRate;
    private String redemptionDays;
    private String minDepositAmt;
    private String maxDepositAmt;
    private String minWithdrawAmt;
    private String totalDepositAmt;
    private String lockPosition;

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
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

    public String getMinDepositAmt() {
        return minDepositAmt;
    }

    public void setMinDepositAmt(String minDepositAmt) {
        this.minDepositAmt = minDepositAmt;
    }

    public String getMinWithdrawAmt() {
        return minWithdrawAmt;
    }

    public void setMinWithdrawAmt(String minWithdrawAmt) {
        this.minWithdrawAmt = minWithdrawAmt;
    }

    public String getTotalDepositAmt() {
        return totalDepositAmt;
    }

    public void setTotalDepositAmt(String totalDepositAmt) {
        this.totalDepositAmt = totalDepositAmt;
    }

    public String getLockPosition() {
        return lockPosition;
    }

    public void setLockPosition(String lockPosition) {
        this.lockPosition = lockPosition;
    }

    public String getMaxDepositAmt() {
        return maxDepositAmt;
    }

    public void setMaxDepositAmt(String maxDepositAmt) {
        this.maxDepositAmt = maxDepositAmt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
