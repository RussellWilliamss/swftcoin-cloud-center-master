package com.swftcoin.swap.api.request.path;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;

public class GetBaseInfoReq  extends BaseReqModel {

    @ApiModelProperty(value = "类型:平台/主题", required = true)
    @NotBlank(message = "必填字段为空")
    private String type;

    @ApiModelProperty(value = "关键字", required = true)
    private String keywords;


    @ApiModelProperty(value = "页数", required = true)
    private Integer page = 1;

    @ApiModelProperty(value = "条数", required = true)
    @Max(value = 100, message = "非法请求")
    private Integer pageSize = 10;

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "GetBaseInfoReq{" +
                "type='" + type + '\'' +
                ", keywords='" + keywords + '\'' +
                ", page=" + page +
                ", pageSize=" + pageSize +
                '}';
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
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




}
