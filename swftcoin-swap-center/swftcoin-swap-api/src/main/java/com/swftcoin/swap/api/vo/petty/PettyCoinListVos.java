package com.swftcoin.swap.api.vo.petty;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

public class PettyCoinListVos implements Serializable {


    @ApiModelProperty(value = "货币编码")
    private String coin;
    @ApiModelProperty(value = "网络列表")
    private List<PettyCoinListVo> chains;

    public String getCoin() {
        return coin;
    }

    public void setCoin(String coin) {
        this.coin = coin;
    }

    public List<PettyCoinListVo> getChains() {
        return chains;
    }

    public void setChains(List<PettyCoinListVo> chains) {
        this.chains = chains;
    }
}
