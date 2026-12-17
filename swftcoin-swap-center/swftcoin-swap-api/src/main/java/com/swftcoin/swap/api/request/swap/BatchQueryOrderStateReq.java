package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import java.util.List;

public class BatchQueryOrderStateReq extends BaseReqModel {
    @ApiModelProperty(value = "订单号", required = false)
    private List<String> orderIds;

    public List<String> getOrderIds(String configValue) {

        if (orderIds == null || orderIds.isEmpty()) {
            return orderIds;
        }

        int count = Integer.parseInt(configValue);
        if (orderIds.size() > count){
            return orderIds.subList(0, count);
        }
        return orderIds;
    }

    public void setOrderIds(List<String> orderId) {
        this.orderIds = orderId;
    }
}
