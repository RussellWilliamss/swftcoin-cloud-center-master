package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Map;

public class QueryBaseInfo2VO implements Serializable {

    // 即时汇率
    private String instantRate;
    // 最低存储额
    private String depositMin;
    // 最高存储额
    private String depositMax;
    // 手续费
    private String minerFee;
    // 收币的手续费用
    private String receiveCoinFee;
    //存入币uniswapType返回类型  Y是 N否
    private String uniswapFromCoin;
    //接收币uniswapType返回类型  Y是 N否
    private String uniswapToCoin;
    // 兑换费率
    private String depositCoinFeeRate;
    // 旷工费
    private String chainFee;
    // 燃烧率
    private String burnRate = "0";

    private String swftcFeeRate;

    private String difference;

    private Map<String, String> coinFeeRate;

    @ApiModelProperty(value = "是否支持免 gas兑换")
    private boolean isSupportNoGas;

    @ApiModelProperty(value = "是否支持兑换")
    private boolean isSupport;

    @ApiModelProperty(value = "是否支持FrontCallData模式")
    private boolean isSupportFrontCallData;

    public boolean isSupportFrontCallData() {
        return isSupportFrontCallData;
    }

    public void setSupportFrontCallData(boolean supportFrontCallData) {
        isSupportFrontCallData = supportFrontCallData;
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

    public String getUniswapFromCoin() {
        return uniswapFromCoin;
    }

    public void setUniswapFromCoin(String uniswapFromCoin) {
        this.uniswapFromCoin = uniswapFromCoin;
    }

    public String getUniswapToCoin() {
        return uniswapToCoin;
    }

    public void setUniswapToCoin(String uniswapToCoin) {
        this.uniswapToCoin = uniswapToCoin;
    }

    private String fromPriceRmb; // 价格
    private String fromPriceUsd;   // 价格
    private String toPriceRmb; // 价格
    private String toPriceUsd;   // 价格
    private String fromPercentage; // 涨幅
    private String toPercentage; // 涨幅

    public String getFromPriceRmb() {
        return fromPriceRmb;
    }
    public void setFromPriceRmb(String fromPriceRmb) {
        this.fromPriceRmb = fromPriceRmb;
    }
    public String getFromPriceUsd() {
        return fromPriceUsd;
    }
    public void setFromPriceUsd(String fromPriceUsd) {
        this.fromPriceUsd = fromPriceUsd;
    }
    public String getToPriceRmb() {
        return toPriceRmb;
    }
    public void setToPriceRmb(String toPriceRmb) {
        this.toPriceRmb = toPriceRmb;
    }
    public String getToPriceUsd() {
        return toPriceUsd;
    }
    public void setToPriceUsd(String toPriceUsd) {
        this.toPriceUsd = toPriceUsd;
    }
    public String getFromPercentage() {
        return fromPercentage;
    }
    public void setFromPercentage(String fromPercentage) {
        this.fromPercentage = fromPercentage;
    }
    public String getToPercentage() {
        return toPercentage;
    }
    public void setToPercentage(String toPercentage) {
        this.toPercentage = toPercentage;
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

    public String getSwftcFeeRate() {
        return swftcFeeRate;
    }

    public void setSwftcFeeRate(String swftcFeeRate) {
        this.swftcFeeRate = swftcFeeRate;
    }

    public Map<String, String> getCoinFeeRate() {
        return coinFeeRate;
    }

    public void setCoinFeeRate(Map<String, String> coinFeeRate) {
        this.coinFeeRate = coinFeeRate;
    }

    @Override
    public String toString() {
        return "QueryBaseInfo2VO{" +
                "instantRate='" + instantRate + '\'' +
                ", depositMin='" + depositMin + '\'' +
                ", depositMax='" + depositMax + '\'' +
                ", minerFee='" + minerFee + '\'' +
                ", receiveCoinFee='" + receiveCoinFee + '\'' +
                ", uniswapFromCoin='" + uniswapFromCoin + '\'' +
                ", uniswapToCoin='" + uniswapToCoin + '\'' +
                ", depositCoinFeeRate='" + depositCoinFeeRate + '\'' +
                ", chainFee='" + chainFee + '\'' +
                ", burnRate='" + burnRate + '\'' +
                ", swftcFeeRate='" + swftcFeeRate + '\'' +
                ", coinFeeRate=" + coinFeeRate +
                ", isSupportNoGas=" + isSupportNoGas +
                ", isSupport=" + isSupport +
                ", isSupportFrontCallData=" + isSupportFrontCallData +
                ", fromPriceRmb='" + fromPriceRmb + '\'' +
                ", fromPriceUsd='" + fromPriceUsd + '\'' +
                ", toPriceRmb='" + toPriceRmb + '\'' +
                ", toPriceUsd='" + toPriceUsd + '\'' +
                ", fromPercentage='" + fromPercentage + '\'' +
                ", toPercentage='" + toPercentage + '\'' +
                '}';
    }

    public boolean isSupportNoGas() {
        return isSupportNoGas;
    }

    public void setSupportNoGas(boolean supportNoGas) {
        isSupportNoGas = supportNoGas;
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

    // 获取 收币的手续费用
    public String getReceiveCoinFee() {
        return this.receiveCoinFee;
    }

    // 设置 收币的手续费用
    public void setReceiveCoinFee(String receiveCoinFee) {
        this.receiveCoinFee = receiveCoinFee;
    }

    public String getBurnRate() {
        return burnRate;
    }

    public void setBurnRate(String burnRate) {
        this.burnRate = burnRate;
    }

    public boolean getIsSupport() {
        return isSupport;
    }

    public void setIsSupport(boolean isSupport) {
        this.isSupport = isSupport;
    }

    public String getDifference() {
        return difference;
    }

    public void setDifference(String difference) {
        this.difference = difference;
    }
}
