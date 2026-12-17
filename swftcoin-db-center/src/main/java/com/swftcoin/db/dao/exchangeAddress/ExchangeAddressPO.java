package com.swftcoin.db.dao.exchangeAddress;

import java.util.Date;

public class ExchangeAddressPO {
    private Long id;

    private String exName;

    private String isAvail;

    private String exCoinCode;

    private String exAddress;

    private String exMemo;

    private String remark;

    private String cacheKey;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsAvail() {
        return isAvail;
    }

    public void setIsAvail(String isAvail) {
        this.isAvail = isAvail;
    }

    public String getExName() {
        return exName;
    }

    public void setExName(String exName) {
        this.exName = exName == null ? null : exName.trim();
    }

    public String getExCoinCode() {
        return exCoinCode;
    }

    public void setExCoinCode(String exCoinCode) {
        this.exCoinCode = exCoinCode == null ? null : exCoinCode.trim();
    }

    public String getExAddress() {
        return exAddress;
    }

    public void setExAddress(String exAddress) {
        this.exAddress = exAddress == null ? null : exAddress.trim();
    }

    public String getExMemo() {
        return exMemo;
    }

    public void setExMemo(String exMemo) {
        this.exMemo = exMemo == null ? null : exMemo.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getCacheKey() {
        return cacheKey;
    }

    public void setCacheKey(String cacheKey) {
        this.cacheKey = cacheKey == null ? null : cacheKey.trim();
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