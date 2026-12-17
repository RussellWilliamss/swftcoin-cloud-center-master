package com.swftcoin.db.dao.financeRecord;

import java.util.Date;

public class FinanceRecordPO {
    private Long id;

    private String userNo;

    private String txId;

    private String financeType;

    private String coinCode;

    private String balance;

    private String financeCycle;

    private String leftCycle;

    private String referrer;

    private String lastProfit;

    private String currentTotalProfit;

    private String status;

    private Date createTime;

    private Date updateTime;

    private String ip;

    private String equipmentNo;

    private String remark;

    private String detailStatus;

    private String stakingAddress;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public String getDetailStatus() {
        return detailStatus;
    }

    public void setDetailStatus(String detailStatus) {
        this.detailStatus = detailStatus;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId == null ? null : txId.trim();
    }

    public String getFinanceType() {
        return financeType;
    }

    public void setFinanceType(String financeType) {
        this.financeType = financeType == null ? null : financeType.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance == null ? null : balance.trim();
    }

    public String getFinanceCycle() {
        return financeCycle;
    }

    public void setFinanceCycle(String financeCycle) {
        this.financeCycle = financeCycle == null ? null : financeCycle.trim();
    }

    public String getLeftCycle() {
        return leftCycle;
    }

    public void setLeftCycle(String leftCycle) {
        this.leftCycle = leftCycle == null ? null : leftCycle.trim();
    }

    public String getReferrer() {
        return referrer;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer == null ? null : referrer.trim();
    }

    public String getLastProfit() {
        return lastProfit;
    }

    public void setLastProfit(String lastProfit) {
        this.lastProfit = lastProfit == null ? null : lastProfit.trim();
    }

    public String getCurrentTotalProfit() {
        return currentTotalProfit;
    }

    public void setCurrentTotalProfit(String currentTotalProfit) {
        this.currentTotalProfit = currentTotalProfit == null ? null : currentTotalProfit.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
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

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();

    }

    public String getStakingAddress() {
        return stakingAddress;
    }

    public void setStakingAddress(String stakingAddress) {
        this.stakingAddress = stakingAddress;
    }

    public FinanceRecordPO(String userNo, String txId, String financeType,
                           String coinCode, String balance, String financeCycle, String leftCycle, String referrer,
                           String lastProfit, String currentTotalProfit, String status) {
        this.userNo = userNo;
        this.txId = txId;
        this.financeType = financeType;
        this.coinCode = coinCode;
        this.balance = balance;
        this.financeCycle = financeCycle;
        this.leftCycle = leftCycle;
        this.referrer = referrer;
        this.lastProfit = lastProfit;
        this.currentTotalProfit = currentTotalProfit;
        this.status = status;
    }

    public FinanceRecordPO() {
    }
}