package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class QuoteReq extends BaseReqModel {

    @ApiModelProperty(value = "列表接口中NFT的ID", required = true)
    private String nftId;

    @ApiModelProperty(value = "0--卖 1--买", required = true)
    @NotBlank(message = "必填字段为空")
    private String orderSide;

    @ApiModelProperty(value = "用户的钱包地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String fromAddress;

    @ApiModelProperty(value = "币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String coinCode;

    @ApiModelProperty(value = "tokenId", required = true)
    private String tokenId;

    @ApiModelProperty(value = "平台id", required = true)
    private String platformId;

    @ApiModelProperty(value = "nft 合约", required = true)
    private String fromTokenAddress;

    @ApiModelProperty(value = "nft主网", required = true)
    private String fromTokenChain;

    @ApiModelProperty(value = "卖nft: 接收币的合约地址", required = true)
    private String paymentContract;

    @ApiModelProperty(value = "nft的index", required = true)
    private String nftIndex;

    @ApiModelProperty(value = "nft的主链")
    private String nftMainnet;

    public String getNftId() {
        return nftId;
    }

    public void setNftId(String nftId) {
        this.nftId = nftId;
    }

    public String getTokenId() {
        return tokenId;
    }

    public void setTokenId(String tokenId) {
        this.tokenId = tokenId;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    @Override
    public String toString() {
        return "QuoteReq{" +
                "nftId='" + nftId + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", fromAddress='" + fromAddress + '\'' +
                ", coinCode='" + coinCode + '\'' +
                ", tokenId='" + tokenId + '\'' +
                ", platformId='" + platformId + '\'' +
                ", fromTokenAddress='" + fromTokenAddress + '\'' +
                ", fromTokenChain='" + fromTokenChain + '\'' +
                ", paymentContract='" + paymentContract + '\'' +
                '}';
    }

    public String getPaymentContract() {
        return paymentContract;
    }

    public void setPaymentContract(String paymentContract) {
        this.paymentContract = paymentContract;
    }

    public String getFromTokenAddress() {
        return fromTokenAddress;
    }

    public void setFromTokenAddress(String fromTokenAddress) {
        this.fromTokenAddress = fromTokenAddress;
    }

    public String getFromTokenChain() {
        return fromTokenChain;
    }

    public void setFromTokenChain(String fromTokenChain) {
        this.fromTokenChain = fromTokenChain;
    }

    public String getOrderSide() {
        return orderSide;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
    }


    public String getFromAddress() {
        return fromAddress;
    }


    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public void setFromAddress(String fromAddress) {
        this.fromAddress = fromAddress;
    }

    public String getNftIndex() {
        return nftIndex;
    }

    public void setNftIndex(String nftIndex) {
        this.nftIndex = nftIndex;
    }

    public String getNftMainnet() {
        return nftMainnet;
    }

    public void setNftMainnet(String nftMainnet) {
        this.nftMainnet = nftMainnet;
    }
}
