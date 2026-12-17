package com.swftcoin.db.dao.coldWalletBalance;

import java.util.Date;

public class ColdWalletBalancePO {
    private Integer id;

    private String coinCode;

    private String coldWalletType;

    private String coldAddress;

    private String coldAmt;

    private String mome;

    private Date createTime;

    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getColdWalletType() {
        return coldWalletType;
    }

    public void setColdWalletType(String coldWalletType) {
        this.coldWalletType = coldWalletType == null ? null : coldWalletType.trim();
    }

    public String getColdAddress() {
        return coldAddress;
    }

    public void setColdAddress(String coldAddress) {
        this.coldAddress = coldAddress == null ? null : coldAddress.trim();
    }

    public String getColdAmt() {
        return coldAmt;
    }

    public void setColdAmt(String coldAmt) {
        this.coldAmt = coldAmt == null ? null : coldAmt.trim();
    }

    public String getMome() {
        return mome;
    }

    public void setMome(String mome) {
        this.mome = mome == null ? null : mome.trim();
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