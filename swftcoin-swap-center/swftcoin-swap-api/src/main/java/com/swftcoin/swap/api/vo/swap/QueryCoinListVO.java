package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QueryCoinListVO implements Serializable {


    @ApiModelProperty(value = "货币全称")
    private String coinAllCode;

    @ApiModelProperty(value = "货币编码")
    private String coinCode;

    @ApiModelProperty(value = "所属主网")
    private String mainNetwork;
    @ApiModelProperty(value = "代币合约")
    private String contact ;
    @ApiModelProperty(value = "币种精度")
    private Integer coinDecimal;

    @ApiModelProperty(value = "不支持的币种")
    private String noSupportCoin = "";

    @ApiModelProperty(value = "是否支持高级兑换")
    private String isSupportAdvanced;
    @ApiModelProperty(value = "是否支持memo")
    private String isSupportMemo;
    @ApiModelProperty(value = "展示的币种")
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


    public String getMainNetwork() {
        return mainNetwork;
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


    public String getIsSupportMemo() {
        return isSupportMemo;
    }

    public void setIsSupportMemo(String isSupportMemo) {
        this.isSupportMemo = isSupportMemo;
    }

    public String getCoinCodeShow() {
        return coinCodeShow;
    }

    public void setCoinCodeShow(String coinCodeShow) {
        this.coinCodeShow = coinCodeShow;
    }

    @Override
    public String toString() {
        return "QueryCoinListVO{" +
                "coinAllCode='" + coinAllCode + '\'' +
                ", coinCode='" + coinCode + '\'' +
                ", mainNetwork='" + mainNetwork + '\'' +
                ", contact='" + contact + '\'' +
                ", coinDecimal=" + coinDecimal +
                ", noSupportCoin='" + noSupportCoin + '\'' +
                ", isSupportAdvanced='" + isSupportAdvanced + '\'' +
                ", isSupportMemo='" + isSupportMemo + '\'' +
                ", coinCodeShow='" + coinCodeShow + '\'' +
                '}';
    }
}
