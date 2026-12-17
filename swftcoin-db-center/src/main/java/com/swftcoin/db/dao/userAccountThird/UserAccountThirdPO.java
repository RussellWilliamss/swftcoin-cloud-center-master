package com.swftcoin.db.dao.userAccountThird;

import java.util.Date;

public class UserAccountThirdPO {
    private Long id;

    private String userNo;

    private String equipmentNo;

    private Date registTime;

    private String sourceFlag;

    private String kycState;

    private String failReason;

    private String ip;

    private Date checkSuccessTime;

    private Date checkFailTime;

    private String lastFailReason;

    private Date updateTime;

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

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public Date getRegistTime() {
        return registTime;
    }

    public void setRegistTime(Date registTime) {
        this.registTime = registTime;
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag == null ? null : sourceFlag.trim();
    }

    public String getKycState() {
        return kycState;
    }

    public void setKycState(String kycState) {
        this.kycState = kycState == null ? null : kycState.trim();
    }

    public String getFailReason() {
        return failReason;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason == null ? null : failReason.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public Date getCheckSuccessTime() {
        return checkSuccessTime;
    }

    public void setCheckSuccessTime(Date checkSuccessTime) {
        this.checkSuccessTime = checkSuccessTime;
    }

    public Date getCheckFailTime() {
        return checkFailTime;
    }

    public void setCheckFailTime(Date checkFailTime) {
        this.checkFailTime = checkFailTime;
    }

    public String getLastFailReason() {
        return lastFailReason;
    }

    public void setLastFailReason(String lastFailReason) {
        this.lastFailReason = lastFailReason;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}