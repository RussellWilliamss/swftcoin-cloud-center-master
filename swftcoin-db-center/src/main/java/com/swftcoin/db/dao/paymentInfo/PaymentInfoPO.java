package com.swftcoin.db.dao.paymentInfo;

import java.util.Date;

public class PaymentInfoPO {
    private Integer id;

    private String userNo;

    private String coinCode;

    private String payId;

    private String payType;

    private String amount;

    private String targetUserNo;

    private Date createTime;

    private Date updateTime;

    private String delayTime;

    private Date expireTime;

    private String remark;

    private String status;

    private String sourceRequest;

    private String targetRequest;

    private String channelName;

    private String channelOrderId;

    private String channelUserNo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getPayId() {
        return payId;
    }

    public void setPayId(String payId) {
        this.payId = payId == null ? null : payId.trim();
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType == null ? null : payType.trim();
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount == null ? null : amount.trim();
    }

    public String getTargetUserNo() {
        return targetUserNo;
    }

    public void setTargetUserNo(String targetUserNo) {
        this.targetUserNo = targetUserNo == null ? null : targetUserNo.trim();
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

    public String getDelayTime() {
        return delayTime;
    }

    public void setDelayTime(String delayTime) {
        this.delayTime = delayTime == null ? null : delayTime.trim();
    }

    public Date getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Date expireTime) {
        this.expireTime = expireTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getSourceRequest() {
        return sourceRequest;
    }

    public void setSourceRequest(String sourceRequest) {
        this.sourceRequest = sourceRequest == null ? null : sourceRequest.trim();
    }

    public String getTargetRequest() {
        return targetRequest;
    }

    public void setTargetRequest(String targetRequest) {
        this.targetRequest = targetRequest == null ? null : targetRequest.trim();
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName == null ? null : channelName.trim();
    }

    public String getChannelOrderId() {
        return channelOrderId;
    }

    public void setChannelOrderId(String channelOrderId) {
        this.channelOrderId = channelOrderId == null ? null : channelOrderId.trim();
    }

    public String getChannelUserNo() {
        return channelUserNo;
    }

    public void setChannelUserNo(String channelUserNo) {
        this.channelUserNo = channelUserNo == null ? null : channelUserNo.trim();
    }
}