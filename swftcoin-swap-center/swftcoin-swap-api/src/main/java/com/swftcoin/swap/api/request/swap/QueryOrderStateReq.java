package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

public class QueryOrderStateReq extends BaseReqModel {

    @ApiModelProperty(value = "订单号", required = false)
    @NotEmpty(message = "必填字段为空")
    private String orderId;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
