package com.swftcoin.db.dao.exSubDepositRecord;

import java.util.Date;

public class ExSubDepositRecordPO {
    private Long id;

    private String exName;

    private String subAcctName;

    private String subAcctId;

    private String coinCode;

    private String subAcctAddr;

    private String depositAmt;

    private String exStatus;

    private String depositTxid;

    private String depositSourceAddr;

    private String recordStatus;

    private String relateOrderId;

    private Date exInsertTime;

    private Date createTime;

    private Date updateTime;
    private Date depositTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExName() {
        return exName;
    }

    public void setExName(String exName) {
        this.exName = exName;
    }

    public String getSubAcctName() {
        return subAcctName;
    }

    public void setSubAcctName(String subAcctName) {
        this.subAcctName = subAcctName;
    }

    public String getSubAcctId() {
        return subAcctId;
    }

    public void setSubAcctId(String subAcctId) {
        this.subAcctId = subAcctId;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getSubAcctAddr() {
        return subAcctAddr;
    }

    public void setSubAcctAddr(String subAcctAddr) {
        this.subAcctAddr = subAcctAddr;
    }

    public String getDepositAmt() {
        return depositAmt;
    }

    public void setDepositAmt(String depositAmt) {
        this.depositAmt = depositAmt;
    }

    public String getExStatus() {
        return exStatus;
    }

    public void setExStatus(String exStatus) {
        this.exStatus = exStatus;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }

    public String getDepositSourceAddr() {
        return depositSourceAddr;
    }

    public void setDepositSourceAddr(String depositSourceAddr) {
        this.depositSourceAddr = depositSourceAddr;
    }

    public String getRecordStatus() {
        return recordStatus;
    }

    public void setRecordStatus(String recordStatus) {
        this.recordStatus = recordStatus;
    }

    public String getRelateOrderId() {
        return relateOrderId;
    }

    public void setRelateOrderId(String relateOrderId) {
        this.relateOrderId = relateOrderId;
    }

    public Date getExInsertTime() {
        return exInsertTime;
    }

    public void setExInsertTime(Date exInsertTime) {
        this.exInsertTime = exInsertTime;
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

    public Date getDepositTime() {
        return depositTime;
    }

    public void setDepositTime(Date depositTime) {
        this.depositTime = depositTime;
    }
}