package com.swftcoin.db.dao.limitCoinOrder;

import java.util.Date;

public class LimitCoinOrderPO {
    private Long id;

    private String orderId;

    private String depositCoinCode;

    private String receiveCoinCode;

    private String changeType;

    private String depositCoinAmt;

    private String receiveCoinAmt;

    private String originalReceiveCoinAmt;

    private String receiveSwftAmt;

    private String instantRate;

    private String hasRoundTrip;

    private String associatedId;

    private String limitReceiveCoinAmt;

    private String limitInstantRate;

    private String depositMin;

    private String depositMax;

    private String minerFee;

    private String orderState;

    private String transactionId;

    private String refundDepositTxid;

    private String refundFeeTxid;

    private Date beginDepositsTime;

    private Date beginExchangeTime;

    private String dealReceiveCoinAmt;

    private String dealInstantRate;

    private String dealResult;

    private String backDepositCoinAmt;

    private Date createTime;

    private Date updateTime;

    private String choiseFeeType;

    private String depositCoinState;

    private String depositCoinFeeRate;

    private String depositCoinFeeAmt;

    private String swftCoinFeeRate;

    private String swftCoinState;

    private String dealDepositCoinAmt;

    private String refundCoinAmt;

    private String refundSwftAmt;

    private String equipmentNo;

    private String sourceType;

    private String userNo;

    private String detailState;

    private String failTimes;

    private String failedReason;

    private Date lastFailTime;

    private Date dealFinishTime;

    private String ip;

    private String ipAddress;

    private String port;

    private String remark;

    private String ipCountry;

    public String getIpCountry() {
        return ipCountry;
    }

    public void setIpCountry(String ipCountry) {
        this.ipCountry = ipCountry;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode == null ? null : depositCoinCode.trim();
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode == null ? null : receiveCoinCode.trim();
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType == null ? null : changeType.trim();
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt == null ? null : depositCoinAmt.trim();
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt == null ? null : receiveCoinAmt.trim();
    }

    public String getOriginalReceiveCoinAmt() {
        return originalReceiveCoinAmt;
    }

    public void setOriginalReceiveCoinAmt(String originalReceiveCoinAmt) {
        this.originalReceiveCoinAmt = originalReceiveCoinAmt == null ? null : originalReceiveCoinAmt.trim();
    }

    public String getReceiveSwftAmt() {
        return receiveSwftAmt;
    }

    public void setReceiveSwftAmt(String receiveSwftAmt) {
        this.receiveSwftAmt = receiveSwftAmt == null ? null : receiveSwftAmt.trim();
    }

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate == null ? null : instantRate.trim();
    }

    public String getHasRoundTrip() {
        return hasRoundTrip;
    }

    public void setHasRoundTrip(String hasRoundTrip) {
        this.hasRoundTrip = hasRoundTrip == null ? null : hasRoundTrip.trim();
    }

    public String getAssociatedId() {
        return associatedId;
    }

    public void setAssociatedId(String associatedId) {
        this.associatedId = associatedId == null ? null : associatedId.trim();
    }

    public String getLimitReceiveCoinAmt() {
        return limitReceiveCoinAmt;
    }

    public void setLimitReceiveCoinAmt(String limitReceiveCoinAmt) {
        this.limitReceiveCoinAmt = limitReceiveCoinAmt == null ? null : limitReceiveCoinAmt.trim();
    }

    public String getLimitInstantRate() {
        return limitInstantRate;
    }

    public void setLimitInstantRate(String limitInstantRate) {
        this.limitInstantRate = limitInstantRate == null ? null : limitInstantRate.trim();
    }

    public String getDepositMin() {
        return depositMin;
    }

    public void setDepositMin(String depositMin) {
        this.depositMin = depositMin == null ? null : depositMin.trim();
    }

    public String getDepositMax() {
        return depositMax;
    }

    public void setDepositMax(String depositMax) {
        this.depositMax = depositMax == null ? null : depositMax.trim();
    }

    public String getMinerFee() {
        return minerFee;
    }

    public void setMinerFee(String minerFee) {
        this.minerFee = minerFee == null ? null : minerFee.trim();
    }

    public String getOrderState() {
        return orderState;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState == null ? null : orderState.trim();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId == null ? null : transactionId.trim();
    }

    public String getRefundDepositTxid() {
        return refundDepositTxid;
    }

    public void setRefundDepositTxid(String refundDepositTxid) {
        this.refundDepositTxid = refundDepositTxid == null ? null : refundDepositTxid.trim();
    }

    public String getRefundFeeTxid() {
        return refundFeeTxid;
    }

    public void setRefundFeeTxid(String refundFeeTxid) {
        this.refundFeeTxid = refundFeeTxid == null ? null : refundFeeTxid.trim();
    }

    public Date getBeginDepositsTime() {
        return beginDepositsTime;
    }

    public void setBeginDepositsTime(Date beginDepositsTime) {
        this.beginDepositsTime = beginDepositsTime;
    }

    public Date getBeginExchangeTime() {
        return beginExchangeTime;
    }

    public void setBeginExchangeTime(Date beginExchangeTime) {
        this.beginExchangeTime = beginExchangeTime;
    }

    public String getDealReceiveCoinAmt() {
        return dealReceiveCoinAmt;
    }

    public void setDealReceiveCoinAmt(String dealReceiveCoinAmt) {
        this.dealReceiveCoinAmt = dealReceiveCoinAmt == null ? null : dealReceiveCoinAmt.trim();
    }

    public String getDealInstantRate() {
        return dealInstantRate;
    }

    public void setDealInstantRate(String dealInstantRate) {
        this.dealInstantRate = dealInstantRate == null ? null : dealInstantRate.trim();
    }

    public String getDealResult() {
        return dealResult;
    }

    public void setDealResult(String dealResult) {
        this.dealResult = dealResult == null ? null : dealResult.trim();
    }

    public String getBackDepositCoinAmt() {
        return backDepositCoinAmt;
    }

    public void setBackDepositCoinAmt(String backDepositCoinAmt) {
        this.backDepositCoinAmt = backDepositCoinAmt == null ? null : backDepositCoinAmt.trim();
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

    public String getChoiseFeeType() {
        return choiseFeeType;
    }

    public void setChoiseFeeType(String choiseFeeType) {
        this.choiseFeeType = choiseFeeType == null ? null : choiseFeeType.trim();
    }

    public String getDepositCoinState() {
        return depositCoinState;
    }

    public void setDepositCoinState(String depositCoinState) {
        this.depositCoinState = depositCoinState == null ? null : depositCoinState.trim();
    }

    public String getDepositCoinFeeRate() {
        return depositCoinFeeRate;
    }

    public void setDepositCoinFeeRate(String depositCoinFeeRate) {
        this.depositCoinFeeRate = depositCoinFeeRate == null ? null : depositCoinFeeRate.trim();
    }

    public String getDepositCoinFeeAmt() {
        return depositCoinFeeAmt;
    }

    public void setDepositCoinFeeAmt(String depositCoinFeeAmt) {
        this.depositCoinFeeAmt = depositCoinFeeAmt == null ? null : depositCoinFeeAmt.trim();
    }

    public String getSwftCoinFeeRate() {
        return swftCoinFeeRate;
    }

    public void setSwftCoinFeeRate(String swftCoinFeeRate) {
        this.swftCoinFeeRate = swftCoinFeeRate == null ? null : swftCoinFeeRate.trim();
    }

    public String getSwftCoinState() {
        return swftCoinState;
    }

    public void setSwftCoinState(String swftCoinState) {
        this.swftCoinState = swftCoinState == null ? null : swftCoinState.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getDealDepositCoinAmt() {
        return dealDepositCoinAmt;
    }

    public void setDealDepositCoinAmt(String dealDepositCoinAmt) {
        this.dealDepositCoinAmt = dealDepositCoinAmt == null ? null : dealDepositCoinAmt.trim();
    }

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt == null ? null : refundCoinAmt.trim();
    }

    public String getRefundSwftAmt() {
        return refundSwftAmt;
    }

    public void setRefundSwftAmt(String refundSwftAmt) {
        this.refundSwftAmt = refundSwftAmt == null ? null : refundSwftAmt.trim();
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType == null ? null : sourceType.trim();
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getDetailState() {
        return detailState;
    }

    public void setDetailState(String detailState) {
        this.detailState = detailState == null ? null : detailState.trim();
    }

    public String getFailTimes() {
        return failTimes;
    }

    public void setFailTimes(String failTimes) {
        this.failTimes = failTimes == null ? null : failTimes.trim();
    }

    public String getFailedReason() {
        return failedReason;
    }

    public void setFailedReason(String failedReason) {
        this.failedReason = failedReason == null ? null : failedReason.trim();
    }

    public Date getLastFailTime() {
        return lastFailTime;
    }

    public void setLastFailTime(Date lastFailTime) {
        this.lastFailTime = lastFailTime;
    }

    public Date getDealFinishTime() {
        return dealFinishTime;
    }

    public void setDealFinishTime(Date dealFinishTime) {
        this.dealFinishTime = dealFinishTime;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress == null ? null : ipAddress.trim();
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port == null ? null : port.trim();
    }
}