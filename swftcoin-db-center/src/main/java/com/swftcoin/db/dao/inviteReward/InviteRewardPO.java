package com.swftcoin.db.dao.inviteReward;

import java.util.Date;

public class InviteRewardPO {
    private Integer id;

    private String userNo;

    private String referrer;

    private String swapCount;

    private String lastCount;

    private String totalSwftcFees;

    private String lastSwftcFees;

    private Date createTime;

    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getReferrer() {
        return referrer;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer == null ? null : referrer.trim();
    }

    public String getSwapCount() {
        return swapCount;
    }

    public void setSwapCount(String swapCount) {
        this.swapCount = swapCount == null ? null : swapCount.trim();
    }

    public String getLastCount() {
        return lastCount;
    }

    public void setLastCount(String lastCount) {
        this.lastCount = lastCount == null ? null : lastCount.trim();
    }

    public String getTotalSwftcFees() {
        return totalSwftcFees;
    }

    public void setTotalSwftcFees(String totalSwftcFees) {
        this.totalSwftcFees = totalSwftcFees == null ? null : totalSwftcFees.trim();
    }

    public String getLastSwftcFees() {
        return lastSwftcFees;
    }

    public void setLastSwftcFees(String lastSwftcFees) {
        this.lastSwftcFees = lastSwftcFees == null ? null : lastSwftcFees.trim();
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
}