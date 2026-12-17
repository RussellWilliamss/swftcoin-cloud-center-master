package com.swftcoin.swap.api.petty;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class PettyCoinRateReq extends BaseReqModel {

    @ApiModelProperty(value = "存入币种合约", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromCoinContact;

    @ApiModelProperty(value = "目标币种合约", required = true)
    @NotBlank(message = "必填字段为空")
    private String toCoinContact;

    @ApiModelProperty(value = "存入币种网络", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromCoinNetwork;

    @ApiModelProperty(value = "目标币种网络", required = true)
    @NotBlank(message = "必填字段为空")
    private String toCoinNetwork;

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private String depositCoinAmt;

    @ApiModelProperty(value = "渠道", required = true)
    private String source;

    public String getFromCoinContact() {
        return fromCoinContact;
    }

    public void setFromCoinContact(String fromCoinContact) {
        this.fromCoinContact = fromCoinContact;
    }

    public String getToCoinContact() {
        return toCoinContact;
    }

    public void setToCoinContact(String toCoinContact) {
        this.toCoinContact = toCoinContact;
    }

    public String getFromCoinNetwork() {
        return fromCoinNetwork;
    }

    public void setFromCoinNetwork( String fromCoinNetwork) {
        this.fromCoinNetwork = fromCoinNetwork;
    }

    public  String getToCoinNetwork() {
        return toCoinNetwork;
    }

    public void setToCoinNetwork( String toCoinNetwork) {
        this.toCoinNetwork = toCoinNetwork;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
