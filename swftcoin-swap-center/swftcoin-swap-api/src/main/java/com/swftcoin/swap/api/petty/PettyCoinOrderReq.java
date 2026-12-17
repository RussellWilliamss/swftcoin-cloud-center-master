package com.swftcoin.swap.api.petty;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class PettyCoinOrderReq extends BaseReqModel {

    @ApiModelProperty(value = "用户地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromAddress;
    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "非法请求")
    private Integer pageNo = 1;
    @ApiModelProperty(value = "单页最大数")
    @Max(value = 100, message = "非法请求")
    private Integer pageSize = 100;

    public String getFromAddress() {
        return fromAddress;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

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
}
