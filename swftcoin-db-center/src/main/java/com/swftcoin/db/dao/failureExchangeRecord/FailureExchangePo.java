package com.swftcoin.db.dao.failureExchangeRecord;

import java.time.LocalDateTime;


public class FailureExchangePo {
    private String orderId;

    private String fromAmount;

    private String fromCoinCode;

    private String toAmount;

    private String toCoinCode;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private String ip;

    private String fromAddress;

    private String fromTokenAddress;

    private String toTokenAddress;

    private String fromChain;

    private String toChain;

    private String equipmentNo;

    private String failedReason;

    private String platform;

    private String currentNode;


    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setFromAmount(String fromAmount) {
        this.fromAmount = fromAmount;
    }

    public void setFromCoinCode(String fromCoinCode) {
        this.fromCoinCode = fromCoinCode;
    }

    public void setToAmount(String toAmount) {
        this.toAmount = toAmount;
    }

    public void setToCoinCode(String toCoinCode) {
        this.toCoinCode = toCoinCode;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

    public void setFromTokenAddress(String fromTokenAddress) {
        this.fromTokenAddress = fromTokenAddress;
    }

    public void setToTokenAddress(String toTokenAddress) {
        this.toTokenAddress = toTokenAddress;
    }

    public void setFromChain(String fromChain) {
        this.fromChain = fromChain;
    }

    public void setToChain(String toChain) {
        this.toChain = toChain;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public void setFailedReason(String failedReason) {
        this.failedReason = failedReason;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setCurrentNode(String currentNode) {
        this.currentNode = currentNode;
    }
}
