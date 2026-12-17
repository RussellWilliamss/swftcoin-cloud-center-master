package com.swftcoin.swap.api.request.staking;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class RepairOrderAddr {

    @ApiModelProperty(value = "存币hash", required = true)
    @NotBlank(message = "必填字段为空")
    private String hash;

    @ApiModelProperty(value = "币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String coinCode;

    @ApiModelProperty(value = "质押天数", required = true)
    @NotBlank(message = "必填字段为空")
    private String redemptionDays;

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getRedemptionDays() {
        return redemptionDays;
    }

    public void setRedemptionDays(String redemptionDays) {
        this.redemptionDays = redemptionDays;
    }
}
