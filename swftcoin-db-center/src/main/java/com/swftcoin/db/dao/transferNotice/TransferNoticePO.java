package com.swftcoin.db.dao.transferNotice;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TransferNoticePO implements Serializable {
    private Long id;

    private Long noticeId;

    private String userNo;

    private String flag;

    private String type;

    private String amount;

    private String coinCode;

    private String gas;

    private String gasLimit;

    private BigDecimal gasPrice;

    private String receiveAddress;

    private String sendAddress;

    private String receiveUserNo;

    private String txId;

    private Long blockNumber;

    private String memo;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private String isRead;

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

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag == null ? null : flag.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount == null ? null : amount.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getGas() {
        return gas;
    }

    public void setGas(String gas) {
        this.gas = gas == null ? null : gas.trim();
    }

    public String getGasLimit() {
        return gasLimit;
    }

    public void setGasLimit(String gasLimit) {
        this.gasLimit = gasLimit == null ? null : gasLimit.trim();
    }

    public BigDecimal getGasPrice() {
        return gasPrice;
    }

    public void setGasPrice(BigDecimal gasPrice) {
        this.gasPrice = gasPrice;
    }

    public String getReceiveAddress() {
        return receiveAddress;
    }

    public void setReceiveAddress(String receiveAddress) {
        this.receiveAddress = receiveAddress == null ? null : receiveAddress.trim();
    }

    public String getSendAddress() {
        return sendAddress;
    }

    public void setSendAddress(String sendAddress) {
        this.sendAddress = sendAddress == null ? null : sendAddress.trim();
    }

    public String getReceiveUserNo() {
        return receiveUserNo;
    }

    public void setReceiveUserNo(String receiveUserNo) {
        this.receiveUserNo = receiveUserNo == null ? null : receiveUserNo.trim();
    }

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId == null ? null : txId.trim();
    }

    public Long getBlockNumber() {
        return blockNumber;
    }

    public void setBlockNumber(Long blockNumber) {
        this.blockNumber = blockNumber;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo == null ? null : memo.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getIsRead() {
        return isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead == null ? null : isRead.trim();
    }

    @Override
    public String toString() {
        return "TransferNoticePO{" +
                "id=" + id +
                ", noticeId=" + noticeId +
                ", userNo='" + userNo + '\'' +
                ", flag='" + flag + '\'' +
                ", type='" + type + '\'' +
                ", amount='" + amount + '\'' +
                ", coinCode='" + coinCode + '\'' +
                ", gas='" + gas + '\'' +
                ", gasLimit='" + gasLimit + '\'' +
                ", gasPrice=" + gasPrice +
                ", receiveAddress='" + receiveAddress + '\'' +
                ", sendAddress='" + sendAddress + '\'' +
                ", receiveUserNo='" + receiveUserNo + '\'' +
                ", txId='" + txId + '\'' +
                ", blockNumber=" + blockNumber +
                ", memo='" + memo + '\'' +
                ", createTime=" + createTime +
                ", isRead='" + isRead + '\'' +
                '}';
    }

    public Long getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(Long noticeId) {
        this.noticeId = noticeId;
    }
}