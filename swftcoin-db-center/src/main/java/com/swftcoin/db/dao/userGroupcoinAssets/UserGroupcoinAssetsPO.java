package com.swftcoin.db.dao.userGroupcoinAssets;

import java.util.Date;

public class UserGroupcoinAssetsPO {
    private Integer id;

    private String userNo;

    private String coinCode;

    private String balance;

    private String lastProfit;

    private String assetsType;

    private Date createTime;

    private Date updateTime;

    private String remark;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance == null ? null : balance.trim();
    }

    public String getLastProfit() {
        return lastProfit;
    }

    public void setLastProfit(String lastProfit) {
        this.lastProfit = lastProfit == null ? null : lastProfit.trim();
    }

    public String getAssetsType() {
        return assetsType;
    }

    public void setAssetsType(String assetsType) {
        this.assetsType = assetsType == null ? null : assetsType.trim();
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {

        this.remark = remark == null ? null : remark.trim();
    }


    public UserGroupcoinAssetsPO(String userNo, String coinCode, String balance, String assetsType, String lastProfit) {
        this.userNo = userNo;
        this.coinCode = coinCode;
        this.balance = balance;
        this.assetsType = assetsType;
        this.lastProfit = lastProfit;
    }

    public UserGroupcoinAssetsPO() {
    }
}