package com.swftcoin.swap.api.vo.swap;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QueryAllTradeVO implements Serializable {

    @ApiModelProperty(value = "原币币种")
    private String fromCoinCode;

    @ApiModelProperty(value = "目标币币种")
    private String toCoinCode;

    @ApiModelProperty(value = "原币数量")
    private String fromCoinAmt;
    @ApiModelProperty(value = "目标币数量")
    private String toCoinAmt;
    @ApiModelProperty(value = "兑换开始日期")
    private String beginDate;
    @ApiModelProperty(value = "手续费币种")
    private String feeCoinCode;
    @ApiModelProperty(value = "手续费数量")
    private String feeCoinAmt;
    @ApiModelProperty(value = "订单号")
    private String orderId;
    @ApiModelProperty(value = "订单状态 未完成、交换中、完成、超时、兑换失败")
    private String tradeState;
    @ApiModelProperty(value = "兑换方式")
    private String changeType;
    @ApiModelProperty(value = "涨跌百分比")
    private String percentChange;
    @ApiModelProperty(value = "订单标识(已完成,进行中)")
    private String tradeFlag;

    @ApiModelProperty(value = "订单状态")
    private String detailState;

    @ApiModelProperty(value = "链上旷工费")
    private String chainFee;

    @ApiModelProperty(value = "原币手续费")
    private String depositFeeRate;
    @ApiModelProperty(value = "汇率")
    private String instantRate;

    private String nftUrl = "";

    private String isNft = "";

    private String payTokenUrl = "";

    private JSONObject router ;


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
    public String getDetailState() {
        return detailState;
    }
    public void setDetailState(String detailState) {
        this.detailState = detailState;
    }
    public String getChangeType() {
        return changeType;
    }
    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }
    public String getTradeState() {
        return tradeState;
    }
    public void setTradeState(String tradeState) {
        this.tradeState = tradeState;
    }
    public String getOrderId() {
        return orderId;
    }
    public void setOrderId(String orderId) {
        this.orderId = orderId;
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
    public String getFromCoinAmt() {
        return fromCoinAmt;
    }
    public void setFromCoinAmt(String fromCoinAmt) {
        this.fromCoinAmt = fromCoinAmt;
    }
    public String getToCoinAmt() {
        return toCoinAmt;
    }
    public void setToCoinAmt(String toCoinAmt) {
        this.toCoinAmt = toCoinAmt;
    }
    public String getBeginDate() {
        return beginDate;
    }
    public void setBeginDate(String beginDate) {
        this.beginDate = beginDate;
    }
    public String getFeeCoinCode() {
        return feeCoinCode;
    }
    public void setFeeCoinCode(String feeCoinCode) {
        this.feeCoinCode = feeCoinCode;
    }
    public String getFeeCoinAmt() {
        return feeCoinAmt;
    }
    public void setFeeCoinAmt(String feeCoinAmt) {
        this.feeCoinAmt = feeCoinAmt;
    }

    public String getTradeFlag() {
        return tradeFlag;
    }

    public void setTradeFlag(String tradeFlag) {
        this.tradeFlag = tradeFlag;
    }

    public String getNftUrl() { return nftUrl; }
    public void setNftUrl(String nftUrl) { this.nftUrl = nftUrl; }

    public String getIsNft() { return isNft; }
    public void setIsNft(String isNft) { this.isNft = isNft; }

    public String getPayTokenUrl() { return payTokenUrl; }
    public void setPayTokenUrl(String payTokenUrl) { this.payTokenUrl = payTokenUrl; }


    /**
     * 获取 涨跌百分比
     */
    public String getPercentChange() {
        return this.percentChange;
    }

    /**
     * 设置 涨跌百分比
     */
    public void setPercentChange(String percentChange) {
        this.percentChange = percentChange;
    }

    @Override
    public String toString() {
        return "QueryAllTradeVO{" +
                "fromCoinCode='" + fromCoinCode + '\'' +
                ", toCoinCode='" + toCoinCode + '\'' +
                ", fromCoinAmt='" + fromCoinAmt + '\'' +
                ", toCoinAmt='" + toCoinAmt + '\'' +
                ", beginDate='" + beginDate + '\'' +
                ", feeCoinCode='" + feeCoinCode + '\'' +
                ", feeCoinAmt='" + feeCoinAmt + '\'' +
                ", orderId='" + orderId + '\'' +
                ", tradeState='" + tradeState + '\'' +
                ", changeType='" + changeType + '\'' +
                ", percentChange='" + percentChange + '\'' +
                ", tradeFlag='" + tradeFlag + '\'' +
                ", detailState='" + detailState + '\'' +
                ", chainFee='" + chainFee + '\'' +
                ", depositFeeRate='" + depositFeeRate + '\'' +
                ", instantRate='" + instantRate + '\'' +
                ", nftUrl='" + nftUrl + '\'' +
                ", isNft='" + isNft + '\'' +
                ", payTokenUrl='" + payTokenUrl + '\'' +
                ", router=" + router +
                '}';
    }

    public JSONObject getRouter() {
        return router;
    }

    public void setRouter(JSONObject router) {
        this.router = router;
    }
}
