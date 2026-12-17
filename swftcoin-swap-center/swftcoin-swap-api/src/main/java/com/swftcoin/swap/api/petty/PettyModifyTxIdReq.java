package com.swftcoin.swap.api.petty;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class PettyModifyTxIdReq  {

    @ApiModelProperty(value = "存币币种合约", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromCoinContact;

    @ApiModelProperty(value = "接收币币种合约", required = true)
    @NotBlank(message = "必填字段为空")
    private String toCoinContact;

    @ApiModelProperty(value = "原币网络", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromCoinNetwork;

    @ApiModelProperty(value = "目标币网络", required = true)
    @NotBlank(message = "必填字段为空")
    private String toCoinNetwork;

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private String fromCoinAmt;

    @ApiModelProperty(value = "接收币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "接收币金额不合法", value = 0)
    private String toCoinAmt;

    @ApiModelProperty(value = "收币地址", required = true)
    @NotBlank(message = "目标地址不合法")
    private String toAddress;

    @ApiModelProperty(value = "退币地址", required = true)
    @NotBlank(message = "退款地址不合法")
    private String fromAddress;

    @ApiModelProperty(value = "滑点", required = true)
    private String model = "1";

    @ApiModelProperty(value = "hash", required = true)
    private String hash ;

    @ApiModelProperty(value = "渠道", required = true)
    private String source ;

    @Override
    public String toString() {
        return "PettyModifyTxIdReq{" +
                "fromCoinContact='" + fromCoinContact + '\'' +
                ", toCoinContact='" + toCoinContact + '\'' +
                ", fromCoinNetwork='" + fromCoinNetwork + '\'' +
                ", toCoinNetwork='" + toCoinNetwork + '\'' +
                ", fromCoinAmt='" + fromCoinAmt + '\'' +
                ", toCoinAmt='" + toCoinAmt + '\'' +
                ", toAddress='" + toAddress + '\'' +
                ", fromAddress='" + fromAddress + '\'' +
                ", model='" + model + '\'' +
                ", hash='" + hash + '\'' +
                ", source='" + source + '\'' +
                '}';
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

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

    public void setFromCoinNetwork(String fromCoinNetwork) {
        this.fromCoinNetwork = fromCoinNetwork;
    }

    public String getToCoinNetwork() {
        return toCoinNetwork;
    }

    public void setToCoinNetwork(String toCoinNetwork) {
        this.toCoinNetwork = toCoinNetwork;
    }

    public String getFromCoinAmt() {
        return fromCoinAmt;
    }

    public void setFromCoinAmt(String fromCoinAmt) {
        this.fromCoinAmt = fromCoinAmt;
    }

    public String getToCoinAmt() {
        return toCoinAmt;
    }

    public void setToCoinAmt(String toCoinAmt) {
        this.toCoinAmt = toCoinAmt;
    }

    public String getToAddress() {
        return toAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public String getFromAddress() {
        return fromAddress;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

}
