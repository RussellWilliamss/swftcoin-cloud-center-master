package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;
import java.util.Date;

public class QueryOrderDetailsVOS implements Serializable {
    private String depositCode;
    private String receiveCode;
    private String depositCoinAmt;
    private String receiveCoinAmt;
    private String userAddr;
    private String destinationAddr;
    private String sourceNetwork;
    private String targetNetwork;
    private Date dealFinishTime;
    private String state;
    private String depositTxId;
    private String transactionId;
    private String userAddrExplorer;
    private String destinationAddrExplorer;
    private String depositTxIdExplorer;
    private String transactionIdExplorer;

    public String getDepositCode() {
        return depositCode;
    }

    public void setDepositCode(String depositCode) {
        this.depositCode = depositCode;
    }

    public String getReceiveCode() {
        return receiveCode;
    }

    public void setReceiveCode(String receiveCode) {
        this.receiveCode = receiveCode;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }

    public String getUserAddr() {
        return userAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr;
    }

    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr;
    }

    public Date getDealFinishTime() {
        return dealFinishTime;
    }

    public void setDealFinishTime(Date dealFinishTime) {
        this.dealFinishTime = dealFinishTime;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDepositTxId() {
        return depositTxId;
    }

    public void setDepositTxId(String depositTxId) {
        this.depositTxId = depositTxId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getSourceNetwork() {
        return sourceNetwork;
    }

    public void setSourceNetwork(String sourceNetwork) {
        this.sourceNetwork = sourceNetwork;
    }

    public String getTargetNetwork() {
        return targetNetwork;
    }

    public void setTargetNetwork(String targetNetwork) {
        this.targetNetwork = targetNetwork;
    }

    public String getUserAddrExplorer() {
        return userAddrExplorer;
    }

    public void setUserAddrExplorer(String userAddrExplorer) {
        this.userAddrExplorer = userAddrExplorer;
    }

    public String getDestinationAddrExplorer() {
        return destinationAddrExplorer;
    }

    public void setDestinationAddrExplorer(String destinationAddrExplorer) {
        this.destinationAddrExplorer = destinationAddrExplorer;
    }

    public String getDepositTxIdExplorer() {
        return depositTxIdExplorer;
    }

    public void setDepositTxIdExplorer(String depositTxIdExplorer) {
        this.depositTxIdExplorer = depositTxIdExplorer;
    }

    public String getTransactionIdExplorer() {
        return transactionIdExplorer;
    }

    public void setTransactionIdExplorer(String transactionIdExplorer) {
        this.transactionIdExplorer = transactionIdExplorer;
    }

    @Override
    public String toString() {
        return "QueryOrderDetailsVOS{" +
                "depositCode='" + depositCode + '\'' +
                ", receiveCode='" + receiveCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", sourceNetwork='" + sourceNetwork + '\'' +
                ", targetNetwork='" + targetNetwork + '\'' +
                ", dealFinishTime=" + dealFinishTime +
                ", state='" + state + '\'' +
                ", depositTxId='" + depositTxId + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", userAddrExplorer='" + userAddrExplorer + '\'' +
                ", destinationAddrExplorer='" + destinationAddrExplorer + '\'' +
                ", depositTxIdExplorer='" + depositTxIdExplorer + '\'' +
                ", transactionIdExplorer='" + transactionIdExplorer + '\'' +
                '}';
    }
}
