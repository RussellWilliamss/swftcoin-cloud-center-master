package com.swftcoin.db.dao.tokenHolder;

import java.util.Date;

public class TokenHolderPO {
    private Long id;

    private String tokenAddress;

    private String holderAddress;

    private String holderAmount;

    private String costAmount;

    private String platform;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenAddress() {
        return tokenAddress;
    }

    public void setTokenAddress(String tokenAddress) {
        this.tokenAddress = tokenAddress == null ? null : tokenAddress.trim();
    }

    public String getHolderAddress() {
        return holderAddress;
    }

    public void setHolderAddress(String holderAddress) {
        this.holderAddress = holderAddress == null ? null : holderAddress.trim();
    }

    public String getHolderAmount() {
        return holderAmount;
    }

    public void setHolderAmount(String holderAmount) {
        this.holderAmount = holderAmount == null ? null : holderAmount.trim();
    }

    public String getCostAmount() {
        return costAmount;
    }

    public void setCostAmount(String costAmount) {
        this.costAmount = costAmount == null ? null : costAmount.trim();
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

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}