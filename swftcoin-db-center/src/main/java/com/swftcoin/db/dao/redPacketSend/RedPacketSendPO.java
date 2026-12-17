package com.swftcoin.db.dao.redPacketSend;

import java.util.Date;

public class RedPacketSendPO {
    private Long id;

    private String packetId;

    private String userNo;

    private String coinCode;

    private String sendAmount;

    private String sendAddress;

    private String sendTxid;

    private String equipmentNo;

    private String status;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPacketId() {
        return packetId;
    }

    public void setPacketId(String packetId) {
        this.packetId = packetId == null ? null : packetId.trim();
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

    public String getSendAmount() {
        return sendAmount;
    }

    public void setSendAmount(String sendAmount) {
        this.sendAmount = sendAmount == null ? null : sendAmount.trim();
    }

    public String getSendAddress() {
        return sendAddress;
    }

    public void setSendAddress(String sendAddress) {
        this.sendAddress = sendAddress == null ? null : sendAddress.trim();
    }

    public String getSendTxid() {
        return sendTxid;
    }

    public void setSendTxid(String sendTxid) {
        this.sendTxid = sendTxid == null ? null : sendTxid.trim();
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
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

    public RedPacketSendPO() {
    }

    public RedPacketSendPO(String packetId, String userNo, String coinCode, String sendAmount, String sendAddress,
                           String sendTxid, String equipmentNo, String status) {
        super();
        this.packetId = packetId;
        this.userNo = userNo;
        this.coinCode = coinCode;
        this.sendAmount = sendAmount;
        this.sendAddress = sendAddress;
        this.sendTxid = sendTxid;
        this.equipmentNo = equipmentNo;
        this.status = status;
    }

}