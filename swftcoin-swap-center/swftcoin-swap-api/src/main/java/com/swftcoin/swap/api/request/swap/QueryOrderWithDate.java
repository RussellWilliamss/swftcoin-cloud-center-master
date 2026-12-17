package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class QueryOrderWithDate extends BaseReqModel {

    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "必填字段为空")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "页码")
    @Max(value = 200, message = "非法请求")
    private Integer pageSize = 200;

}
