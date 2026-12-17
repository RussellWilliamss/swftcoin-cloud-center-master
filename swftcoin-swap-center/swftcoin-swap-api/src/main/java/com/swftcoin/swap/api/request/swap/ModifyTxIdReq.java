package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

public class ModifyTxIdReq extends BaseReqModel {

    @ApiModelProperty(value = "订单号", required = true)
    @NotEmpty(message = "必填字段为空")
    private String orderId;

    @ApiModelProperty(value = "收币地址")
    private String targetAddress;

    @ApiModelProperty(value = "存币地址")
    private String depositAddress;

    @ApiModelProperty(value = "交易哈希", required = true)
    @NotEmpty(message = "必填字段为空")
    private String depositTxid;

    @ApiModelProperty(value = "滑点")
    private String slippage = "1";

    @Override
    public String toString() {
        return "ModifyTxIdReq{" +
                "orderId='" + orderId + '\'' +
                ", targetAddress='" + targetAddress + '\'' +
                ", depositAddress='" + depositAddress + '\'' +
                ", depositTxid='" + depositTxid + '\'' +
                ", slippage='" + slippage + '\'' +
                '}';
    }

    public String getSlippage() {
        return slippage;
    }

    public void setSlippage(String slippage) {
        this.slippage = slippage;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getTargetAddress() {
        return targetAddress;
    }

    public void setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress;
    }

    public String getDepositAddress() {
        return depositAddress;
    }

    public void setDepositAddress(String depositAddress) {
        this.depositAddress = depositAddress;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }

}
