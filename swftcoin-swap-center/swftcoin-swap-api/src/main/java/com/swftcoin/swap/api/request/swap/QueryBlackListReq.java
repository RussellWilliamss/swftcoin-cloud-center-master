package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

public class QueryBlackListReq extends BaseReqModel {
    @ApiModelProperty(value = "IP或设备号", required = true)
    private String content;
    @ApiModelProperty(value = "来源类型", required = false)
    private String type;
    @ApiModelProperty(value = "是否可用", required = false)
    private String isIntercept;
    @ApiModelProperty(value = "币种", required = false)
    private String coinCode;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIsIntercept() {
        return isIntercept;
    }

    public void setIsIntercept(String isIntercept) {
        this.isIntercept = isIntercept;
    }

    public QueryBlackListReq(String content, String type, String isIntercept, String coinCode) {
        this.content = content;
        this.type = type;
        this.isIntercept = isIntercept;
        this.coinCode = coinCode;
    }

    public QueryBlackListReq() {
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }
}
