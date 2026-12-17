package com.swftcoin.swap.api.vo.path;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;


public class PlaceNftOrderVO implements Serializable {

    @ApiModelProperty(value = "订单号", required = true)
    private String orderId;

    @ApiModelProperty(value = "复用地址", required = true)
    private String platformAddr;

    @ApiModelProperty(value = "基本币", required = true)
    private String baseCoinCode;

    @ApiModelProperty(value = "基本币主网", required = true)
    private String baseCoinCodeChain;

    @ApiModelProperty(value = "买nft:用户自定义币 /卖nft: nftId", required = true)
    private String depositCoinCode;

    @ApiModelProperty(value = "买nft:用户自定义币存币数量 /卖nft: 卖nft数量", required = true)
    private String depositCoinAmt;

    @ApiModelProperty(value = "设备号", required = true)
    private String equipmentNo;

    @ApiModelProperty(value = "订单状态", required = true)
    private String orderStatus;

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

    @ApiModelProperty(value = "router", required = true)
    private String router;

    @ApiModelProperty(value = "交易参数,卖 nft 使用", required = true)
    private JSONObject txInfo;

    @ApiModelProperty(value = "router", required = true)
    private String destinationAddr;

    @ApiModelProperty(value = "isNft", required = true)
    private String isNft;

    @ApiModelProperty(value = "nftId", required = true)
    private String nftId;

    @ApiModelProperty(value = "nftLogoUrl", required = true)
    private String nftLogoUrl;

    @ApiModelProperty(value = "nftName", required = true)
    private String nftName;

    @ApiModelProperty(value = "nftName", required = true)
    private String swapInfo;

    @ApiModelProperty(value = "dex名称", required = true)
    private String dex;

    public String getSwapInfo() {
        return swapInfo;
    }

    public void setSwapInfo(String swapInfo) {
        this.swapInfo = swapInfo;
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

    public String getIsNft() {
        return isNft;
    }

    public void setIsNft(String isNft) {
        this.isNft = isNft;
    }

    public String getNftId() {
        return nftId;
    }

    public void setNftId(String nftId) {
        this.nftId = nftId;
    }

    public String getNftLogoUrl() {
        return nftLogoUrl;
    }

    public void setNftLogoUrl(String nftLogoUrl) {
        this.nftLogoUrl = nftLogoUrl;
    }

    public String getNftName() {
        return nftName;
    }

    public void setNftName(String nftName) {
        this.nftName = nftName;
    }

    public String getPlatformAddr() {
        return platformAddr;
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public String getRouter() {
        return router;
    }

    public void setRouter(String router) {
        this.router = router;
    }

    public JSONObject getTxInfo() {
        return txInfo;
    }

    public void setTxInfo(JSONObject txInfo) {
        this.txInfo = txInfo;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getUserAddr() {
        return userAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public String getOrderSide() {
        return orderSide;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide;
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

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }

    public String getDex() {
        return dex;
    }

    public void setDex(String dex) {
        this.dex = dex;
    }

    @Override
    public String toString() {
        return "PlaceNftOrderVO{" +
                "orderId='" + orderId + '\'' +
                ", platformAddr='" + platformAddr + '\'' +
                ", baseCoinCode='" + baseCoinCode + '\'' +
                ", baseCoinCodeChain='" + baseCoinCodeChain + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", router='" + router + '\'' +
                ", txInfo=" + txInfo +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", isNft='" + isNft + '\'' +
                ", nftId='" + nftId + '\'' +
                ", nftLogoUrl='" + nftLogoUrl + '\'' +
                ", nftName='" + nftName + '\'' +
                ", swapInfo='" + swapInfo + '\'' +
                ", dex='" + dex + '\'' +
                '}';
    }

    public String getBaseCoinCode() {
        return baseCoinCode;
    }

    public void setBaseCoinCode(String baseCoinCode) {
        this.baseCoinCode = baseCoinCode;
    }

    public String getBaseCoinCodeChain() {
        return baseCoinCodeChain;
    }

    public void setBaseCoinCodeChain(String baseCoinCodeChain) {
        this.baseCoinCodeChain = baseCoinCodeChain;
    }
}
