package com.swftcoin.swap.api.request.scatter;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

public class QueryScatterOrderStateReq extends BaseReqModel {

    @ApiModelProperty(value = "批次订单号", required = true)
    @NotEmpty(message = "必填字段为空")
    private String batchNo;

    @Override
    public String toString() {
        return "QueryScatterOrderStateReq{" +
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
