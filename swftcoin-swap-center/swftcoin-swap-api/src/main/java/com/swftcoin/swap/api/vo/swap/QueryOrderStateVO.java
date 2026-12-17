package com.swftcoin.swap.api.vo.swap;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

public class QueryOrderStateVO implements Serializable {

    @ApiModelProperty(value = "订单号")
    private String orderId;
    @ApiModelProperty(value = "存币币种")
    private String depositCoinCode;
    @ApiModelProperty(value = "接收币币种")
    private String receiveCoinCode;
    @ApiModelProperty(value = "存币数量")
    private String depositCoinAmt;
    @ApiModelProperty(value = "接收币数量")
    private String receiveCoinAmt;
    @ApiModelProperty(value = "速币数量")
    private String receiveSwftAmt;
    @ApiModelProperty(value = "存币的存放状态")
    private String depositCoinState;
    @ApiModelProperty(value = "存币地址")
    private String platformAddr;
    @ApiModelProperty(value = "存币的手续费率")
    private String depositCoinFeeRate;
    @ApiModelProperty(value = "存币的手续费金额")
    private String depositCoinFeeAmt;
    @ApiModelProperty(value = "速币的手续费率")
    private String swftCoinFeeRate;
    @ApiModelProperty(value = "订单状态")
    private String orderState;
    @ApiModelProperty(value = "速币接收地址")
    private String swftReceiveAddr;
    @ApiModelProperty(value = "速币存放状态")
    private String swftCoinState;
    @ApiModelProperty(value = "退币时的矿工费")
    private String refundCoinMinerFee;
    @ApiModelProperty(value = "退币金额")
    private String refundCoinAmt;
    @ApiModelProperty(value = "退速币金额")
    private String refundSwftAmt;
    @ApiModelProperty(value = "目标币接收地址")
    private String destinationAddr;
    @ApiModelProperty(value = "退原币的地址")
    private String refundAddr;
    @ApiModelProperty(value = "退手续费的地址")
    private String swftRefundAddr;
    @ApiModelProperty(value = "手续费类型")
    private String choiseFeeType;
    @ApiModelProperty(value = "详情状态")
    private String detailState;
    @ApiModelProperty(value = "2017-09-17新增字段:添加交易id")
    private String transactionId;
    @ApiModelProperty(value = "退款交易id")
    private String refundDepositTxid;

    @ApiModelProperty(value = "存币 hash")
    private String depositTxid;

    @ApiModelProperty(value = "接收货币真实值")
    private String dealReceiveCoinAmt;

    private JSONObject router;

    @ApiModelProperty(value = "退币失败原因")
    private String refundReason;


    /**
     * 订单交易状态:wait_deposits:待存币、wait_fee:待存手续费、exchange:交换中、complete:兑换成功（完成）、timeout:超时、wait_refund:兑换失败，待退币、refund_complete：已退币
     */
    @ApiModelProperty(value = "订单交易状态")
    private String tradeState;

    @ApiModelProperty(value = "兑换类型")
    private String changeType;

    @ApiModelProperty(value = "订单完成的时间")
    private String dealFinishTime;

    @ApiModelProperty(value = "创建时间")
    private String createTime;

    @ApiModelProperty(value = "是否展示复用地址")
    private String timeoutShowPlatformAddr;

    @ApiModelProperty(value = "链上旷工费")
    private String chainFee;

    @ApiModelProperty(value = "确认数")
    private String confirms;

    private String depositHashExplore;
    private String receiveHashExplore;
    private String refundHashExplore;

    @ApiModelProperty(value = "汇率")
    private String instantRate;
    @ApiModelProperty(value = "折扣")
    private String isDiscount = "N";
    private String kycUrl;
    private String nftUrl;
    private String isNft = "";
    private String payTokenUrl = "";
    @ApiModelProperty(value = "燃烧率")
    private String burnRate = "0";
    private boolean isNoGas;
    private String depositGasFeeAmt;
    private String gasFee;
    private String gasCode;

    public String getOrderId() {
        return orderId;
    }

    public boolean isNoGas() {
        return isNoGas;
    }

    public void setNoGas(boolean noGas) {
        isNoGas = noGas;
    }

    public String getDepositGasFeeAmt() {
        return depositGasFeeAmt;
    }

    public void setDepositGasFeeAmt(String depositGasFeeAmt) {
        this.depositGasFeeAmt = depositGasFeeAmt;
    }

    public String getGasFee() {
        return gasFee;
    }

    public void setGasFee(String gasFee) {
        this.gasFee = gasFee;
    }

    public String getGasCode() {
        return gasCode;
    }

    public void setGasCode(String gasCode) {
        this.gasCode = gasCode;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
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

    public String getReceiveSwftAmt() {
        return receiveSwftAmt;
    }

    public void setReceiveSwftAmt(String receiveSwftAmt) {
        this.receiveSwftAmt = receiveSwftAmt;
    }

    public String getDepositCoinState() {
        return depositCoinState;
    }

    public void setDepositCoinState(String depositCoinState) {
        this.depositCoinState = depositCoinState;
    }

    public String getPlatformAddr() {
        return platformAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr;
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

    public String getOrderState() {
        return orderState;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState;
    }

    public String getSwftReceiveAddr() {
        return swftReceiveAddr;
    }

    public void setSwftReceiveAddr(String swftReceiveAddr) {
        this.swftReceiveAddr = swftReceiveAddr;
    }

    public String getSwftCoinState() {
        return swftCoinState;
    }

    public void setSwftCoinState(String swftCoinState) {
        this.swftCoinState = swftCoinState;
    }

    public String getRefundCoinMinerFee() {
        return refundCoinMinerFee;
    }

    public void setRefundCoinMinerFee(String refundCoinMinerFee) {
        this.refundCoinMinerFee = refundCoinMinerFee;
    }

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt;
    }

    public String getRefundSwftAmt() {
        return refundSwftAmt;
    }

    public void setRefundSwftAmt(String refundSwftAmt) {
        this.refundSwftAmt = refundSwftAmt;
    }

    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr;
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }

    public String getSwftRefundAddr() {
        return swftRefundAddr;
    }

    public void setSwftRefundAddr(String swftRefundAddr) {
        this.swftRefundAddr = swftRefundAddr;
    }

    public String getChoiseFeeType() {
        return choiseFeeType;
    }

    public void setChoiseFeeType(String choiseFeeType) {
        this.choiseFeeType = choiseFeeType;
    }

    public String getDetailState() {
        return detailState;
    }

    public void setDetailState(String detailState) {
        this.detailState = detailState;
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

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }

    public String getDealReceiveCoinAmt() {
        return dealReceiveCoinAmt;
    }

    public void setDealReceiveCoinAmt(String dealReceiveCoinAmt) {
        this.dealReceiveCoinAmt = dealReceiveCoinAmt;
    }

    public String getTradeState() {
        return tradeState;
    }

    public void setTradeState(String tradeState) {
        this.tradeState = tradeState;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public String getDealFinishTime() {
        return dealFinishTime;
    }

    public void setDealFinishTime(String dealFinishTime) {
        this.dealFinishTime = dealFinishTime;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getTimeoutShowPlatformAddr() {
        return timeoutShowPlatformAddr;
    }

    public void setTimeoutShowPlatformAddr(String timeoutShowPlatformAddr) {
        this.timeoutShowPlatformAddr = timeoutShowPlatformAddr;
    }

    public String getChainFee() {
        return chainFee;
    }

    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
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

    public String getRefundHashExplore() {
        return refundHashExplore;
    }

    public void setRefundHashExplore(String refundHashExplore) {
        this.refundHashExplore = refundHashExplore;
    }

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate;
    }

    public String getIsDiscount() {
        return isDiscount;
    }

    public void setIsDiscount(String isDiscount) {
        this.isDiscount = isDiscount;
    }

    public String getKycUrl() {
        return kycUrl;
    }

    public void setKycUrl(String kycUrl) {
        this.kycUrl = kycUrl;
    }

    public String getNftUrl() {
        return nftUrl;
    }

    public void setNftUrl(String nftUrl) {
        this.nftUrl = nftUrl;
    }

    public String getIsNft() {
        return isNft;
    }

    public void setIsNft(String isNft) {
        this.isNft = isNft;
    }

    public String getPayTokenUrl() {
        return payTokenUrl;
    }

    public void setPayTokenUrl(String payTokenUrl) {
        this.payTokenUrl = payTokenUrl;
    }

    public String getBurnRate() {
        return burnRate;
    }

    public void setBurnRate(String burnRate) {
        this.burnRate = burnRate;
    }

    public JSONObject getRouter() {
        return router;
    }

    public void setRouter(JSONObject router) {
        this.router = router;
    }

    public String getRefundReason() {
        return refundReason;
    }

    public void setRefundReason(String refundReason) {
        this.refundReason = refundReason;
    }

    public String getConfirms() {
        return confirms;
    }

    public void setConfirms(String confirms) {
        this.confirms = confirms;
    }

    @Override
    public String toString() {
        return "QueryOrderStateVO{" +
                "orderId='" + orderId + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", receiveSwftAmt='" + receiveSwftAmt + '\'' +
                ", depositCoinState='" + depositCoinState + '\'' +
                ", platformAddr='" + platformAddr + '\'' +
                ", depositCoinFeeRate='" + depositCoinFeeRate + '\'' +
                ", depositCoinFeeAmt='" + depositCoinFeeAmt + '\'' +
                ", swftCoinFeeRate='" + swftCoinFeeRate + '\'' +
                ", orderState='" + orderState + '\'' +
                ", swftReceiveAddr='" + swftReceiveAddr + '\'' +
                ", swftCoinState='" + swftCoinState + '\'' +
                ", refundCoinMinerFee='" + refundCoinMinerFee + '\'' +
                ", refundCoinAmt='" + refundCoinAmt + '\'' +
                ", refundSwftAmt='" + refundSwftAmt + '\'' +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", swftRefundAddr='" + swftRefundAddr + '\'' +
                ", choiseFeeType='" + choiseFeeType + '\'' +
                ", detailState='" + detailState + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", refundDepositTxid='" + refundDepositTxid + '\'' +
                ", depositTxid='" + depositTxid + '\'' +
                ", dealReceiveCoinAmt='" + dealReceiveCoinAmt + '\'' +
                ", router=" + router +
                ", refundReason='" + refundReason + '\'' +
                ", tradeState='" + tradeState + '\'' +
                ", changeType='" + changeType + '\'' +
                ", dealFinishTime='" + dealFinishTime + '\'' +
                ", createTime='" + createTime + '\'' +
                ", timeoutShowPlatformAddr='" + timeoutShowPlatformAddr + '\'' +
                ", chainFee='" + chainFee + '\'' +
                ", confirms='" + confirms + '\'' +
                ", depositHashExplore='" + depositHashExplore + '\'' +
                ", receiveHashExplore='" + receiveHashExplore + '\'' +
                ", refundHashExplore='" + refundHashExplore + '\'' +
                ", instantRate='" + instantRate + '\'' +
                ", isDiscount='" + isDiscount + '\'' +
                ", kycUrl='" + kycUrl + '\'' +
                ", nftUrl='" + nftUrl + '\'' +
                ", isNft='" + isNft + '\'' +
                ", payTokenUrl='" + payTokenUrl + '\'' +
                ", burnRate='" + burnRate + '\'' +
                ", isNoGas=" + isNoGas +
                ", depositGasFeeAmt='" + depositGasFeeAmt + '\'' +
                ", gasFee='" + gasFee + '\'' +
                ", gasCode='" + gasCode + '\'' +
                '}';
    }
}
