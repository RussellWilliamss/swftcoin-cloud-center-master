package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;

public class QueryWalletAddressReq extends BaseReqModel {


    @ApiModelProperty(value = "uuid")
    @NotEmpty(message = "必填字段为空")
    private String uuid;


    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override
    public String toString() {
        return "QueryWalletAddressReq{" +
                "uuid='" + uuid + '\'' +
                '}';
    }
}
