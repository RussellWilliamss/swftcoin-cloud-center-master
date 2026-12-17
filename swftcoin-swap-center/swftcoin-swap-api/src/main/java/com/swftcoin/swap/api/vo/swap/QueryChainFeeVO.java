package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QueryChainFeeVO implements Serializable {

    @ApiModelProperty(value = "币种简称")
    private String coinCode;
    @ApiModelProperty(value = "跨链手续费")
    private String chainFee;

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getChainFee() {
        return chainFee;
    }

    public void setChainFee(String chainFee) {
        this.chainFee = chainFee;
    }

    @Override
    public String toString() {
        return "QueryChainFeeVO{" +
                "coinCode='" + coinCode + '\'' +
                ", chainFee='" + chainFee + '\'' +
                '}';
    }
}
