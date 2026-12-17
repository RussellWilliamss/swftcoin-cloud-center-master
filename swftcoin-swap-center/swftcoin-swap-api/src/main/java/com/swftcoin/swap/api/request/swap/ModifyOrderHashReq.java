package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class ModifyOrderHashReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    @NotBlank(message = "必填参数为空")
    private String orderId;

    @ApiModelProperty(value = "hash", required = true)
    @NotBlank(message = "必填参数为空")
    private String hash;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    @Override
    public String toString() {
        return "ModifyOrderHashReq{" +
                "orderId='" + orderId + '\'' +
                ", hash='" + hash + '\'' +
                '}';
    }
}
