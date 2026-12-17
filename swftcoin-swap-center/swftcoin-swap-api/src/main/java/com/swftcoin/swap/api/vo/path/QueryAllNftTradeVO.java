package com.swftcoin.swap.api.vo.path;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

public class QueryAllNftTradeVO implements Serializable {

    @ApiModelProperty(value = "复用地址", required = true)
    private String platformAddr;

    @ApiModelProperty(value = "买nft:用户自定义币 /卖nft: nftId", required = true)
    private String depositCoinCode;

    @ApiModelProperty(value = "买nft:用户自定义币存币数量 /卖nft: 卖nft数量", required = true)
    private String depositCoinAmt;

    @ApiModelProperty(value = "设备号", required = true)
    private String equipmentNo;

    @ApiModelProperty(value = "订单状态", required = true)
    private String orderStatus;

    @ApiModelProperty(value = "退币金额", required = true)
    private String refundCoinAmt;

    @ApiModelProperty(value = "创建时间", required = true)
    private String createTime;

    @ApiModelProperty(value = "nftName", required = true)
    private String nftName;

    @ApiModelProperty(value = "nftLgoUrl", required = true)
    private String nftLogoUrl;

    @ApiModelProperty(value = "交易 id", required = true)
    private String transactionHash;

    @ApiModelProperty(value = "买nft:nftId /卖nft: 用户自定义币", required = true)
    private String receiveCoinCode;

    @ApiModelProperty(value = "买nft:nft数量 /卖nft: 用户自定义币币种数量", required = true)
    private String receiveCoinAmt;

    @ApiModelProperty(value = "0:卖;1:买", required = true)
    private String orderSide;

    @ApiModelProperty(value = "用户地址", required = true)
    private String userAddr;

    @ApiModelProperty(value = "退币地址", required = true)
    private String refundAddr;

    @ApiModelProperty(value = "isNft", required = true)
    private String isNft = "Y";

    @ApiModelProperty(value = "router", required = true)
    private String router = "NFT";

    @ApiModelProperty(value = "orderId", required = true)
    private String orderId;

    public String getPlatformAddr() {
        return platformAddr;
    }

    public String getIsNft() {
        return isNft;
    }

    public void setIsNft(String isNft) {
        this.isNft = isNft;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getRouter() {
        return router;
    }

    public void setRouter(String router) {
        this.router = router;
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }

    public String getOrderSide() {
        return orderSide;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getNftName() {
        return nftName;
    }

    public void setNftName(String nftName) {
        this.nftName = nftName;
    }

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt;
    }

    public String getNftLogoUrl() {
        return nftLogoUrl;
    }

    public void setNftLogoUrl(String nftLogoUrl) {
        this.nftLogoUrl = nftLogoUrl;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
    }

    public String getUserAddr() {
        return userAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr;
    }

    @Override
    public String toString() {
        return "QueryAllNftTradeVO{" +
                "platformAddr='" + platformAddr + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", refundCoinAmt='" + refundCoinAmt + '\'' +
                ", createTime='" + createTime + '\'' +
                ", nftName='" + nftName + '\'' +
                ", nftLogoUrl='" + nftLogoUrl + '\'' +
                ", transactionHash='" + transactionHash + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", isNft='" + isNft + '\'' +
                ", router='" + router + '\'' +
                ", orderId='" + orderId + '\'' +
                '}';
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }
}
