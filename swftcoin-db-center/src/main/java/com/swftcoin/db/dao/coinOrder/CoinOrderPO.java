package com.swftcoin.db.dao.coinOrder;

import java.util.Date;

public class CoinOrderPO {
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

    private String destinationAddr;

    private String refundAddr;

    private String dealResult;

    private String expectReceiveCoinAmt;

    private String mqPushKey;


    private String receiveSwftAmt;


    private String platformAddr;


    private String instantRate;

    private String depositMin;

    private String minerFee;

    private String orderUrlAddr;

    private String orderState;

    private String sendChannel;

    private String transactionId;

    private String refundDepositTxid;


    private Date beginDepositsTime;


    private Date beginExchangeTime;

    private String dealReceiveCoinAmt;

    private String dealInstantRate;


    private Date createTime;

    private Date updateTime;

    private Date dealFinishTime;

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

    private String failedReason;

    private String sourceFlag;

    private String developerId;

    private String platformSource;

    private String feeUsdtAmt;

    private String remark;

    private String port;

    private String partialSuccess;

    private String depositMax;

    private String depositTxid;

    private String swapUsdtAmt;

    private String operator;

    private String depositModel;

    private String thirdPlatformId;

    private String feeModel;

    private String feeDetails;

    private String utmSource;

    private String refundReason;

    private String ipCountry;

    private String slippage;

    // 退币地址评分
    private String slowmistRefundScore;

    private String slowmistToScore;

    private String thirdFeeRate;

    private String statisticsLevel;


    public Long getId() {
        return id;
    }

    public String getStatisticsLevel() {
        return statisticsLevel;
    }

    public void setStatisticsLevel(String statisticsLevel) {
        this.statisticsLevel = statisticsLevel;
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

    public String getSlowmistRefundScore() {
        return slowmistRefundScore;
    }

    public void setSlowmistRefundScore(String slowmistRefundScore) {
        this.slowmistRefundScore = slowmistRefundScore;
    }

    public String getSlowmistToScore() {
        return slowmistToScore;
    }

    public void setSlowmistToScore(String slowmistToScore) {
        this.slowmistToScore = slowmistToScore;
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

    public String getDealResult() {
        return dealResult;
    }

    public void setDealResult(String dealResult) {
        this.dealResult = dealResult == null ? null : dealResult.trim();
    }

    public String getExpectReceiveCoinAmt() {
        return expectReceiveCoinAmt;
    }

    public void setExpectReceiveCoinAmt(String expectReceiveCoinAmt) {
        this.expectReceiveCoinAmt = expectReceiveCoinAmt;
    }

    public String getMqPushKey() {
        return mqPushKey;
    }

    public void setMqPushKey(String mqPushKey) {
        this.mqPushKey = mqPushKey;
    }

    public String getReceiveSwftAmt() {
        return receiveSwftAmt;
    }

    public void setReceiveSwftAmt(String receiveSwftAmt) {
        this.receiveSwftAmt = receiveSwftAmt;
    }

    public String getPlatformAddr() {
        return platformAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr;
    }

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate;
    }

    public String getDepositMin() {
        return depositMin;
    }

    public void setDepositMin(String depositMin) {
        this.depositMin = depositMin;
    }

    public String getMinerFee() {
        return minerFee;
    }

    public void setMinerFee(String minerFee) {
        this.minerFee = minerFee;
    }

    public String getOrderUrlAddr() {
        return orderUrlAddr;
    }

    public void setOrderUrlAddr(String orderUrlAddr) {
        this.orderUrlAddr = orderUrlAddr;
    }

    public String getOrderState() {
        return orderState;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState;
    }

    public String getSendChannel() {
        return sendChannel;
    }

    public void setSendChannel(String sendChannel) {
        this.sendChannel = sendChannel;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getRefundDepositTxid() {
        return refundDepositTxid;
    }

    public void setRefundDepositTxid(String refundDepositTxid) {
        this.refundDepositTxid = refundDepositTxid;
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
        this.dealReceiveCoinAmt = dealReceiveCoinAmt;
    }

    public String getDealInstantRate() {
        return dealInstantRate;
    }

    public void setDealInstantRate(String dealInstantRate) {
        this.dealInstantRate = dealInstantRate;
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

    public String getChoiseFeeType() {
        return choiseFeeType;
    }

    public void setChoiseFeeType(String choiseFeeType) {
        this.choiseFeeType = choiseFeeType;
    }

    public String getDepositCoinState() {
        return depositCoinState;
    }

    public void setDepositCoinState(String depositCoinState) {
        this.depositCoinState = depositCoinState;
    }

    public String getDepositCoinFeeRate() {
        return depositCoinFeeRate;
    }

    public void setDepositCoinFeeRate(String depositCoinFeeRate) {
        this.depositCoinFeeRate = depositCoinFeeRate;
    }

    public String getDepositCoinFeeAmt() {
        return depositCoinFeeAmt;
    }

    public void setDepositCoinFeeAmt(String depositCoinFeeAmt) {
        this.depositCoinFeeAmt = depositCoinFeeAmt;
    }

    public String getSwftCoinFeeRate() {
        return swftCoinFeeRate;
    }

    public void setSwftCoinFeeRate(String swftCoinFeeRate) {
        this.swftCoinFeeRate = swftCoinFeeRate;
    }

    public String getDealDepositCoinAmt() {
        return dealDepositCoinAmt;
    }

    public void setDealDepositCoinAmt(String dealDepositCoinAmt) {
        this.dealDepositCoinAmt = dealDepositCoinAmt;
    }

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt;
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getFailedReason() {
        return failedReason;
    }

    public void setFailedReason(String failedReason) {
        this.failedReason = failedReason;
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag;
    }

    public String getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(String developerId) {
        this.developerId = developerId;
    }

    public String getFeeUsdtAmt() {
        return feeUsdtAmt;
    }

    public void setFeeUsdtAmt(String feeUsdtAmt) {
        this.feeUsdtAmt = feeUsdtAmt;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getPartialSuccess() {
        return partialSuccess;
    }

    public void setPartialSuccess(String partialSuccess) {
        this.partialSuccess = partialSuccess;
    }

    public String getDepositMax() {
        return depositMax;
    }

    public void setDepositMax(String depositMax) {
        this.depositMax = depositMax;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }

    public String getSwapUsdtAmt() {
        return swapUsdtAmt;
    }

    public void setSwapUsdtAmt(String swapUsdtAmt) {
        this.swapUsdtAmt = swapUsdtAmt;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getPlatformSource() {
        return platformSource;
    }

    public void setPlatformSource(String platformSource) {
        this.platformSource = platformSource;
    }

    public String getDepositModel() {
        return depositModel;
    }

    public void setDepositModel(String depositModel) {
        this.depositModel = depositModel;
    }

    public String getThirdPlatformId() {
        return thirdPlatformId;
    }

    public void setThirdPlatformId(String thirdPlatformId) {
        this.thirdPlatformId = thirdPlatformId;
    }

    public String getFeeModel() {
        return feeModel;
    }

    public void setFeeModel(String feeModel) {
        this.feeModel = feeModel;
    }

    public String getFeeDetails() {
        return feeDetails;
    }

    public void setFeeDetails(String feeDetails) {
        this.feeDetails = feeDetails;
    }

    public String getUtmSource() {
        return utmSource;
    }

    public void setUtmSource(String utmSource) {
        this.utmSource = utmSource;
    }

    public String getRefundReason() {
        return refundReason;
    }

    public void setRefundReason(String refundReason) {
        this.refundReason = refundReason;
    }

    public String getIpCountry() {
        return ipCountry;
    }

    public void setIpCountry(String ipCountry) {
        this.ipCountry = ipCountry;
    }

    public String getSlippage() {
        return slippage;
    }

    public void setSlippage(String slippage) {
        this.slippage = slippage;
    }

    public String getThirdFeeRate() {
        return thirdFeeRate;
    }

    public void setThirdFeeRate(String thirdFeeRate) {
        this.thirdFeeRate = thirdFeeRate;
    }
}