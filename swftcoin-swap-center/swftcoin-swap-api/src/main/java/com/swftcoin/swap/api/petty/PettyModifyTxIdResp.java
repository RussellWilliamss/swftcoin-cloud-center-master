package com.swftcoin.swap.api.petty;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class PettyModifyTxIdResp  {

    private String orderId;

    private String result = "success";

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "PettyModifyTxIdResp{" +
                "orderId='" + orderId + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}
