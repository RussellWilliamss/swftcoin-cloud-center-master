package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class GetNoGasfeeReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    @NotBlank(message = "必填参数为空")
    private String orderId;


    @Override
    public String toString() {
        return "GetNoGasfeeReq{" +
                "orderId='" + orderId + '\'' +
                '}';
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
