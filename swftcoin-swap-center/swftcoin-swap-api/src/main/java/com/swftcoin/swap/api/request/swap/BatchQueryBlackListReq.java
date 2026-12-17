package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public class BatchQueryBlackListReq extends BaseReqModel {
    @ApiModelProperty(value = "IP或设备号", required = true)
    private List<String> content;

    public List<String> getContent() {
        return content;
    }

    public void setContent(List<String> content) {
        this.content = content;
    }

    public BatchQueryBlackListReq(List<String> content) {
        this.content = content;
    }

    public BatchQueryBlackListReq() {
    }
}
