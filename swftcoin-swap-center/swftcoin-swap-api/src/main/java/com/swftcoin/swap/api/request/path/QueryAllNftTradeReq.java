package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class QueryAllNftTradeReq extends BaseReqModel {

    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "非法请求")
    private Integer pageNo = 1;

    @ApiModelProperty(value = "条数")
    @Max(value = 1000, message = "非法请求")
    private Integer pageSize = 10;

    @ApiModelProperty(value = "0:卖/1:买,不传默认查所有")
    private String orderSide ;


    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getOrderSide() {
        return orderSide;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
    }

    @Override
    public String toString() {
        return "QueryAllNftTradeReq{" +
                "pageNo=" + pageNo +
                ", pageSize=" + pageSize +
                ", orderSide='" + orderSide + '\'' +
                '}';
    }
}
