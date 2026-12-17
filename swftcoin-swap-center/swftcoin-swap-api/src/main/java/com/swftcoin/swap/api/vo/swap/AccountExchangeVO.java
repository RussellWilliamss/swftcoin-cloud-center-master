package com.swftcoin.swap.api.vo.swap;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

public class AccountExchangeVO implements Serializable {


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
    private String depositCoinState = "";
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
    private String swftReceiveAddr = "";
    @ApiModelProperty(value = "速币存放状态")
    private String swftCoinState = "";
    @ApiModelProperty(value = "退币时的矿工费")
    private String refundCoinMinerFee = "";
    @ApiModelProperty(value = "退币金额")
    private String refundCoinAmt = "";
    @ApiModelProperty(value = "退速币金额")
    private String refundSwftAmt = "";
    @ApiModelProperty(value = "目标币接收地址")
    private String destinationAddr;
    @ApiModelProperty(value = "退原币的地址")
    private String refundAddr;
    @ApiModelProperty(value = "退手续费的地址")
    private String swftRefundAddr = "";
    @ApiModelProperty(value = "手续费类型")
    private String choiseFeeType;
    @ApiModelProperty(value = "详情状态")
    private String detailState;
    @ApiModelProperty(value = "兑换类型")
    private String changeType;
    @ApiModelProperty(value = "开发者id，其他平台传过来的订单号")
    private String developerId = "";
    @ApiModelProperty(value = "添加交易id")
    private String transactionId = "";

    @ApiModelProperty(value = "退款交易id")
    private String refundDepositTxid = "";

    @ApiModelProperty(value = "存币交易id")
    private String depositTxid = "";

    @ApiModelProperty(value = "三方KYC的链接")
    private String kycUrl = "";

    private String dealFinishTime;

    @ApiModelProperty(value = "创建时间")
    private String createTime;

    @ApiModelProperty(value = "旷工费")
    private String chainFee;

    @ApiModelProperty(value = "原币手续费")
    private String depositFeeRate;
    @ApiModelProperty(value = "汇率")
    private String instantRate;
    @ApiModelProperty(value = "折扣")
    private String isDiscount = "N";

    @ApiModelProperty(value = "xrp相关信息")
    private String xrpInfo;

    @ApiModelProperty(value = "燃烧率")
    private String burnRate = "0";

    @ApiModelProperty(value = "免 gas 兑换返回的待签名数据")
    private String noGasTxInfo ;

    @ApiModelProperty(value = "call_data")
    private JSONObject txInfo;

    @ApiModelProperty(value = "btcMemo")
    private String btcMemo;


    public void setTxInfo(JSONObject txInfo) {
        this.txInfo = txInfo;
    }

    public JSONObject getTxInfo() {
        return txInfo;
    }

    @Override
    public String toString() {
        return "AccountExchangeVO{" +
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
                ", changeType='" + changeType + '\'' +
                ", developerId='" + developerId + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", refundDepositTxid='" + refundDepositTxid + '\'' +
                ", depositTxid='" + depositTxid + '\'' +
                ", kycUrl='" + kycUrl + '\'' +
                ", dealFinishTime='" + dealFinishTime + '\'' +
                ", createTime='" + createTime + '\'' +
                ", chainFee='" + chainFee + '\'' +
                ", depositFeeRate='" + depositFeeRate + '\'' +
                ", instantRate='" + instantRate + '\'' +
                ", isDiscount='" + isDiscount + '\'' +
                ", xrpInfo='" + xrpInfo + '\'' +
                ", burnRate='" + burnRate + '\'' +
                ", noGasTxInfo='" + noGasTxInfo + '\'' +
                ", txInfo=" + txInfo +
                ", btcMemo='" + btcMemo + '\'' +
                '}';
    }

    public String getNoGasTxInfo() {
        return noGasTxInfo;
    }

    public void setNoGasTxInfo(String noGasTxInfo) {
        this.noGasTxInfo = noGasTxInfo;
    }



    public String getIsDiscount() {
        return isDiscount;
    }

    public void setIsDiscount(String isDiscount) {
        this.isDiscount = isDiscount;
    }

    public String getDepositFeeRate() {
        return depositFeeRate;
    }

    public void setDepositFeeRate(String depositFeeRate) {
        this.depositFeeRate = depositFeeRate;
    }

    public String getInstantRate() {
        return instantRate;
    }

    public void setInstantRate(String instantRate) {
        this.instantRate = instantRate;
    }

    public String getChainFee() {
        return chainFee;
    }

    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid == null ? "": depositTxid;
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

    public String getKycUrl() {
        return kycUrl;
    }

    public void setKycUrl(String kycUrl) {
        this.kycUrl = kycUrl == null ? "":kycUrl;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public String getDetailState() {
        return (detailState == null ? "" : detailState.trim());
    }

    public void setDetailState(String detailState) {
        this.detailState = detailState;
    }

    public String getChoiseFeeType() {
        return (choiseFeeType == null ? "" : choiseFeeType.trim());
    }

    public void setChoiseFeeType(String choiseFeeType) {
        this.choiseFeeType = choiseFeeType;
    }

    public String getOrderId() {
        return orderId;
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
        this.swftReceiveAddr = swftReceiveAddr == null ? "" : swftReceiveAddr;
    }

    public String getSwftCoinState() {
        return swftCoinState;
    }

    public void setSwftCoinState(String swftCoinState) {
        this.swftCoinState = swftCoinState == null ? "" : swftCoinState;
    }

    public String getRefundCoinMinerFee() {
        return refundCoinMinerFee;
    }

    public void setRefundCoinMinerFee(String refundCoinMinerFee) {
        this.refundCoinMinerFee = refundCoinMinerFee == null ? "" : refundCoinMinerFee;
    }

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt == null ? "" : refundCoinAmt;
    }

    public String getRefundSwftAmt() {
        return refundSwftAmt;
    }

    public void setRefundSwftAmt(String refundSwftAmt) {
        this.refundSwftAmt = refundSwftAmt == null ? "" : refundSwftAmt;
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
        this.swftRefundAddr = swftRefundAddr == null ? "" : swftRefundAddr;
    }

    /**
     * 获取 开发者id，其他平台传过来的订单号
     */
    public String getDeveloperId() {
        return this.developerId;
    }

    /**
     * 设置 开发者id，其他平台传过来的订单号
     */
    public void setDeveloperId(String developerId) {
        this.developerId = developerId == null ? "" : developerId;
    }

    /**
     * 获取 2017-09-17新增字段:添加交易id
     */
    public String getTransactionId() {
        return this.transactionId;
    }

    /**
     * 设置 2017-09-17新增字段:添加交易id
     */
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId == null ? "" : transactionId;
    }

    /**
     * 获取 2017-09-18新增字段:退款交易id、退手续费交易id
     */
    public String getRefundDepositTxid() {
        return this.refundDepositTxid;
    }

    /**
     * 设置 2017-09-18新增字段:退款交易id、退手续费交易id
     */
    public void setRefundDepositTxid(String refundDepositTxid) {
        this.refundDepositTxid = refundDepositTxid == null ? "" : refundDepositTxid;
    }

    public String getBurnRate() {
        return burnRate;
    }

    public void setBurnRate(String burnRate) {
        this.burnRate = burnRate;
    }

    public String getXrpInfo() {
        return xrpInfo;
    }

    public void setXrpInfo(String xrpInfo) {
        this.xrpInfo = xrpInfo;
    }

    public String getBtcMemo() {
        return btcMemo;
    }

    public void setBtcMemo(String btcMemo) {
        this.btcMemo = btcMemo;
    }
}
