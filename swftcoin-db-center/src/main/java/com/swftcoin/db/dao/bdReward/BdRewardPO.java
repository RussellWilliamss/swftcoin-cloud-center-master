package com.swftcoin.db.dao.bdReward;

import java.util.Date;

public class BdRewardPO {
    private Integer id;

    private String walletName;

    private String batchNo;

    private String swapCount;

    private String usdtFees;

    private String rewardSwftc;

    private Date crateTime;

    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getWalletName() {
        return walletName;
    }

    public void setWalletName(String walletName) {
        this.walletName = walletName == null ? null : walletName.trim();
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo == null ? null : batchNo.trim();
    }

    public String getSwapCount() {
        return swapCount;
    }

    public void setSwapCount(String swapCount) {
        this.swapCount = swapCount == null ? null : swapCount.trim();
    }

    public String getUsdtFees() {
        return usdtFees;
    }

    public void setUsdtFees(String usdtFees) {
        this.usdtFees = usdtFees == null ? null : usdtFees.trim();
    }

    public String getRewardSwftc() {
        return rewardSwftc;
    }

    public void setRewardSwftc(String rewardSwftc) {
        this.rewardSwftc = rewardSwftc == null ? null : rewardSwftc.trim();
    }

    public Date getCrateTime() {
        return crateTime;
    }

    public void setCrateTime(Date crateTime) {
        this.crateTime = crateTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}