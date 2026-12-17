package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;

public class QueryChainFeeReq  implements Serializable, SwftSwapReq {

    @ApiModelProperty(value = "币种", required = false)
    private String coinCode;


    @Override
    public String toString() {
        return "QueryChainFeeReq{" +
                "coinCode='" + coinCode + '\'' +
                '}';
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }
}
