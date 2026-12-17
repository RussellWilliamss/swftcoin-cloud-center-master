package com.swftcoin.swap.api.vo.swap;

import io.swagger.annotations.ApiModelProperty;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

public class SwapVO extends AccountExchangeVO {


    @ApiModelProperty(value = "normal/callDex/frontCallData")
    private String orderModel;


    public static SwapVO build(AccountExchangeVO advancedSwap, String orderModel) {
        SwapVO vo = new SwapVO();
        BeanUtils.copyProperties(advancedSwap, vo);
        vo.setOrderModel(orderModel);
        return vo;
    }


    public String getOrderModel() {
        return orderModel;
    }

    @Override
    public String toString() {
        return "SwapVO{" +
                "orderModel='" + orderModel + '\'' +
                '}';
    }


    public void setOrderModel(String orderModel) {
        this.orderModel = orderModel;
    }

}
