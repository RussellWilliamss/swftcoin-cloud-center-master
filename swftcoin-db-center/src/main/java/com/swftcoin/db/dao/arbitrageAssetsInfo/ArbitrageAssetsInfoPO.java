package com.swftcoin.db.dao.arbitrageAssetsInfo;

import java.util.Date;

public class ArbitrageAssetsInfoPO {
    private Long id;

    private String userNo;

    private String coinCode;

    private String tradeCoin;

    private String coinCodeAvail;

    private String tradeCoinAvail;

    private String remark;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getTradeCoin() {
        return tradeCoin;
    }

    public void setTradeCoin(String tradeCoin) {
        this.tradeCoin = tradeCoin == null ? null : tradeCoin.trim();
    }

    public String getCoinCodeAvail() {
        return coinCodeAvail;
    }

    public void setCoinCodeAvail(String coinCodeAvail) {
        this.coinCodeAvail = coinCodeAvail == null ? null : coinCodeAvail.trim();
    }

    public String getTradeCoinAvail() {
        return tradeCoinAvail;
    }

    public void setTradeCoinAvail(String tradeCoinAvail) {
        this.tradeCoinAvail = tradeCoinAvail == null ? null : tradeCoinAvail.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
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