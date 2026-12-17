package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class QueryAllTradeReq extends BaseReqModel {

    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "必填字段为空")
    private Integer pageNo = 1;

    @ApiModelProperty(value = "条数")
    @Max(value = 200, message = "非法请求")
    private Integer pageSize = 10;

    @ApiModelProperty(value = "兑换方式")
    private String changeType;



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

    public String getChangeType() { return changeType; }

    public void setChangeType(String changeType) { this.changeType = changeType; }

    @Override
    public String toString() {
        return "QueryAllTradeReq{" +
                "pageNo=" + pageNo +
                ", pageSize=" + pageSize +
                ", changeType='" + changeType + '\'' +
                '}';
    }
}
