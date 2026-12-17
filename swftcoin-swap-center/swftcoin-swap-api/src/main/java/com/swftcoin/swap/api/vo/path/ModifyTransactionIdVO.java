package com.swftcoin.swap.api.vo.path;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class ModifyTransactionIdVO implements Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    private String orderId;

    public ModifyTransactionIdVO() {
    }

    @Override
    public String toString() {
        return "ModifyTransactionIdVO{" +
                "orderId='" + orderId + '\'' +
                '}';
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public ModifyTransactionIdVO(String orderId) {
        this.orderId = orderId;
    }
}
