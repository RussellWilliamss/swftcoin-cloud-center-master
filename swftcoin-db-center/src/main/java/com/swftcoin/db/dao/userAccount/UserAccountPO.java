package com.swftcoin.db.dao.userAccount;

import java.io.Serializable;
import java.util.Date;

public class UserAccountPO implements Serializable {

    private Long id;

    private String userNo;

    private String userPassword;

    private Date registTime;

    private String referrer;

    private String source;

    private String telephone;

    private String email;

    private String securePass;

    private String flag;

    private String sourceFlag;

    private Integer forgetPwdTime;

    private Integer loginFailTime;

    private String isAvail;

    private String authCode;

    private String isAuthAvail;

    private String isFingerAvail;

    private String fingerCode;

    private String inviteFlag;

    private String gaConfig;

    private String ip;

    private String registerFlag;

    private String forbidReason;

    private String kycState;

    private String failReason;

    private String tradePassword;

    private String isPromisor;

    private String isAdmin;

    private String isCancel;

    private String newAuthCode;

    private Date updateGaTime;

    private String lastLoginIp;

    private String lastLoginEquipmentNo;

    private Date lastLoginTime;

    private String lastUpdatePasswordIp;

    private Date LastUpdatePasswordTime;

    public String getLastLoginEquipmentNo() {
        return lastLoginEquipmentNo;
    }

    public void setLastLoginEquipmentNo(String lastLoginEquipmentNo) {
        this.lastLoginEquipmentNo = lastLoginEquipmentNo;
    }

    public String getLastLoginIp() {
        return lastLoginIp;
    }

    public void setLastLoginIp(String lastLoginIp) {
        this.lastLoginIp = lastLoginIp;
    }

    public Date getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public String getLastUpdatePasswordIp() {
        return lastUpdatePasswordIp;
    }

    public void setLastUpdatePasswordIp(String lastUpdatePasswordIp) {
        this.lastUpdatePasswordIp = lastUpdatePasswordIp;
    }

    public Date getLastUpdatePasswordTime() {
        return LastUpdatePasswordTime;
    }

    public void setLastUpdatePasswordTime(Date lastUpdatePasswordTime) {
        LastUpdatePasswordTime = lastUpdatePasswordTime;
    }

    public Date getUpdateGaTime() {
        return updateGaTime;
    }

    public void setUpdateGaTime(Date updateGaTime) {
        this.updateGaTime = updateGaTime;
    }

    public String getNewAuthCode() {
        return newAuthCode;
    }

    public void setNewAuthCode(String newAuthCode) {
        this.newAuthCode = newAuthCode;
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

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword == null ? null : userPassword.trim();
    }

    public Date getRegistTime() {
        return registTime;
    }

    public void setRegistTime(Date registTime) {
        this.registTime = registTime;
    }

    public String getReferrer() {
        return referrer;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer == null ? null : referrer.trim();
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source == null ? null : source.trim();
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone == null ? null : telephone.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public String getSecurePass() {
        return securePass;
    }

    public void setSecurePass(String securePass) {
        this.securePass = securePass == null ? null : securePass.trim();
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag == null ? null : flag.trim();
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag == null ? null : sourceFlag.trim();
    }

    public Integer getForgetPwdTime() {
        return forgetPwdTime;
    }

    public void setForgetPwdTime(Integer forgetPwdTime) {
        this.forgetPwdTime = forgetPwdTime;
    }

    public Integer getLoginFailTime() {
        return loginFailTime;
    }

    public void setLoginFailTime(Integer loginFailTime) {
        this.loginFailTime = loginFailTime;
    }

    public String getIsAvail() {
        return isAvail;
    }

    public void setIsAvail(String isAvail) {
        this.isAvail = isAvail == null ? null : isAvail.trim();
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode == null ? null : authCode.trim();
    }

    public String getIsAuthAvail() {
        return isAuthAvail;
    }

    public void setIsAuthAvail(String isAuthAvail) {
        this.isAuthAvail = isAuthAvail == null ? null : isAuthAvail.trim();
    }

    public String getIsFingerAvail() {
        return isFingerAvail;
    }

    public void setIsFingerAvail(String isFingerAvail) {
        this.isFingerAvail = isFingerAvail == null ? null : isFingerAvail.trim();
    }

    public String getFingerCode() {
        return fingerCode;
    }

    public void setFingerCode(String fingerCode) {
        this.fingerCode = fingerCode == null ? null : fingerCode.trim();
    }

    public String getInviteFlag() {
        return inviteFlag;
    }

    public void setInviteFlag(String inviteFlag) {
        this.inviteFlag = inviteFlag == null ? null : inviteFlag.trim();
    }

    public String getGaConfig() {
        return gaConfig;
    }

    public void setGaConfig(String gaConfig) {
        this.gaConfig = gaConfig == null ? null : gaConfig.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getRegisterFlag() {
        return registerFlag;
    }

    public void setRegisterFlag(String registerFlag) {
        this.registerFlag = registerFlag == null ? null : registerFlag.trim();
    }

    public String getForbidReason() {
        return forbidReason;
    }

    public void setForbidReason(String forbidReason) {
        this.forbidReason = forbidReason == null ? null : forbidReason.trim();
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

    public String getTradePassword() {
        return tradePassword;
    }

    public void setTradePassword(String tradePassword) {
        this.tradePassword = tradePassword == null ? null : tradePassword.trim();
    }

    public String getIsPromisor() {
        return isPromisor;
    }

    public void setIsPromisor(String isPromisor) {
        this.isPromisor = isPromisor == null ? null : isPromisor.trim();
    }

    public String getIsAdmin() {
        return isAdmin;
    }

    public void setIsAdmin(String isAdmin) {
        this.isAdmin = isAdmin == null ? null : isAdmin.trim();
    }

    public String getIsCancel() {
        return isCancel;
    }

    public void setIsCancel(String isCancel) {
        this.isCancel = isCancel;
    }

    @Override
    public String toString() {
        return "UserAccountPO{" +
                "id=" + id +
                ", userNo='" + userNo + '\'' +
                ", userPassword='" + userPassword + '\'' +
                ", registTime=" + registTime +
                ", referrer='" + referrer + '\'' +
                ", source='" + source + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", securePass='" + securePass + '\'' +
                ", flag='" + flag + '\'' +
                ", sourceFlag='" + sourceFlag + '\'' +
                ", forgetPwdTime=" + forgetPwdTime +
                ", loginFailTime=" + loginFailTime +
                ", isAvail='" + isAvail + '\'' +
                ", authCode='" + authCode + '\'' +
                ", isAuthAvail='" + isAuthAvail + '\'' +
                ", isFingerAvail='" + isFingerAvail + '\'' +
                ", fingerCode='" + fingerCode + '\'' +
                ", inviteFlag='" + inviteFlag + '\'' +
                ", gaConfig='" + gaConfig + '\'' +
                ", ip='" + ip + '\'' +
                ", registerFlag='" + registerFlag + '\'' +
                ", forbidReason='" + forbidReason + '\'' +
                ", kycState='" + kycState + '\'' +
                ", failReason='" + failReason + '\'' +
                ", tradePassword='" + tradePassword + '\'' +
                ", isPromisor='" + isPromisor + '\'' +
                ", isAdmin='" + isAdmin + '\'' +
                ", isCancel='" + isCancel + '\'' +
                ", newAuthCode='" + newAuthCode + '\'' +
                ", updateGaTime=" + updateGaTime +
                ", lastLoginIp='" + lastLoginIp + '\'' +
                ", lastLoginTime=" + lastLoginTime +
                ", lastUpdatePasswordIp='" + lastUpdatePasswordIp + '\'' +
                ", LastUpdatePasswordTime=" + LastUpdatePasswordTime +
                '}';
    }
}