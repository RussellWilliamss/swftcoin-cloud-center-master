package com.swftcoin.swap.api.request.nft;

import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

public class QuoteReq implements SwftSwapReq, Serializable {

    @ApiModelProperty(value = "orderDataNew 返回的 address", required = true)
    @NotBlank(message = "必填参数为空")
    private String contractAddress;

    @ApiModelProperty(value = "orderDataNew返回的 tokenId", required = true)
    @NotBlank(message = "必填参数为空")
    private String tokenId;

    @ApiModelProperty(value = "存币", required = true)
    @NotBlank(message = "必填参数为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "买/卖, 默认是买", required = true)
    private String side = "buy";


    @Override
    public String toString() {
        return "QuoteReq{" +
                "contractAddress='" + contractAddress + '\'' +
                ", tokenId='" + tokenId + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", side='" + side + '\'' +
                '}';
    }

    public String getSide() {
        return side;
    }

    public void setSide(String side) {
        this.side = side;
    }

    public @NotBlank(message = "必填参数为空") String getContractAddress() {
        return contractAddress;
    }

    public void setContractAddress(@NotBlank(message = "必填参数为空") String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public @NotBlank(message = "必填参数为空") String getTokenId() {
        return tokenId;
    }

    public void setTokenId(@NotBlank(message = "必填参数为空") String tokenId) {
        this.tokenId = tokenId;
    }

    public @NotBlank(message = "必填参数为空") String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(@NotBlank(message = "必填参数为空") String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }
}
