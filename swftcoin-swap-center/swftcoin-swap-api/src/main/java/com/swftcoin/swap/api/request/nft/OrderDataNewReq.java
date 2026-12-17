package com.swftcoin.swap.api.request.nft;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class OrderDataNewReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "getCollection返回的slug", required = true)
    @NotBlank(message = "必填参数为空")
    private String slug;

    @Override
    public String toString() {
        return "OrderDataNewReq{" +
                "slug='" + slug + '\'' +
                '}';
    }

    public @NotBlank(message = "必填参数为空") String getSlug() {
        return slug;
    }

    public void setSlug(@NotBlank(message = "必填参数为空") String slug) {
        this.slug = slug;
    }
}
