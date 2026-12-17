package com.swftcoin.db.dao.orderFeeInfo;

import java.util.Date;

public class OrderFeeInfoPO {
    private Long id;

    private String system;

    private String feeType;

    private String orderId;

    private String status;

    private String fromCoinCode;

    private String fromFeeAmt;

    private String toCoinCode;

    private String toFeeAmt;

    private Date createTime;

    private Date updateTime;

    private String detail;

    private String remark;

    private String feeRate;

    private String serialId;

    private String mqParams;

    private String mqResult;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system == null ? null : system.trim();
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType == null ? null : feeType.trim();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getFromCoinCode() {
        return fromCoinCode;
    }

    public void setFromCoinCode(String fromCoinCode) {
        this.fromCoinCode = fromCoinCode == null ? null : fromCoinCode.trim();
    }

    public String getFromFeeAmt() {
        return fromFeeAmt;
    }

    public void setFromFeeAmt(String fromFeeAmt) {
        this.fromFeeAmt = fromFeeAmt == null ? null : fromFeeAmt.trim();
    }

    public String getToCoinCode() {
        return toCoinCode;
    }

    public void setToCoinCode(String toCoinCode) {
        this.toCoinCode = toCoinCode == null ? null : toCoinCode.trim();
    }

    public String getToFeeAmt() {
        return toFeeAmt;
    }

    public void setToFeeAmt(String toFeeAmt) {
        this.toFeeAmt = toFeeAmt == null ? null : toFeeAmt.trim();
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

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail == null ? null : detail.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(String feeRate) {
        this.feeRate = feeRate == null ? null : feeRate.trim();
    }

    public String getSerialId() {
        return serialId;
    }

    public void setSerialId(String serialId) {
        this.serialId = serialId == null ? null : serialId.trim();
    }

    public String getMqParams() {
        return mqParams;
    }

    public void setMqParams(String mqParams) {
        this.mqParams = mqParams == null ? null : mqParams.trim();
    }

    public String getMqResult() {
        return mqResult;
    }

    public void setMqResult(String mqResult) {
        this.mqResult = mqResult == null ? null : mqResult.trim();
    }
}