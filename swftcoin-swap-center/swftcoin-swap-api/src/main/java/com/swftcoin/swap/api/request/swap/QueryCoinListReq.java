package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

/**
 * 查询币种清单入参-widget
 * message = "必填字段为空" 内容必须存在 ResponseErrorCodeEnum里面,否则会返回 900:当前访问人数过多，请稍后重试
 * @see com.swftcoin.swap.common.constant.ResponseErrorCodeEnum
 * 目的是根据内容找到对应的响应码
 */
public class QueryCoinListReq extends BaseReqModel {


    @ApiModelProperty(value = "是否查询可以进行高级兑换的币种", required = false)
    private String supportType;

    @ApiModelProperty(value = "币种主网", required = false)
    private String mainNetwork;

    @ApiModelProperty(value = "币种", required = false)
    private String coinCode ;

    @ApiModelProperty(value = "币种类型", required = false)
    private String coinType;

    private Boolean available;

    public String getMainNetwork() {
        return mainNetwork;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork;
    }

    public String getSupportType() {
        return supportType;
    }

    public void setSupportType(String supportType) {
        this.supportType = supportType;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getCoinType() {
        return coinType;
    }

    public void setCoinType(String coinType) {
        this.coinType = coinType;
    }

    @Override
    public String toString() {
        return "QueryCoinListReq{" +
                "supportType='" + supportType + '\'' +
                ", mainNetwork='" + mainNetwork + '\'' +
                ", coinCode='" + coinCode + '\'' +
                ", coinType='" + coinType + '\'' +
                ", available=" + available +
                '}';
    }

    public Boolean getAvailable() {
        return available == null || available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
