package com.swftcoin.db.dao.arbitrageLiquid;

import java.util.Date;

public class ArbitrageLiquidPO {
    private Long id;

    private String userNo;

    private String coinCode;

    private String coinCodeNum;

    private String tradeCoin;

    private String tradeCoinNum;

    private String liquidType;

    private String liquidStatus;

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

    public String getCoinCodeNum() {
        return coinCodeNum;
    }

    public void setCoinCodeNum(String coinCodeNum) {
        this.coinCodeNum = coinCodeNum == null ? null : coinCodeNum.trim();
    }

    public String getTradeCoin() {
        return tradeCoin;
    }

    public void setTradeCoin(String tradeCoin) {
        this.tradeCoin = tradeCoin == null ? null : tradeCoin.trim();
    }

    public String getTradeCoinNum() {
        return tradeCoinNum;
    }

    public void setTradeCoinNum(String tradeCoinNum) {
        this.tradeCoinNum = tradeCoinNum == null ? null : tradeCoinNum.trim();
    }

    public String getLiquidType() {
        return liquidType;
    }

    public void setLiquidType(String liquidType) {
        this.liquidType = liquidType == null ? null : liquidType.trim();
    }

    public String getLiquidStatus() {
        return liquidStatus;
    }

    public void setLiquidStatus(String liquidStatus) {
        this.liquidStatus = liquidStatus == null ? null : liquidStatus.trim();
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