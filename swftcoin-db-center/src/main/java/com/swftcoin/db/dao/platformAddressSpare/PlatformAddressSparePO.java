package com.swftcoin.db.dao.platformAddressSpare;

import java.util.Date;

public class PlatformAddressSparePO {
    private Long id;

    private String coinSeries;

    private String address;

    private String label;

    private Date createTime;

    private Date updateTime;

    private String isUsed;

    public String getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(String isUsed) {
        this.isUsed = isUsed;
    }

    public String getCoinSeries() {
        return coinSeries;
    }

    public void setCoinSeries(String coinSeries) {
        this.coinSeries = coinSeries;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label == null ? null : label.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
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