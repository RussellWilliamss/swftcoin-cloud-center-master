package com.swftcoin.swap.api.vo.path;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QuoteVO implements Serializable {

    @ApiModelProperty(value = "买:基本币数量/卖:nft数量")
    private String fromTokenAmount;
    @ApiModelProperty(value = "买:基本户精度/卖:nft精度")
    private String fromTokenDecimal;

    @ApiModelProperty(value = "买:nft数量/卖:基本币数量")
    private String toTokenAmount;
    @ApiModelProperty(value = "买:nft精度/卖:基本币精度")
    private String toTokenDecimal;
    private String dex;
    private JSONArray path;
    private String fee;
    private String feeToken;
    @ApiModelProperty(value = "图片")
    private String logoUrl;
    private JSONObject paymentInfo;
    private Boolean buyWithOrigin;
    private JSONObject txInfo;

    @ApiModelProperty(value = "用户需要存币数量")
    private String userCoinAmt;
    @ApiModelProperty(value = "用户需要存币数量")
    private String userCoinCode;

    @ApiModelProperty(value = "基本币")
    private String baseCoinCode;

    @ApiModelProperty(value = "平台 id")
    private String platformId;

    @ApiModelProperty(value = "手续费")
    private String feeAmt;

    @ApiModelProperty(value = "矿工费")
    private String chainFeeAmt;

    @ApiModelProperty(value = "滑点")
    private String slippage;

    public String getFromTokenAmount() {
        return fromTokenAmount;
    }

    public void setFromTokenAmount(String fromTokenAmount) {
        this.fromTokenAmount = fromTokenAmount;
    }

    public String getFromTokenDecimal() {
        return fromTokenDecimal;
    }

    public void setFromTokenDecimal(String fromTokenDecimal) {
        this.fromTokenDecimal = fromTokenDecimal;
    }

    public String getToTokenAmount() {
        return toTokenAmount;
    }

    public void setToTokenAmount(String toTokenAmount) {
        this.toTokenAmount = toTokenAmount;
    }

    public String getToTokenDecimal() {
        return toTokenDecimal;
    }

    public void setToTokenDecimal(String toTokenDecimal) {
        this.toTokenDecimal = toTokenDecimal;
    }

    public String getDex() {
        return dex;
    }

    public String getBaseCoinCode() {
        return baseCoinCode;
    }

    public void setBaseCoinCode(String baseCoinCode) {
        this.baseCoinCode = baseCoinCode;
    }

    public void setDex(String dex) {
        this.dex = dex;
    }

    public String getUserCoinCode() {
        return userCoinCode;
    }

    public void setUserCoinCode(String userCoinCode) {
        this.userCoinCode = userCoinCode;
    }

    public JSONArray getPath() {
        return path;
    }

    public void setPath(JSONArray path) {
        this.path = path;
    }

    public String getFee() {
        return fee;
    }

    public void setFee(String fee) {
        this.fee = fee;
    }

    public String getFeeToken() {
        return feeToken;
    }

    public void setFeeToken(String feeToken) {
        this.feeToken = feeToken;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public JSONObject getPaymentInfo() {
        return paymentInfo;
    }

    public void setPaymentInfo(JSONObject paymentInfo) {
        this.paymentInfo = paymentInfo;
    }

    public Boolean getBuyWithOrigin() {
        return buyWithOrigin;
    }

    public void setBuyWithOrigin(Boolean buyWithOrigin) {
        this.buyWithOrigin = buyWithOrigin;
    }

    public String getUserCoinAmt() {
        return userCoinAmt;
    }

    public void setUserCoinAmt(String userCoinAmt) {
        this.userCoinAmt = userCoinAmt;
    }

    public JSONObject getTxInfo() {
        return txInfo;
    }


    public void setTxInfo(JSONObject txInfo) {
        this.txInfo = txInfo;
    }

    @Override
    public String toString() {
        return "QuoteVO{" +
                "fromTokenAmount='" + fromTokenAmount + '\'' +
                ", fromTokenDecimal='" + fromTokenDecimal + '\'' +
                ", toTokenAmount='" + toTokenAmount + '\'' +
                ", toTokenDecimal='" + toTokenDecimal + '\'' +
                ", dex='" + dex + '\'' +
                ", path=" + path +
                ", fee='" + fee + '\'' +
                ", feeToken='" + feeToken + '\'' +
                ", logoUrl='" + logoUrl + '\'' +
                ", paymentInfo=" + paymentInfo +
                ", buyWithOrigin=" + buyWithOrigin +
                ", txInfo=" + txInfo +
                ", userCoinAmt='" + userCoinAmt + '\'' +
                ", userCoinCode='" + userCoinCode + '\'' +
                ", baseCoinCode='" + baseCoinCode + '\'' +
                ", platformId='" + platformId + '\'' +
                '}';
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(String feeAmt) {
        this.feeAmt = feeAmt;
    }

    public String getChainFeeAmt() {
        return chainFeeAmt;
    }

    public void setChainFeeAmt(String chainFeeAmt) {
        this.chainFeeAmt = chainFeeAmt;
    }

    public String getSlippage() {
        return slippage;
    }

    public void setSlippage(String slippage) {
        this.slippage = slippage;
    }
}
