package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class QueryBlackListInfoReq extends BaseReqModel {
    @ApiModelProperty(value = "来源类型", required = false)
    private String type;
    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "必填字段为空")
    private Integer pageNum = 1;
    @ApiModelProperty(value = "单页最大数")
    @Max(value = 100, message = "非法请求")
    private Integer pageSize = 100;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum( Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    public String toString() {
        return "QueryBlackListInfoReq{" +
                "type='" + type + '\'' +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                '}';
    }
}
