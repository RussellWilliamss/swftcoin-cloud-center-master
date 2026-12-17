package com.swftcoin.db.dao.otcPromiseConfig;

import java.util.Date;

public class OtcPromiseConfigPO {
    private Long id;

    private String userNo;

    private String coinCode;

    private String type;

    private String limitMinMoney;

    private String limitMaxMoney;

    private String leftCoinNum;

    private String instant;

    private String payMethod;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public String getLimitMinMoney() {
        return limitMinMoney;
    }

    public void setLimitMinMoney(String limitMinMoney) {
        this.limitMinMoney = limitMinMoney == null ? null : limitMinMoney.trim();
    }

    public String getLimitMaxMoney() {
        return limitMaxMoney;
    }

    public void setLimitMaxMoney(String limitMaxMoney) {
        this.limitMaxMoney = limitMaxMoney == null ? null : limitMaxMoney.trim();
    }

    public String getLeftCoinNum() {
        return leftCoinNum;
    }

    public void setLeftCoinNum(String leftCoinNum) {
        this.leftCoinNum = leftCoinNum == null ? null : leftCoinNum.trim();
    }

    public String getInstant() {
        return instant;
    }

    public void setInstant(String instant) {
        this.instant = instant == null ? null : instant.trim();
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod == null ? null : payMethod.trim();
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