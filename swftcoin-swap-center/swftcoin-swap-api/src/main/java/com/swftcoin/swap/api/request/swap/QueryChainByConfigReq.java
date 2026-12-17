package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

public class QueryChainByConfigReq extends BaseReqModel {

    @ApiModelProperty(value = "来源", required = false)
    private String source = "widget";

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
