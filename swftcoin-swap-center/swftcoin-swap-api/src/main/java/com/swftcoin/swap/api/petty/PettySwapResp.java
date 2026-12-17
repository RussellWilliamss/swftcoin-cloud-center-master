package com.swftcoin.swap.api.petty;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class PettySwapResp  {

    private String contractAddress;
    private String data;
    private String value;

    public String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "PettySwapResp{" +
                "contractAddress='" + contractAddress + '\'' +
                ", data='" + data + '\'' +
                ", value='" + value + '\'' +
                '}';
    }
}
