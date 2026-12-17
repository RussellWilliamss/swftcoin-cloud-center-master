package com.swftcoin.swap.api.vo.path;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

public class QueryNftOrderStateVO implements Serializable {

    @ApiModelProperty(value = "复用地址", required = true)
    private String platformAddr;

    @ApiModelProperty(value = "订单号", required = true)
    private String orderId;

    @ApiModelProperty(value = "买nft:用户自定义币 /卖nft: nftId", required = true)
    private String depositCoinCode;

    @ApiModelProperty(value = "收币地址", required = true)
    private String destinationAddr;

    @ApiModelProperty(value = "退币地址", required = true)
    private String refundAddr;

    @ApiModelProperty(value = "买nft:用户自定义币存币数量 /卖nft: 卖nft数量", required = true)
    private String depositCoinAmt;

    @ApiModelProperty(value = "nftId", required = true)
    private String nftId;

    @ApiModelProperty(value = "isNft", required = true)
    private String isNft;

    @ApiModelProperty(value = "退币hash", required = true)
    private String refundDepositTxid;

    @ApiModelProperty(value = "退币hash 浏览器", required = true)
    private String refundHashExplore;

    @ApiModelProperty(value = "nft名称", required = true)
    private String nftName;

    @ApiModelProperty(value = "nft logo", required = true)
    private String nftLogoUrl;

    @ApiModelProperty(value = "设备号", required = true)
    private String equipmentNo;

    @ApiModelProperty(value = "退币金额", required = true)
    private String refundCoinAmt;

    @ApiModelProperty(value = "交易 id", required = true)
    private String transactionHash;

    @ApiModelProperty(value = "买nft:nftId /卖nft: 用户自定义币", required = true)
    private String receiveCoinCode;

    @ApiModelProperty(value = "router", required = true)
    private String router = "NFT";

    @ApiModelProperty(value = "买nft:nft数量 /卖nft: 用户自定义币币种数量", required = true)
    private String receiveCoinAmt;

    @ApiModelProperty(value = "0:卖;1:买", required = true)
    private String orderSide;

    @ApiModelProperty(value = "用户地址", required = true)
    private String userAddr;

    @ApiModelProperty(value = "存币 hash", required = true)
    private String depositTxid;

    @ApiModelProperty(value = "创建时间", required = true)
    private String createTime;

    @ApiModelProperty(value = "发币 hash", required = true)
    private String transactionId;

    @ApiModelProperty(value = "存币hash浏览器 url", required = true)
    private String depositHashExplore;
    @ApiModelProperty(value = "发币hash浏览器 url", required = true)
    private String receiveHashExplore;

    @ApiModelProperty(value = "订单状态", required = true)
    private String orderStatus;

    public String getPlatformAddr() {
        return platformAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public String getIsNft() {
        return isNft;
    }

    public String getRefundDepositTxid() {
        return refundDepositTxid;
    }

    public void setRefundDepositTxid(String refundDepositTxid) {
        this.refundDepositTxid = refundDepositTxid;
    }

    public String getRefundHashExplore() {
        return refundHashExplore;
    }

    public String getRouter() {
        return router;
    }

    public void setRouter(String router) {
        this.router = router;
    }

    @Override
    public String toString() {
        return "QueryNftOrderStateVO{" +
                "platformAddr='" + platformAddr + '\'' +
                ", orderId='" + orderId + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", nftId='" + nftId + '\'' +
                ", isNft='" + isNft + '\'' +
                ", refundDepositTxid='" + refundDepositTxid + '\'' +
                ", refundHashExplore='" + refundHashExplore + '\'' +
                ", nftName='" + nftName + '\'' +
                ", nftLogoUrl='" + nftLogoUrl + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", refundCoinAmt='" + refundCoinAmt + '\'' +
                ", transactionHash='" + transactionHash + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", router='" + router + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", depositTxid='" + depositTxid + '\'' +
                ", createTime='" + createTime + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", depositHashExplore='" + depositHashExplore + '\'' +
                ", receiveHashExplore='" + receiveHashExplore + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                '}';
    }

    public void setRefundHashExplore(String refundHashExplore) {
        this.refundHashExplore = refundHashExplore;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setIsNft(String isNft) {
        this.isNft = isNft;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public String getNftId() {
        return nftId;
    }

    public void setNftId(String nftId) {
        this.nftId = nftId;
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

    public String getRefundCoinAmt() {
        return refundCoinAmt;
    }

    public void setRefundCoinAmt(String refundCoinAmt) {
        this.refundCoinAmt = refundCoinAmt;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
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

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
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

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
    }

    public String getUserAddr() {
        return userAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getDepositHashExplore() {
        return depositHashExplore;
    }

    public void setDepositHashExplore(String depositHashExplore) {
        this.depositHashExplore = depositHashExplore;
    }

    public String getReceiveHashExplore() {
        return receiveHashExplore;
    }

    public void setReceiveHashExplore(String receiveHashExplore) {
        this.receiveHashExplore = receiveHashExplore;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr;
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }
}
