package com.swftcoin.db.dao.coinRemoveOrder;

import java.util.Date;

public class CoinRemoveOrderPO {
    private Long id;

    private String orderId;

    private String depositCoinAmt;

    private String depositCoinCode;

    private String receiveCoinAmt;

    private String receiveCoinCode;

    private String changeType;

    private String exName;

    private String swapType;

    private String detailState;

    private String dealResult;

    private String remark;

    private String failedReason;

    private String partialSuccess;

    private String mqPushKey;

    private String sendChannel;

    private String destinationAddr;

    private String refundAddr;

    private String platformAddr;

    private String expectReceiveCoinAmt;

    private String receiveSwftAmt;

    private String instantRate;

    private String depositMin;

    private String depositMax;

    private String minerFee;

    private String orderUrlAddr;

    private String orderState;

    private String transactionId;

    private String refundDepositTxid;

    private String depositTxid;

    private Date beginDepositsTime;

    private Date beginExchangeTime;

    private String dealReceiveCoinAmt;

    private String dealInstantRate;

    private Date createTime;

    private Date updateTime;

    private Date dealFinishTime;

    private Date completeTime;

    private String choiseFeeType;

    private String depositCoinState;

    private String depositCoinFeeRate;

    private String depositCoinFeeAmt;

    private String swftCoinFeeRate;

    private String dealDepositCoinAmt;

    private String refundCoinAmt;

    private String equipmentNo;

    private String sourceType;

    private String userNo;

    private String ip;

    private String ipAddress;

    private String sourceFlag;

    private String developerId;

    private String platformSource;

    private String feeUsdtAmt;

    private String swapUsdtAmt;

    private String port;

    public String getPlatformSource() {
        return platformSource;
    }

    public void setPlatformSource(String platformSource) {
        this.platformSource = platformSource == null ? null : platformSource.trim();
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

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt == null ? null : depositCoinAmt.trim();
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode == null ? null : depositCoinCode.trim();
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt == null ? null : receiveCoinAmt.trim();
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

    public String getExName() {
        return exName;
    }

    public void setExName(String exName) {
        this.exName = exName == null ? null : exName.trim();
    }

    public String getSwapType() {
        return swapType;
    }

    public void setSwapType(String swapType) {
        this.swapType = swapType == null ? null : swapType.trim();
    }

    public String getDetailState() {
        return detailState;
    }

    public void setDetailState(String detailState) {
        this.detailState = detailState == null ? null : detailState.trim();
    }

    public String getDealResult() {
        return dealResult;
    }

    public void setDealResult(String dealResult) {
        this.dealResult = dealResult == null ? null : dealResult.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getFailedReason() {
        return failedReason;
    }

    public void setFailedReason(String failedReason) {
        this.failedReason = failedReason == null ? null : failedReason.trim();
    }

    public String getPartialSuccess() {
        return partialSuccess;
    }

    public void setPartialSuccess(String partialSuccess) {
        this.partialSuccess = partialSuccess == null ? null : partialSuccess.trim();
    }

    public String getMqPushKey() {
        return mqPushKey;
    }

    public void setMqPushKey(String mqPushKey) {
        this.mqPushKey = mqPushKey == null ? null : mqPushKey.trim();
    }

    public String getSendChannel() {
        return sendChannel;
    }

    public void setSendChannel(String sendChannel) {
        this.sendChannel = sendChannel == null ? null : sendChannel.trim();
    }

    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr == null ? null : destinationAddr.trim();
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr == null ? null : refundAddr.trim();
    }

    public String getPlatformAddr() {
        return platformAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr == null ? null : platformAddr.trim();
    }

    public String getExpectReceiveCoinAmt() {
        return expectReceiveCoinAmt;
    }

    public void setExpectReceiveCoinAmt(String expectReceiveCoinAmt) {
        this.expectReceiveCoinAmt = expectReceiveCoinAmt == null ? null : expectReceiveCoinAmt.trim();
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

    public String getOrderUrlAddr() {
        return orderUrlAddr;
    }

    public void setOrderUrlAddr(String orderUrlAddr) {
        this.orderUrlAddr = orderUrlAddr == null ? null : orderUrlAddr.trim();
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

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid == null ? null : depositTxid.trim();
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

    public Date getDealFinishTime() {
        return dealFinishTime;
    }

    public void setDealFinishTime(Date dealFinishTime) {
        this.dealFinishTime = dealFinishTime;
    }

    public Date getCompleteTime() {
        return completeTime;
    }

    public void setCompleteTime(Date completeTime) {
        this.completeTime = completeTime;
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

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag == null ? null : sourceFlag.trim();
    }

    public String getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(String developerId) {
        this.developerId = developerId == null ? null : developerId.trim();
    }

    public String getFeeUsdtAmt() {
        return feeUsdtAmt;
    }

    public void setFeeUsdtAmt(String feeUsdtAmt) {
        this.feeUsdtAmt = feeUsdtAmt == null ? null : feeUsdtAmt.trim();
    }

    public String getSwapUsdtAmt() {
        return swapUsdtAmt;
    }

    public void setSwapUsdtAmt(String swapUsdtAmt) {
        this.swapUsdtAmt = swapUsdtAmt == null ? null : swapUsdtAmt.trim();
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port == null ? null : port.trim();
    }
}