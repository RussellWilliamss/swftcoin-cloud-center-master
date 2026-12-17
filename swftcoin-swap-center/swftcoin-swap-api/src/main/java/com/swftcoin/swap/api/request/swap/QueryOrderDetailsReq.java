package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class QueryOrderDetailsReq extends BaseReqModel {
//    @ApiModelProperty(value = "页码")
//    @Min(value = 1, message = "必填字段为空")
//    private Integer pageNum = 1;
//
//    @ApiModelProperty(value = "单页最大数")
//    @Max(value = 10, message = "非法请求")
//    private Integer pageSize = 10;
//
//    @ApiModelProperty(value = "地址")
//    private String sign;
//
//    @ApiModelProperty(value = "订单来源")
//    private String source;

    @ApiModelProperty(value = "加密入参")
    private String paramKey;



    public String getParamKey() {
        return paramKey;
    }

    public void setParamKey(String paramKey) {
        this.paramKey = paramKey;
    }

    @Override
    public String toString() {
        return "QueryOrderDetailsReq{" +
                "paramKey='" + paramKey + '\'' +
                '}';
    }
}
