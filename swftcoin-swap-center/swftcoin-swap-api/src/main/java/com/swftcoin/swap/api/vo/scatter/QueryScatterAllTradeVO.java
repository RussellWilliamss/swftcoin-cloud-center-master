package com.swftcoin.swap.api.vo.scatter;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

public class QueryScatterAllTradeVO implements Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    private String orderId;

    @ApiModelProperty(value = "存币数量", required = true)
    private String depositCoinAmt;

    @ApiModelProperty(value = "存币币种", required = true)
    private String depositCoinCode;

    @ApiModelProperty(value = "接收数量", required = true)
    private String receiveCoinAmt;

    @ApiModelProperty(value = "接收币种", required = true)
    private String receiveCoinCode;

    @ApiModelProperty(value = "手续费数量", required = true)
    private String fee;

    @ApiModelProperty(value = "订单状态,wait_exchange:等待交易;complete:兑换完成;fail:兑换失败", required = true)
    private String orderState;

    @ApiModelProperty(value = "创建时间", required = true)
    private String createTime;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getFee() {
        return fee;
    }

    public void setFee(String fee) {
        this.fee = fee;
    }

    public String getOrderState() {
        return orderState;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState;
    }


    @Override
    public String toString() {
        return "QueryScatterAllTradeVO{" +
                "orderId='" + orderId + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", fee='" + fee + '\'' +
                ", orderState='" + orderState + '\'' +
                ", createTime=" + createTime +
                '}';
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
