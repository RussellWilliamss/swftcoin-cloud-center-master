package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class GetOwnedAssetsReq extends BaseReqModel {

    @ApiModelProperty(value = "地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String owner;

    private Integer pageSize = 50;

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
