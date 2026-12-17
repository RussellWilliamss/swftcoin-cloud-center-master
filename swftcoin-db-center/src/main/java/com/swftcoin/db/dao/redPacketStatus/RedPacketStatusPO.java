package com.swftcoin.db.dao.redPacketStatus;

import java.util.Date;

public class RedPacketStatusPO {
    private Long id;

    private String userNo;

    private String coinCode;

    private String packetId;

    private String packetType;

    private String totalAmt;

    private String totalNum;

    private String leftAmt;

    private String leftNum;

    private String remark;

    private String status;

    private Date createTime;

    private Date updateTime;

    private String titleCn;

    private String titleEn;

    private String ownerName;

    private String isShare;

    private String packetMethod;

    private String totalChainFee;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public String getPacketId() {
        return packetId;
    }

    public void setPacketId(String packetId) {
        this.packetId = packetId == null ? null : packetId.trim();
    }

    public String getPacketType() {
        return packetType;
    }

    public void setPacketType(String packetType) {
        this.packetType = packetType == null ? null : packetType.trim();
    }

    public String getTotalAmt() {
        return totalAmt;
    }

    public void setTotalAmt(String totalAmt) {
        this.totalAmt = totalAmt == null ? null : totalAmt.trim();
    }

    public String getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(String totalNum) {
        this.totalNum = totalNum == null ? null : totalNum.trim();
    }

    public String getLeftAmt() {
        return leftAmt;
    }

    public void setLeftAmt(String leftAmt) {
        this.leftAmt = leftAmt == null ? null : leftAmt.trim();
    }

    public String getLeftNum() {
        return leftNum;
    }

    public void setLeftNum(String leftNum) {
        this.leftNum = leftNum == null ? null : leftNum.trim();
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

    public String getTitleCn() {
        return titleCn;
    }

    public void setTitleCn(String titleCn) {
        this.titleCn = titleCn == null ? null : titleCn.trim();
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn == null ? null : titleEn.trim();
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName == null ? null : ownerName.trim();
    }

    public String getIsShare() {
        return isShare;
    }

    public void setIsShare(String isShare) {
        this.isShare = isShare == null ? null : isShare.trim();
    }

    public String getPacketMethod() {
        return packetMethod;
    }

    public void setPacketMethod(String packetMethod) {
        this.packetMethod = packetMethod == null ? null : packetMethod.trim();
    }

    public String getTotalChainFee() {
        return totalChainFee;
    }

    public void setTotalChainFee(String totalChainFee) {
        this.totalChainFee = totalChainFee == null ? null : totalChainFee.trim();
    }



    public RedPacketStatusPO(String userNo, String coinCode, String packetId, String packetType, String totalAmt, String totalNum,
                                 String leftAmt, String leftNum, String remark, String status,String titleCn,String titleEn) {
        this.userNo = userNo;
        this.coinCode = coinCode;
        this.packetId = packetId;
        this.packetType = packetType;
        this.totalAmt = totalAmt;
        this.totalNum = totalNum;
        this.leftAmt = leftAmt;
        this.leftNum = leftNum;
        this.remark = remark;
        this.status = status;
        this.titleCn = titleCn;
        this.titleEn = titleEn;
    }

    public RedPacketStatusPO() {
    }
}