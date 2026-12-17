package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class PlaceNftOrderReq extends BaseReqModel {

    @ApiModelProperty(value = "买nft:用户自定义币种;卖 nft: nft 合约地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "买nft:nftId;卖nft: 用户自定义币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String receiveCoinCode;

    @ApiModelProperty(value = "0--卖 1--买", required = true)
    @NotBlank(message = "必填字段为空")
    private String orderSide;

    @ApiModelProperty(value = "用户收nft地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String userAddr;

    @ApiModelProperty(value = "卖 nft 时候使用: tokenId", required = true)
    private String tokenId;

    @ApiModelProperty(value = "卖 nft 时候使用: nft 名称", required = true)
    private String nftName;

    @ApiModelProperty(value = "卖 nft 时候使用: nft 图片", required = true)
    private String nftLogoUrl;

    @ApiModelProperty(value = "卖 nft 时候使用: 平台id", required = true)
    private String platformId;

    @ApiModelProperty(value = "卖 nft 时候使用: nft主网", required = true)
    private String fromTokenChain;

    @ApiModelProperty(value = "卖 nft 时候使用: 基本币的合约地址", required = true)
    private String paymentContract;

    @ApiModelProperty(value = "退币地址:用户钱包地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String refundAddr;

    @ApiModelProperty(value = "nft链")
    private String nftMainnet;

    @ApiModelProperty(value = "nft的index")
    private String nftIndex;


    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getFromTokenChain() {
        return fromTokenChain;
    }

    public void setFromTokenChain(String fromTokenChain) {
        this.fromTokenChain = fromTokenChain;
    }

    public String getPaymentContract() {
        return paymentContract;
    }

    public void setPaymentContract(String paymentContract) {
        this.paymentContract = paymentContract;
    }

    public String getTokenId() {
        return tokenId;
    }

    public String getNftName() {
        return nftName;
    }

    public void setNftName(String nftName) {
        this.nftName = nftName;
    }

    public String getNftLogoUrl() {
        return nftLogoUrl;
    }

    public void setNftLogoUrl(String nftLogoUrl) {
        this.nftLogoUrl = nftLogoUrl;
    }

    public void setTokenId(String tokenId) {
        this.tokenId = tokenId;
    }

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


    public String getOrderSide() {
        return orderSide;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
    }

    public String getUserAddr() {
        return userAddr;
    }

    @Override
    public String toString() {
        return "PlaceNftOrderReq{" +
                "depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", tokenId='" + tokenId + '\'' +
                ", nftName='" + nftName + '\'' +
                ", nftLogoUrl='" + nftLogoUrl + '\'' +
                ", platformId='" + platformId + '\'' +
                ", fromTokenChain='" + fromTokenChain + '\'' +
                ", paymentContract='" + paymentContract + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                '}';
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr;
    }

    public String getNftMainnet() {
        return nftMainnet;
    }

    public void setNftMainnet(String nftMainnet) {
        this.nftMainnet = nftMainnet;
    }

    public String getNftIndex() {
        return nftIndex;
    }

    public void setNftIndex(String nftIndex) {
        this.nftIndex = nftIndex;
    }
}
