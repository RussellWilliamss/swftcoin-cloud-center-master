package com.swftcoin.db.dao.callDataInfo;

import java.util.Date;

public class CallDataInfoPO {
    private Long id;

    private Date createTime;

    private Date updateTime;

    private String r;

    private String s;

    private String v;

    private String relationOrderId;

    private String callData;

    private String gasCode;

    private String mainnet;

    private String gasFee;

    private String gasHash;

    private String callDataHash;

    private String status;

    private String depositCoinCode;

    private String userAddress;

    private String isDelete;

    private String messageHash;

    private String rawTransaction;

    private String transactionHash;

    private String depositGasFeeAmt;

    private String gasLimit;
    private String gasPrice;
    private String txInfo;

    @Override
    public String toString() {
        return "CallDataInfoPO{" +
                "id=" + id +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", r='" + r + '\'' +
                ", s='" + s + '\'' +
                ", v='" + v + '\'' +
                ", relationOrderId='" + relationOrderId + '\'' +
                ", callData='" + callData + '\'' +
                ", gasCode='" + gasCode + '\'' +
                ", mainnet='" + mainnet + '\'' +
                ", gasFee='" + gasFee + '\'' +
                ", gasHash='" + gasHash + '\'' +
                ", callDataHash='" + callDataHash + '\'' +
                ", status='" + status + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", userAddress='" + userAddress + '\'' +
                ", isDelete='" + isDelete + '\'' +
                ", messageHash='" + messageHash + '\'' +
                ", rawTransaction='" + rawTransaction + '\'' +
                ", transactionHash='" + transactionHash + '\'' +
                ", depositGasFeeAmt='" + depositGasFeeAmt + '\'' +
                ", gasLimit='" + gasLimit + '\'' +
                ", gasPrice='" + gasPrice + '\'' +
                ", txInfo='" + txInfo + '\'' +
                '}';
    }

    public String getGasLimit() {
        return gasLimit;
    }

    public void setGasLimit(String gasLimit) {
        this.gasLimit = gasLimit;
    }

    public String getGasPrice() {
        return gasPrice;
    }

    public void setGasPrice(String gasPrice) {
        this.gasPrice = gasPrice;
    }

    public String getTxInfo() {
        return txInfo;
    }

    public void setTxInfo(String txInfo) {
        this.txInfo = txInfo;
    }

    public String getDepositGasFeeAmt() {
        return depositGasFeeAmt;
    }

    public void setDepositGasFeeAmt(String depositGasFeeAmt) {
        this.depositGasFeeAmt = depositGasFeeAmt;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public Long getId() {
        return id;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public void setMessageHash(String messageHash) {
        this.messageHash = messageHash;
    }

    public String getRawTransaction() {
        return rawTransaction;
    }

    public void setRawTransaction(String rawTransaction) {
        this.rawTransaction = rawTransaction;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r == null ? null : r.trim();
    }

    public String getS() {
        return s;
    }

    public void setS(String s) {
        this.s = s == null ? null : s.trim();
    }

    public String getV() {
        return v;
    }

    public void setV(String v) {
        this.v = v == null ? null : v.trim();
    }

    public String getRelationOrderId() {
        return relationOrderId;
    }

    public void setRelationOrderId(String relationOrderId) {
        this.relationOrderId = relationOrderId == null ? null : relationOrderId.trim();
    }

    public String getCallData() {
        return callData;
    }

    public void setCallData(String callData) {
        this.callData = callData == null ? null : callData.trim();
    }

    public String getGasCode() {
        return gasCode;
    }

    public void setGasCode(String gasCode) {
        this.gasCode = gasCode == null ? null : gasCode.trim();
    }

    public String getMainnet() {
        return mainnet;
    }

    public void setMainnet(String mainnet) {
        this.mainnet = mainnet == null ? null : mainnet.trim();
    }

    public String getGasFee() {
        return gasFee;
    }

    public void setGasFee(String gasFee) {
        this.gasFee = gasFee == null ? null : gasFee.trim();
    }

    public String getGasHash() {
        return gasHash;
    }

    public void setGasHash(String gasHash) {
        this.gasHash = gasHash == null ? null : gasHash.trim();
    }

    public String getCallDataHash() {
        return callDataHash;
    }

    public void setCallDataHash(String callDataHash) {
        this.callDataHash = callDataHash == null ? null : callDataHash.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode == null ? null : depositCoinCode.trim();
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress == null ? null : userAddress.trim();
    }

    public String getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(String isDelete) {
        this.isDelete = isDelete == null ? null : isDelete.trim();
    }
}