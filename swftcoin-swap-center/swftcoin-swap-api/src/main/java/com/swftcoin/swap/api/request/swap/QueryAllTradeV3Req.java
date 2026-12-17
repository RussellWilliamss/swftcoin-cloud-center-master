package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

public class QueryAllTradeV3Req extends BaseReqModel {

    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "必填字段为空")
    private Integer pageNo = 1;

    @ApiModelProperty(value = "条数")
    @Max(value = 1000, message = "非法请求")
    private Integer pageSize = 10;

    // 兑换方式
    @ApiModelProperty(value = "兑换方式")
    private String changeType;

    @ApiModelProperty(value = "筛选源币种")
    private String depositCoinCode;

    @ApiModelProperty(value = "筛选目标币种")
    private String receiveCoinCode;

    @ApiModelProperty(value = "筛选开始时间")
    private String startTime;

    @ApiModelProperty(value = "筛选结束时间")
    private String endTime;

    @ApiModelProperty(value = "表示查询数据的方式")
    private String flag = "0";

    @ApiModelProperty(value = "退币地址")
    private String refundAddr;

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getChangeType() { return changeType; }

    public void setChangeType(String changeType) { this.changeType = changeType; }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    @Override
    public String toString() {
        return "QueryAllTradeV3Req{" +
                "pageNo=" + pageNo +
                ", pageSize=" + pageSize +
                ", changeType='" + changeType + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", flag='" + flag + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                '}';
    }
}
