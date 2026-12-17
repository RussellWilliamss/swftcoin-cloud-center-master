package com.swftcoin.swap.api.vo.scatter;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class PlaceOrderVO implements Serializable {

    @ApiModelProperty(value = "批次号,可能包含多笔订单", required = true)
    private String batchNo;

    public PlaceOrderVO(String batchNo) {
        this.batchNo = batchNo;
    }

    @Override
    public String toString() {
        return "PlaceNftOrderVO{" +
                "batchNo='" + batchNo + '\'' +
                '}';
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
