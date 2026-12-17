package com.swftcoin.db.dao.purchaseOrder;

import java.util.Date;

public class PurchaseOrderPO {
    private Integer id;

    private String orderId;

    private String userNo;

    private String fromCode;

    private String fromAmt;

    private String instantRate;

    private String toCode;

    private String toAmt;

    private String actualToAmt;

    private String actualInstantRate;

    private String payProjectAmt;

    private String purchaseCode;

    private String purchaseAmt;

    private String status;

    private String ruleId;

    private String ip;

    private Date createTime;

    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate == null ? null : instantRate.trim();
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

    public String getActualToAmt() {
        return actualToAmt;
    }

    public void setActualToAmt(String actualToAmt) {
        this.actualToAmt = actualToAmt == null ? null : actualToAmt.trim();
    }

    public String getActualInstantRate() {
        return actualInstantRate;
    }

    public void setActualInstantRate(String actualInstantRate) {
        this.actualInstantRate = actualInstantRate == null ? null : actualInstantRate.trim();
    }

    public String getPayProjectAmt() {
        return payProjectAmt;
    }

    public void setPayProjectAmt(String payProjectAmt) {
        this.payProjectAmt = payProjectAmt == null ? null : payProjectAmt.trim();
    }

    public String getPurchaseCode() {
        return purchaseCode;
    }

    public void setPurchaseCode(String purchaseCode) {
        this.purchaseCode = purchaseCode == null ? null : purchaseCode.trim();
    }

    public String getPurchaseAmt() {
        return purchaseAmt;
    }

    public void setPurchaseAmt(String purchaseAmt) {
        this.purchaseAmt = purchaseAmt == null ? null : purchaseAmt.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId == null ? null : ruleId.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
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


    public PurchaseOrderPO(String orderId, String userNo, String fromCode, String fromAmt, String instantRate, String toCode,
                               String toAmt, String actualToAmt, String actualInstantRate, String payProjectAmt, String purchaseCode,
                               String purchaseAmt, String status, String ruleId, String ip) {
        this.orderId = orderId;
        this.userNo = userNo;
        this.fromCode = fromCode;
        this.fromAmt = fromAmt;
        this.instantRate = instantRate;
        this.toCode = toCode;
        this.toAmt = toAmt;
        this.actualToAmt = actualToAmt;
        this.actualInstantRate = actualInstantRate;
        this.payProjectAmt = payProjectAmt;
        this.purchaseCode = purchaseCode;
        this.purchaseAmt = purchaseAmt;
        this.status = status;
        this.ruleId = ruleId;
        this.ip = ip;
    }

    public PurchaseOrderPO() {
    }
}