package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QueryCoinListByTypeVO implements Serializable {


    @ApiModelProperty(value = "货币全称")
    private String coinAllCode;

    @ApiModelProperty(value = "货币编码")
    private String coinCode;

    @ApiModelProperty(value = "货币名称")
    private String coinName;
    @ApiModelProperty(value = "所属主网")
    private String mainNetwork;
    @ApiModelProperty(value = "代币合约")
    private String contact = "";
    @ApiModelProperty(value = "币种精度")
    private Integer coinDecimal;

    @ApiModelProperty(value = "图片url")
    private String coinImageUrl;

    @ApiModelProperty(value = "不支持的币种")
    private String noSupportCoin = "";

    @ApiModelProperty(value = "是否支持高级兑换")
    private String isSupportAdvanced;

    @ApiModelProperty(value = "唯一标识")
    private String coinId;
    @ApiModelProperty(value = "是否支持memo")
    private String isSupportMemo;

    @ApiModelProperty(value = "币种余额")
    private String balance = "0";

    @ApiModelProperty(value = "币种版本，用于增量更新币种图片")
    private Integer coinVersion;

    @ApiModelProperty(value = "折合usdt价格")
    private String convertUsdtBalance = "0";

    // 是否支持一键兑换
    private String isAvailable;

    @ApiModelProperty(value = "币种展示名称")
    private String coinCodeShow;

    public String getCoinAllCode() {
        return coinAllCode;
    }

    public void setCoinAllCode(String coinAllCode) {
        this.coinAllCode = coinAllCode;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getCoinName() {
        return coinName;
    }

    public void setCoinName(String coinName) {
        this.coinName = coinName;
    }

    public String getMainNetwork() {
        return mainNetwork;
    }

    public String getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(String isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact == null ? "" : contact;
    }

    public Integer getCoinDecimal() {
        return coinDecimal;
    }

    public void setCoinDecimal(Integer coinDecimal) {
        this.coinDecimal = coinDecimal;
    }

    public String getCoinImageUrl() {
        return coinImageUrl;
    }

    public void setCoinImageUrl(String coinImageUrl) {
        this.coinImageUrl = coinImageUrl;
    }

    public String getNoSupportCoin() {
        return noSupportCoin;
    }

    public void setNoSupportCoin(String noSupportCoin) {
        this.noSupportCoin = noSupportCoin;
    }

    public String getIsSupportAdvanced() {
        return isSupportAdvanced;
    }

    public void setIsSupportAdvanced(String isSupportAdvanced) {
        this.isSupportAdvanced = isSupportAdvanced;
    }

    public String getCoinId() {
        return coinId;
    }

    public void setCoinId(String coinId) {
        this.coinId = coinId;
    }

    public String getIsSupportMemo() {
        return isSupportMemo;
    }

    public void setIsSupportMemo(String isSupportMemo) {
        this.isSupportMemo = isSupportMemo;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public Integer getCoinVersion() {
        return coinVersion;
    }

    public void setCoinVersion(Integer coinVersion) {
        this.coinVersion = coinVersion;
    }

    public String getConvertUsdtBalance() {
        return convertUsdtBalance;
    }

    public void setConvertUsdtBalance(String convertUsdtBalance) {
        this.convertUsdtBalance = convertUsdtBalance;
    }

    public String getCoinCodeShow() {
        return coinCodeShow;
    }

    public void setCoinCodeShow(String coinCodeShow) {
        this.coinCodeShow = coinCodeShow;
    }

    @Override
    public String toString() {
        return "QueryCoinListByTypeVO{" +
                "coinAllCode='" + coinAllCode + '\'' +
                ", coinCode='" + coinCode + '\'' +
                ", coinName='" + coinName + '\'' +
                ", mainNetwork='" + mainNetwork + '\'' +
                ", contact='" + contact + '\'' +
                ", coinDecimal=" + coinDecimal +
                ", coinImageUrl='" + coinImageUrl + '\'' +
                ", noSupportCoin='" + noSupportCoin + '\'' +
                ", isSupportAdvanced='" + isSupportAdvanced + '\'' +
                ", coinId='" + coinId + '\'' +
                ", isSupportMemo='" + isSupportMemo + '\'' +
                ", balance='" + balance + '\'' +
                ", coinVersion=" + coinVersion +
                ", convertUsdtBalance='" + convertUsdtBalance + '\'' +
                ", isAvailable='" + isAvailable + '\'' +
                ", coinCodeShow=" + coinCodeShow +
                '}';
    }
}
