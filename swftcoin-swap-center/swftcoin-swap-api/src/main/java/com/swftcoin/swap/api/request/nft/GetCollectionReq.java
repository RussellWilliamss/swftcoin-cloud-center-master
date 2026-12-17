package com.swftcoin.swap.api.request.nft;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class GetCollectionReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "分页", required = true)
    @NotBlank(message = "必填参数为空")
    private String limit;

    public @NotBlank(message = "必填参数为空") String getLimit() {
        return limit;
    }

    public void setLimit(@NotBlank(message = "必填参数为空") String limit) {
        this.limit = limit;
    }

    @Override
    public String toString() {
        return "GetCollectionReq{" +
                "limit='" + limit + '\'' +
                '}';
    }
}
