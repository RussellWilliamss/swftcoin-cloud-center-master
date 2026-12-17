package com.swftcoin.db.dao.scatterOrder;

import java.util.Date;

public class ScatterOrderPO {
    private Long id;

    private String orderId;

    private String depositCoinAmt;

    private String depositCoinCode;

    private String receiveCoinAmt;

    private String receiveCoinCode;

    private String fee;

    private String feeRate;

    private Date createTime;

    private Date updateTime;

    private Date dealFinishTime;

    private String equipmentNo;

    private String sourceType;

    private String userNo;

    private String ip;

    private String port;

    private String remark;

    private String orderState;

    private String batchNo;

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

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt == null ? null : depositCoinAmt.trim();
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode == null ? null : depositCoinCode.trim();
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt == null ? null : receiveCoinAmt.trim();
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode == null ? null : receiveCoinCode.trim();
    }

    public String getFee() {
        return fee;
    }

    public void setFee(String fee) {
        this.fee = fee == null ? null : fee.trim();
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

    public Date getDealFinishTime() {
        return dealFinishTime;
    }

    public void setDealFinishTime(Date dealFinishTime) {
        this.dealFinishTime = dealFinishTime;
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType == null ? null : sourceType.trim();
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port == null ? null : port.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getOrderState() {
        return orderState;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState == null ? null : orderState.trim();
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    @Override
    public String toString() {
        return "ScatterOrderPO{" +
                "id=" + id +
                ", orderId='" + orderId + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", fee='" + fee + '\'' +
                ", feeRate='" + feeRate + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", dealFinishTime=" + dealFinishTime +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", userNo='" + userNo + '\'' +
                ", ip='" + ip + '\'' +
                ", port='" + port + '\'' +
                ", remark='" + remark + '\'' +
                ", orderState='" + orderState + '\'' +
                ", batchNo='" + batchNo + '\'' +
                '}';
    }

    public String getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(String feeRate) {
        this.feeRate = feeRate;
    }
}