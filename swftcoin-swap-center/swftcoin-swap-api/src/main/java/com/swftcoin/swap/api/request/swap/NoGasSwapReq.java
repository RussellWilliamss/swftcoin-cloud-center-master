package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class NoGasSwapReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    @NotBlank(message = "必填参数为空")
    private String orderId;

    @ApiModelProperty(value = "r", required = true)
//    @NotBlank(message = "必填参数为空")
    private String r;

    @ApiModelProperty(value = "s", required = true)
//    @NotBlank(message = "必填参数为空")
    private String s;

    @ApiModelProperty(value = "s", required = true)
//    @NotBlank(message = "必填参数为空")
    private String v;

    @ApiModelProperty(value = "rawTransaction", required = true)
    @NotBlank(message = "必填参数为空")
    private String rawTransaction;

    @Override
    public String toString() {
        return "NoGasSwapReq{" +
                "orderId='" + orderId + '\'' +
                ", r='" + r + '\'' +
                ", s='" + s + '\'' +
                ", v='" + v + '\'' +
                ", rawTransaction='" + rawTransaction + '\'' +
                '}';
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public String getS() {
        return s;
    }

    public void setS(String s) {
        this.s = s;
    }

    public String getV() {
        return v;
    }

    public void setV(String v) {
        this.v = v;
    }

    public String getRawTransaction() {
        return rawTransaction;
    }

    public void setRawTransaction(String rawTransaction) {
        this.rawTransaction = rawTransaction;
    }

}
