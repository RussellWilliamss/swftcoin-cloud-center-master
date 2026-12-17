package com.swftcoin.swap.api.vo.petty;

import java.io.Serializable;

public class PettyCoinOrderVo implements Serializable {
    private String fromCoinCode;
    private String toCoinCode;
    private String fromAmount;
    private String toAmount;
    private String refundCoinAmt;
    private String createTime;
    private String orderId;
    private String status;
    private String chainFee;
    private String bridgeFee;
    private String fromHash;
    private String toHash;
    private String refundHash;
    private String fromAddress;
    private String toAddress;
    private String refundAddress;
    private String depositHashExplore;
    private String receiveHashExplore;
    private String refundHashExplore;

    public String getRefundHashExplore() {
        return refundHashExplore;
    }

    public void setRefundHashExplore(String refundHashExplore) {
        this.refundHashExplore = refundHashExplore;
    }

    public String getFromCoinCode() {
        return fromCoinCode;
    }

    public void setFromCoinCode(String fromCoinCode) {
        this.fromCoinCode = fromCoinCode;
    }

    public String getToCoinCode() {
        return toCoinCode;
    }

    public void setToCoinCode(String toCoinCode) {
        this.toCoinCode = toCoinCode;
    }

    public String getFromAmount() {
        return fromAmount;
    }

    public void setFromAmount(String fromAmount) {
        this.fromAmount = fromAmount;
    }


    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getChainFee() {
        return chainFee;
    }

    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
    }

    public String getBridgeFee() {
        return bridgeFee;
    }

    public void setBridgeFee(String bridgeFee) {
        this.bridgeFee = bridgeFee;
    }


    public String getFromHash() {
        return fromHash;
    }

    public void setFromHash(String fromHash) {
        this.fromHash = fromHash;
    }

    public String getToHash() {
        return toHash;
    }

    public void setToHash(String toHash) {
        this.toHash = toHash;
    }

    public String getRefundHash() {
        return refundHash;
    }

    public void setRefundHash(String refundHash) {
        this.refundHash = refundHash;
    }

    public String getFromAddress() {
        return fromAddress;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

    public String getToAddress() {
        return toAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public String getRefundAddress() {
        return refundAddress;
    }

    public void setRefundAddress(String refundAddress) {
        this.refundAddress = refundAddress;
    }

    public String getDepositHashExplore() {
        return depositHashExplore;
    }

    public void setDepositHashExplore(String depositHashExplore) {
        this.depositHashExplore = depositHashExplore;
    }

    public String getReceiveHashExplore() {
        return receiveHashExplore;
    }

    public void setReceiveHashExplore(String receiveHashExplore) {
        this.receiveHashExplore = receiveHashExplore;
    }

    public String getToAmount() {
        return toAmount;
    }

    public void setToAmount(String toAmount) {
        this.toAmount = toAmount;
    }
}
