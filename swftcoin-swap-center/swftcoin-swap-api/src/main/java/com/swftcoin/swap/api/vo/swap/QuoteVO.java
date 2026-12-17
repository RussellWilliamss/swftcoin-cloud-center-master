package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QuoteVO implements Serializable {

    @ApiModelProperty(value = "即时汇率")
    private String instantRate;
    @ApiModelProperty(value = "最低存储额")
    private String depositMin;
    @ApiModelProperty(value = "最高存储额")
    private String depositMax;
    @ApiModelProperty(value = "手续费")
    private String minerFee;
    @ApiModelProperty(value = "收币的手续费用")
    private String receiveCoinFee;
    @ApiModelProperty(value = "兑换费率")
    private String depositCoinFeeRate;
    @ApiModelProperty(value = "旷工费")
    private String chainFee;
    @ApiModelProperty(value = "折扣")
    private String isDiscount = "N";
    @ApiModelProperty(value = "燃烧率")
    private String burnRate = "0";
    @ApiModelProperty(value = "原币数量")
    private String depositCoinAmt;

    public String getIsDiscount() {
        return isDiscount;
    }
    public void setIsDiscount(String isDiscount) {
        this.isDiscount = isDiscount;
    }
    public String getDepositCoinFeeRate() {
        return depositCoinFeeRate;
    }
    public void setDepositCoinFeeRate(String depositCoinFeeRate) {
        this.depositCoinFeeRate = depositCoinFeeRate;
    }
    public String getChainFee() {
        return chainFee;
    }
    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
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
    public String getDepositMax() {
        return depositMax;
    }
    public void setDepositMax(String depositMax) {
        this.depositMax = depositMax;
    }
    public String getMinerFee() {
        return minerFee;
    }
    public void setMinerFee(String minerFee) {
        this.minerFee = minerFee;
    }

    public String getReceiveCoinFee() {
        return this.receiveCoinFee;
    }

    public void setReceiveCoinFee(String receiveCoinFee) {
        this.receiveCoinFee = receiveCoinFee;
    }

    public String getBurnRate() {
        return burnRate;
    }

    public void setBurnRate(String burnRate) {
        this.burnRate = burnRate;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    @Override
    public String toString() {
        return "QueryBaseInfoVO{" +
                "instantRate='" + instantRate + '\'' +
                ", depositMin='" + depositMin + '\'' +
                ", depositMax='" + depositMax + '\'' +
                ", minerFee='" + minerFee + '\'' +
                ", receiveCoinFee='" + receiveCoinFee + '\'' +
                ", depositCoinFeeRate='" + depositCoinFeeRate + '\'' +
                ", chainFee='" + chainFee + '\'' +
                ", isDiscount='" + isDiscount + '\'' +
                ", burnRate='" + burnRate + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                '}';
    }
}
