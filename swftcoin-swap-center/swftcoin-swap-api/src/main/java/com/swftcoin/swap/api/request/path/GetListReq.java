package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;

public class GetListReq extends BaseReqModel {

    @ApiModelProperty(value = "类型:平台/主题", required = true)
    @NotBlank(message = "必填字段为空")
    private String type;

    @ApiModelProperty(value = "页数", required = true)
    private Integer page = 1;

    @ApiModelProperty(value = "关键字", required = true)
    private String keywords;

    @ApiModelProperty(value = "条数", required = true)
    @Max(value = 100, message = "非法请求")
    private Integer pageSize = 50;

    @NotBlank(message = "必填字段为空")
    private String keyId;

    @ApiModelProperty(value = "价格排序", required = true)
    private String priceOrder = "asc";

    @ApiModelProperty(value = "是否可以购买", required = true)
    private String buyNow ;

    @ApiModelProperty(value = "主网", required = true)
    private String chain ;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getKeyId() {
        return keyId;
    }

    @Override
    public String toString() {
        return "GetListReq{" +
                "type='" + type + '\'' +
                ", page=" + page +
                ", keywords='" + keywords + '\'' +
                ", pageSize=" + pageSize +
                ", keyId='" + keyId + '\'' +
                ", priceOrder='" + priceOrder + '\'' +
                ", buyNow='" + buyNow + '\'' +
                ", chain='" + chain + '\'' +
                '}';
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public void setKeyId(String keyId) {
        this.keyId = keyId;
    }

    public String getPriceOrder() {
        return priceOrder;
    }

    public void setPriceOrder(String priceOrder) {
        this.priceOrder = priceOrder;
    }

    public String getBuyNow() {
        return buyNow;
    }

    public void setBuyNow(String buyNow) {
        this.buyNow = buyNow;
    }

    public String getChain() {
        return chain;
    }

    public void setChain(String chain) {
        this.chain = chain;
    }
}
