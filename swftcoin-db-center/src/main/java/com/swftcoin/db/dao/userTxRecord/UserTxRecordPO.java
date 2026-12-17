package com.swftcoin.db.dao.userTxRecord;

import lombok.Data;

import java.util.Date;

@Data
public class UserTxRecordPO {
    private Long id;

    private String userNo;

    private String txId;

    private String changeFlag;

    private String changeBalance;

    private String changeBefore;

    private String changeAfter;

    private String tradeType;

    private String coinCode;

    private String txStatus;

    private Date createTime;

    private String serialNo;

    private String sourceAddress;

    private String targetAddress;

    private String targetUserNo;

    private String ip;

    private String equipmentNo;

    private String remark;

    private Date updateTime;

    private String userLanguage;

    private String eqUsdAmt;

    public UserTxRecordPO(String userNo, String txId, String coinCode, String changeFlag, String changeBalance, String changeBefore,
            String changeAfter, String tradeType, String txStatus, String sourceAddress, String targetAddress, String ip) {
        super();
        this.userNo = userNo;
        this.txId = txId;
        this.coinCode = coinCode;
        this.changeFlag = changeFlag;
        this.changeBalance = changeBalance;
        this.changeBefore = changeBefore;
        this.changeAfter = changeAfter;
        this.tradeType = tradeType;
        this.txStatus = txStatus;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.ip = ip;
    }

    public UserTxRecordPO(String userNo, String txId, String coinCode, String changeFlag, String changeBalance, String changeBefore,
                              String changeAfter, String tradeType, String txStatus, String sourceAddress, String targetAddress, String ip,String equipmentNo) {
        super();
        this.userNo = userNo;
        this.txId = txId;
        this.coinCode = coinCode;
        this.changeFlag = changeFlag;
        this.changeBalance = changeBalance;
        this.changeBefore = changeBefore;
        this.changeAfter = changeAfter;
        this.tradeType = tradeType;
        this.txStatus = txStatus;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.ip = ip;
        this.equipmentNo = equipmentNo;

    }

    public UserTxRecordPO(String userNo, String txId, String coinCode, String changeFlag, String changeBalance, String changeBefore,
                              String changeAfter, String tradeType, String txStatus, String serialNo, String sourceAddress, String targetAddress,
                              Date blockTime, String ip) {
        super();
        this.userNo = userNo;
        this.txId = txId;
        this.coinCode = coinCode;
        this.changeFlag = changeFlag;
        this.changeBalance = changeBalance;
        this.changeBefore = changeBefore;
        this.changeAfter = changeAfter;
        this.tradeType = tradeType;
        this.txStatus = txStatus;
        this.serialNo = serialNo;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.createTime = blockTime;
        this.ip = ip;
    }


    public UserTxRecordPO (String userNo, String txId, String coinCode,
                                         String changeFlag, String changeBalance, String changeBefore,
                                         String changeAfter, String tradeType, String txStatus, String serialNo,
                                       String sourceAddress, String targetAddress, Date blockTime, String ip,String userLanguage, String eqUsdAmt)  {
        this.userNo = userNo;
        this.txId = txId;
        this.coinCode = coinCode;
        this.changeFlag = changeFlag;
        this.changeBalance = changeBalance;
        this.changeBefore = changeBefore;
        this.changeAfter = changeAfter;
        this.tradeType = tradeType;
        this.txStatus = txStatus;
        this.serialNo = serialNo;
        this.sourceAddress = sourceAddress;
        this.targetAddress = targetAddress;
        this.createTime = blockTime;
        this.ip = ip;
        this.userLanguage = userLanguage;
        this.eqUsdAmt = eqUsdAmt;
    }


    public UserTxRecordPO() {
    }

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

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId == null ? null : txId.trim();
    }

    public String getChangeFlag() {
        return changeFlag;
    }

    public void setChangeFlag(String changeFlag) {
        this.changeFlag = changeFlag == null ? null : changeFlag.trim();
    }

    public String getChangeBalance() {
        return changeBalance;
    }

    public void setChangeBalance(String changeBalance) {
        this.changeBalance = changeBalance == null ? null : changeBalance.trim();
    }

    public String getChangeBefore() {
        return changeBefore;
    }

    public void setChangeBefore(String changeBefore) {
        this.changeBefore = changeBefore == null ? null : changeBefore.trim();
    }

    public String getChangeAfter() {
        return changeAfter;
    }

    public void setChangeAfter(String changeAfter) {
        this.changeAfter = changeAfter == null ? null : changeAfter.trim();
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType == null ? null : tradeType.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getTxStatus() {
        return txStatus;
    }

    public void setTxStatus(String txStatus) {
        this.txStatus = txStatus == null ? null : txStatus.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo == null ? null : serialNo.trim();
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress == null ? null : sourceAddress.trim();
    }

    public String getTargetAddress() {
        return targetAddress;
    }

    public void setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress == null ? null : targetAddress.trim();
    }

    public String getTargetUserNo() {
        return targetUserNo;
    }

    public void setTargetUserNo(String targetUserNo) {
        this.targetUserNo = targetUserNo == null ? null : targetUserNo.trim();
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

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getUserLanguage() {
        return userLanguage;
    }

    public void setUserLanguage(String userLanguage) {
        this.userLanguage = userLanguage == null ? null : userLanguage.trim();
    }

    public String getEqUsdAmt() {
        return eqUsdAmt;
    }

    public void setEqUsdAmt(String eqUsdAmt) {
        this.eqUsdAmt = eqUsdAmt;
    }
}