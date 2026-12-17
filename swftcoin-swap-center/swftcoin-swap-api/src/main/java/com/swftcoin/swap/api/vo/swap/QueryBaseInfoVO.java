package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;

import java.io.Serializable;

public class QueryBaseInfoVO implements Serializable {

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
    @ApiModelProperty(value = "时间")
    private String estimatedTime;
    @ApiModelProperty(value = "是否支持免 gas兑换")
    private boolean isSupportNoGas;

    @ApiModelProperty(value = "是否支持兑换")
    private boolean isSupport;

    private String isDex = "N";

    @ApiModelProperty(value = "原始汇率")
    private String instantRateOriginal;

    @Getter
    @ApiModelProperty(value = "无 gas 情况下最小的存币范围")
    private String noGasDepositMin;

    @Getter
    @ApiModelProperty(value = "无 gas 情况下最大的存币范围")
    private String noGasDepositMax;

    @ApiModelProperty(value = "是否支持FrontCallData模式")
    private boolean isSupportFrontCallData;

    @ApiModelProperty(value = "兑回误差")
    private String difference;


    public boolean isSupportFrontCallData() {
        return isSupportFrontCallData;
    }

    public void setSupportFrontCallData(boolean supportFrontCallData) {
        isSupportFrontCallData = supportFrontCallData;
    }

    public void setNoGasDepositMin(String noGasDepositMin) {
        this.noGasDepositMin = noGasDepositMin;
    }

    public void setNoGasDepositMax(String noGasDepositMax) {
        this.noGasDepositMax = noGasDepositMax;
    }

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
                ", estimatedTime='" + estimatedTime + '\'' +
                ", isSupportNoGas=" + isSupportNoGas +
                ", isSupport=" + isSupport +
                ", isDex='" + isDex + '\'' +
                ", instantRateOriginal='" + instantRateOriginal + '\'' +
                ", noGasDepositMin='" + noGasDepositMin + '\'' +
                ", noGasDepositMax='" + noGasDepositMax + '\'' +
                '}';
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

    public String getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(String estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public boolean isSupportNoGas() {
        return isSupportNoGas;
    }

    public void setSupportNoGas(boolean supportNoGas) {
        isSupportNoGas = supportNoGas;
    }

    public String getIsDex() {
        return isDex;
    }

    public void setIsDex(String isDex) {
        this.isDex = isDex;
    }

    public boolean getIsSupport() {
        return isSupport;
    }

    public void setIsSupport(boolean isSupport) {
        this.isSupport = isSupport;
    }

    public String getInstantRateOriginal() {
        return instantRateOriginal;
    }

    public void setInstantRateOriginal(String instantRateOriginal) {
        this.instantRateOriginal = instantRateOriginal;
    }

    public String getDifference() {
        return difference;
    }

    public void setDifference(String difference) {
        this.difference = difference;
    }
}
