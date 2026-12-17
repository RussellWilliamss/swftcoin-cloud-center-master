package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class ModifyTransactionIdReq extends BaseReqModel {

    @ApiModelProperty(value = "收币地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String destinationAddr;

    @ApiModelProperty(value = "收币数量", required = true)
    @NotBlank(message = "必填字段为空")
    private String receiveCoinAmt;

    @ApiModelProperty(value = "交易 id", required = true)
    @NotBlank(message = "必填字段为空")
    private String transactionId;


    @Override
    public String toString() {
        return "ModifyTransactionIdReq{" +
                "destinationAddr='" + destinationAddr + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr;
    }
}
