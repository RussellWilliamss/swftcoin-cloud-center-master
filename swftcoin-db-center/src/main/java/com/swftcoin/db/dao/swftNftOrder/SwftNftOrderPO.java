package com.swftcoin.db.dao.swftNftOrder;

import java.util.Date;

public class SwftNftOrderPO {
    private Long id;

    private String depositCoinCode;

    private String receiveCoinCode;

    private String orderSide;

    private String depositAmt;

    private String nftName;

    private String nftLogoUrl;

    private String receiveAmt;

    private String baseCoinAmt;

    private Date createTime;

    private Date updateTime;

    private String baseCoinCode;

    private String platformId;

    private String platformAddr;

    private String mainnet;

    private String orderId;

    private String tokenId;

    private String orderStatus;

    private String equipmentNo;

    private String sourcetype;

    private String sourceflag;

    private String depositHash;

    private String transactionHash;

    private String remark;

    private String relationOrderId;

    private String nftId;

    private String userCoinCode;

    private String ip;

    private String port;

    private String userAddr;

    private String exchangeHash;
    private String approveHash;
    private String feeRate;
    private String feeAmt;
    private String chainAmt;
    private String mainCoinCode;
    private String refundAmt;
    private String refundAddr;
    private String nftIndex;
    private String dex;
    private String toFeeAmt;
    private String profit;
    private String nftPlatform;
    private String supportAnyV2;

    @Override
    public String toString() {
        return "SwftNftOrderPO{" +
                "id=" + id +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", orderSide='" + orderSide + '\'' +
                ", depositAmt='" + depositAmt + '\'' +
                ", nftName='" + nftName + '\'' +
                ", nftLogoUrl='" + nftLogoUrl + '\'' +
                ", receiveAmt='" + receiveAmt + '\'' +
                ", baseCoinAmt='" + baseCoinAmt + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", baseCoinCode='" + baseCoinCode + '\'' +
                ", platformId='" + platformId + '\'' +
                ", platformAddr='" + platformAddr + '\'' +
                ", mainnet='" + mainnet + '\'' +
                ", orderId='" + orderId + '\'' +
                ", tokenId='" + tokenId + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourcetype='" + sourcetype + '\'' +
                ", sourceflag='" + sourceflag + '\'' +
                ", depositHash='" + depositHash + '\'' +
                ", transactionHash='" + transactionHash + '\'' +
                ", remark='" + remark + '\'' +
                ", relationOrderId='" + relationOrderId + '\'' +
                ", nftId='" + nftId + '\'' +
                ", userCoinCode='" + userCoinCode + '\'' +
                ", ip='" + ip + '\'' +
                ", port='" + port + '\'' +
                ", userAddr='" + userAddr + '\'' +
                ", exchangeHash='" + exchangeHash + '\'' +
                ", approveHash='" + approveHash + '\'' +
                ", feeRate='" + feeRate + '\'' +
                ", feeAmt='" + feeAmt + '\'' +
                ", chainAmt='" + chainAmt + '\'' +
                ", mainCoinCode='" + mainCoinCode + '\'' +
                ", refundAmt='" + refundAmt + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", nftIndex='" + nftIndex + '\'' +
                ", dex='" + dex + '\'' +
                ", toFeeAmt='" + toFeeAmt + '\'' +
                ", profit='" + profit + '\'' +
                ", nftPlatform='" + nftPlatform + '\'' +
                ", supportAnyV2=" + supportAnyV2 +
                '}';
    }

    public String getNftPlatform() {
        return nftPlatform;
    }

    public void setNftPlatform(String nftPlatform) {
        this.nftPlatform = nftPlatform;
    }

    public String getSupportAnyV2() {
        return supportAnyV2;
    }

    public void setSupportAnyV2(String supportAnyV2) {
        this.supportAnyV2 = supportAnyV2;
    }

    public String getToFeeAmt() {
        return toFeeAmt;
    }

    public void setToFeeAmt(String toFeeAmt) {
        this.toFeeAmt = toFeeAmt;
    }

    public String getProfit() {
        return profit;
    }

    public void setProfit(String profit) {
        this.profit = profit;
    }

    public String getApproveHash() {
        return approveHash;
    }

    public String getRefundAmt() {
        return refundAmt;
    }

    public void setRefundAmt(String refundAmt) {
        this.refundAmt = refundAmt;
    }

    public void setApproveHash(String approveHash) {
        this.approveHash = approveHash;
    }

    public String getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(String feeRate) {
        this.feeRate = feeRate;
    }

    public String getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(String feeAmt) {
        this.feeAmt = feeAmt;
    }

    public String getChainAmt() {
        return chainAmt;
    }

    public void setChainAmt(String chainAmt) {
        this.chainAmt = chainAmt;
    }

    public String getMainCoinCode() {
        return mainCoinCode;
    }

    public void setMainCoinCode(String mainCoinCode) {
        this.mainCoinCode = mainCoinCode;
    }

    public String getExchangeHash() {
        return exchangeHash;
    }

    public void setExchangeHash(String exchangeHash) {
        this.exchangeHash = exchangeHash;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode == null ? null : depositCoinCode.trim();
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode == null ? null : receiveCoinCode.trim();
    }

    public String getBaseCoinAmt() {
        return baseCoinAmt;
    }

    public void setBaseCoinAmt(String baseCoinAmt) {
        this.baseCoinAmt = baseCoinAmt;
    }

    public String getOrderSide() {
        return orderSide;
    }

    public void setOrderSide(String orderSide) {
        this.orderSide = orderSide == null ? null : orderSide.trim();
    }

    public String getDepositAmt() {
        return depositAmt;
    }

    public void setDepositAmt(String depositAmt) {
        this.depositAmt = depositAmt == null ? null : depositAmt.trim();
    }

    public String getReceiveAmt() {
        return receiveAmt;
    }

    public void setReceiveAmt(String receiveAmt) {
        this.receiveAmt = receiveAmt == null ? null : receiveAmt.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getBaseCoinCode() {
        return baseCoinCode;
    }

    public void setBaseCoinCode(String baseCoinCode) {
        this.baseCoinCode = baseCoinCode == null ? null : baseCoinCode.trim();
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId == null ? null : platformId.trim();
    }

    public String getPlatformAddr() {
        return platformAddr;
    }

    public void setPlatformAddr(String platformAddr) {
        this.platformAddr = platformAddr == null ? null : platformAddr.trim();
    }

    public String getMainnet() {
        return mainnet;
    }

    public void setMainnet(String mainnet) {
        this.mainnet = mainnet == null ? null : mainnet.trim();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getTokenId() {
        return tokenId;
    }

    public void setTokenId(String tokenId) {
        this.tokenId = tokenId == null ? null : tokenId.trim();
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getDex() {
        return dex;
    }

    public void setDex(String dex) {
        this.dex = dex;
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus == null ? null : orderStatus.trim();
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getSourcetype() {
        return sourcetype;
    }

    public void setSourcetype(String sourcetype) {
        this.sourcetype = sourcetype == null ? null : sourcetype.trim();
    }

    public String getSourceflag() {
        return sourceflag;
    }

    public void setSourceflag(String sourceflag) {
        this.sourceflag = sourceflag == null ? null : sourceflag.trim();
    }

    public String getDepositHash() {
        return depositHash;
    }

    public void setDepositHash(String depositHash) {
        this.depositHash = depositHash == null ? null : depositHash.trim();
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

    public String getTransactionHash() {
        return transactionHash;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash == null ? null : transactionHash.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getRelationOrderId() {
        return relationOrderId;
    }

    public void setRelationOrderId(String relationOrderId) {
        this.relationOrderId = relationOrderId == null ? null : relationOrderId.trim();
    }

    public String getNftId() {
        return nftId;
    }

    public void setNftId(String nftId) {
        this.nftId = nftId == null ? null : nftId.trim();
    }

    public String getUserCoinCode() {
        return userCoinCode;
    }

    public void setUserCoinCode(String userCoinCode) {
        this.userCoinCode = userCoinCode == null ? null : userCoinCode.trim();
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port == null ? null : port.trim();
    }

    public String getUserAddr() {
        return userAddr;
    }

    public void setUserAddr(String userAddr) {
        this.userAddr = userAddr == null ? null : userAddr.trim();
    }

    public String getNftIndex() {
        return nftIndex;
    }

    public void setNftIndex(String nftIndex) {
        this.nftIndex = nftIndex;
    }
}