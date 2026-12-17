package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class QueryLabelReq  extends BaseReqModel {

    @ApiModelProperty(value = "地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "QueryLabelReq{" +
                "address='" + address + '\'' +
                '}';
    }
}
