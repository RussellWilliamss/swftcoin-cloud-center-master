package com.swftcoin.db.dao.otcOrder;

import java.util.Date;

public class OtcOrderPO {
    private Long id;

    private String orderId;

    private String userNo;

    private String coinCode;

    private String type;

    private String baseOn;

    private String coinNum;

    private String payMoney;

    private String instant;

    private String payMethod;

    private String status;

    private Long payMethodId;

    private String promiseUserNo;

    private String ip;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private String isExchange;

    private String theoryRmbInstant;

    private String promiseRmbInstant;

    private Integer promiseCoinPrecision;

    private String fromCode;

    private String fromAmt;

    private String coinInstant;

    private String toCode;

    private String toAmt;

    private String actualAmt;

    private String actualCoinInstant;

    private String exchangeStatus;

    private String failedReason;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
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

    public String getBaseOn() {
        return baseOn;
    }

    public void setBaseOn(String baseOn) {
        this.baseOn = baseOn == null ? null : baseOn.trim();
    }

    public String getCoinNum() {
        return coinNum;
    }

    public void setCoinNum(String coinNum) {
        this.coinNum = coinNum == null ? null : coinNum.trim();
    }

    public String getPayMoney() {
        return payMoney;
    }

    public void setPayMoney(String payMoney) {
        this.payMoney = payMoney == null ? null : payMoney.trim();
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public Long getPayMethodId() {
        return payMethodId;
    }

    public void setPayMethodId(Long payMethodId) {
        this.payMethodId = payMethodId;
    }

    public String getPromiseUserNo() {
        return promiseUserNo;
    }

    public void setPromiseUserNo(String promiseUserNo) {
        this.promiseUserNo = promiseUserNo == null ? null : promiseUserNo.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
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

    public String getIsExchange() {
        return isExchange;
    }

    public void setIsExchange(String isExchange) {
        this.isExchange = isExchange == null ? null : isExchange.trim();
    }

    public String getTheoryRmbInstant() {
        return theoryRmbInstant;
    }

    public void setTheoryRmbInstant(String theoryRmbInstant) {
        this.theoryRmbInstant = theoryRmbInstant == null ? null : theoryRmbInstant.trim();
    }

    public String getPromiseRmbInstant() {
        return promiseRmbInstant;
    }

    public void setPromiseRmbInstant(String promiseRmbInstant) {
        this.promiseRmbInstant = promiseRmbInstant == null ? null : promiseRmbInstant.trim();
    }

    public Integer getPromiseCoinPrecision() {
        return promiseCoinPrecision;
    }

    public void setPromiseCoinPrecision(Integer promiseCoinPrecision) {
        this.promiseCoinPrecision = promiseCoinPrecision;
    }

    public String getFromCode() {
        return fromCode;
    }

    public void setFromCode(String fromCode) {
        this.fromCode = fromCode == null ? null : fromCode.trim();
    }

    public String getFromAmt() {
        return fromAmt;
    }

    public void setFromAmt(String fromAmt) {
        this.fromAmt = fromAmt == null ? null : fromAmt.trim();
    }

    public String getCoinInstant() {
        return coinInstant;
    }

    public void setCoinInstant(String coinInstant) {
        this.coinInstant = coinInstant == null ? null : coinInstant.trim();
    }

    public String getToCode() {
        return toCode;
    }

    public void setToCode(String toCode) {
        this.toCode = toCode == null ? null : toCode.trim();
    }

    public String getToAmt() {
        return toAmt;
    }

    public void setToAmt(String toAmt) {
        this.toAmt = toAmt == null ? null : toAmt.trim();
    }

    public String getActualAmt() {
        return actualAmt;
    }

    public void setActualAmt(String actualAmt) {
        this.actualAmt = actualAmt == null ? null : actualAmt.trim();
    }

    public String getActualCoinInstant() {
        return actualCoinInstant;
    }

    public void setActualCoinInstant(String actualCoinInstant) {
        this.actualCoinInstant = actualCoinInstant == null ? null : actualCoinInstant.trim();
    }

    public String getExchangeStatus() {
        return exchangeStatus;
    }

    public void setExchangeStatus(String exchangeStatus) {
        this.exchangeStatus = exchangeStatus == null ? null : exchangeStatus.trim();
    }

    public String getFailedReason() {
        return failedReason;
    }

    public void setFailedReason(String failedReason) {
        this.failedReason = failedReason == null ? null : failedReason.trim();
    }
}