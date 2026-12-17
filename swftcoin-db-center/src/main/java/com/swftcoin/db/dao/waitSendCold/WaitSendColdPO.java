package com.swftcoin.db.dao.waitSendCold;

import java.util.Date;

public class WaitSendColdPO {
    private Long id;

    private String userNo;

    private String currencyType;

    private String walletAccount;

    private String currencyAddress;

    private String totalAmount;

    private String availableAmount;

    private String freezeAmount;

    private String label;

    private Date createTime;

    private Date updateTime;

    private Integer flag;

    private String status;

    private String txId;

    private String remark;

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

    public String getCurrencyType() {
        return currencyType;
    }

    public void setCurrencyType(String currencyType) {
        this.currencyType = currencyType == null ? null : currencyType.trim();
    }

    public String getWalletAccount() {
        return walletAccount;
    }

    public void setWalletAccount(String walletAccount) {
        this.walletAccount = walletAccount == null ? null : walletAccount.trim();
    }

    public String getCurrencyAddress() {
        return currencyAddress;
    }

    public void setCurrencyAddress(String currencyAddress) {
        this.currencyAddress = currencyAddress == null ? null : currencyAddress.trim();
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount == null ? null : totalAmount.trim();
    }

    public String getAvailableAmount() {
        return availableAmount;
    }

    public void setAvailableAmount(String availableAmount) {
        this.availableAmount = availableAmount == null ? null : availableAmount.trim();
    }

    public String getFreezeAmount() {
        return freezeAmount;
    }

    public void setFreezeAmount(String freezeAmount) {
        this.freezeAmount = freezeAmount == null ? null : freezeAmount.trim();
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label == null ? null : label.trim();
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

    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId == null ? null : txId.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public WaitSendColdPO() {
    }

    public WaitSendColdPO(String userNo, String currencyType, String walletAccount, String currencyAddress,
            String totalAmount, String availableAmount, String freezeAmount, Date createTime, String label,
            Integer flag, String status, String txId) {
        super();
        this.userNo = userNo;
        this.currencyType = currencyType;
        this.walletAccount = walletAccount;
        this.currencyAddress = currencyAddress;
        this.totalAmount = totalAmount;
        this.availableAmount = availableAmount;
        this.freezeAmount = freezeAmount;
        this.createTime = createTime;
        this.label = label;
        this.flag = flag;
        this.status = status;
        this.txId = txId;
    }

}