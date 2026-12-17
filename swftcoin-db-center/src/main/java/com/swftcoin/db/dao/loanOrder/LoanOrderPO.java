package com.swftcoin.db.dao.loanOrder;

import java.util.Date;

public class LoanOrderPO {
    private Long id;

    private String userNo;

    private String orderId;

    private String loanType;

    private String loanCoinCode;

    private String loanAmount;

    private String collateralCoinCode;

    private String collateralAmount;

    private String pledgeRate;

    private String period;

    private String dailyInterestRate;

    private String totalInterest;

    private String leftAmount;

    private String repaymentOptions;

    private String dueDate;

    private String overdueFee;

    private String orderStatus;

    private Date createTime;

    private Date updateTime;

    private String contact;

    private String clearWarehouseAmount;

    private String ip;

    private String equipmentNo;

    private String remark;

    private String language;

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

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType == null ? null : loanType.trim();
    }

    public String getLoanCoinCode() {
        return loanCoinCode;
    }

    public void setLoanCoinCode(String loanCoinCode) {
        this.loanCoinCode = loanCoinCode == null ? null : loanCoinCode.trim();
    }

    public String getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(String loanAmount) {
        this.loanAmount = loanAmount == null ? null : loanAmount.trim();
    }

    public String getCollateralCoinCode() {
        return collateralCoinCode;
    }

    public void setCollateralCoinCode(String collateralCoinCode) {
        this.collateralCoinCode = collateralCoinCode == null ? null : collateralCoinCode.trim();
    }

    public String getCollateralAmount() {
        return collateralAmount;
    }

    public void setCollateralAmount(String collateralAmount) {
        this.collateralAmount = collateralAmount == null ? null : collateralAmount.trim();
    }

    public String getPledgeRate() {
        return pledgeRate;
    }

    public void setPledgeRate(String pledgeRate) {
        this.pledgeRate = pledgeRate == null ? null : pledgeRate.trim();
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period == null ? null : period.trim();
    }

    public String getDailyInterestRate() {
        return dailyInterestRate;
    }

    public void setDailyInterestRate(String dailyInterestRate) {
        this.dailyInterestRate = dailyInterestRate == null ? null : dailyInterestRate.trim();
    }

    public String getTotalInterest() {
        return totalInterest;
    }

    public void setTotalInterest(String totalInterest) {
        this.totalInterest = totalInterest == null ? null : totalInterest.trim();
    }

    public String getLeftAmount() {
        return leftAmount;
    }

    public void setLeftAmount(String leftAmount) {
        this.leftAmount = leftAmount == null ? null : leftAmount.trim();
    }

    public String getRepaymentOptions() {
        return repaymentOptions;
    }

    public void setRepaymentOptions(String repaymentOptions) {
        this.repaymentOptions = repaymentOptions == null ? null : repaymentOptions.trim();
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate == null ? null : dueDate.trim();
    }

    public String getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(String overdueFee) {
        this.overdueFee = overdueFee == null ? null : overdueFee.trim();
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus == null ? null : orderStatus.trim();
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

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact == null ? null : contact.trim();
    }

    public String getClearWarehouseAmount() {
        return clearWarehouseAmount;
    }

    public void setClearWarehouseAmount(String clearWarehouseAmount) {
        this.clearWarehouseAmount = clearWarehouseAmount == null ? null : clearWarehouseAmount.trim();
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

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language == null ? null : language.trim();
    }
}