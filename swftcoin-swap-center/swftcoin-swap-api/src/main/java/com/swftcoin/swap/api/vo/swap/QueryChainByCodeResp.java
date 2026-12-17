package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;

public class QueryChainByCodeResp implements Serializable {


    @ApiModelProperty(value = "货币编码")
    private String coin;
    @ApiModelProperty(value = "网络列表")
    private List<QueryChainByCodeVO> chains;



    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
    }

    public List getChains() {
        return chains;
    }

    public void setChains(List chain) {
        this.chains = chain;
    }

    @Override
    public String toString() {
        return "QueryChainByCodeResp{" +
                "coin='" + coin + '\'' +
                ", chains=" + chains +
                '}';
    }
}
