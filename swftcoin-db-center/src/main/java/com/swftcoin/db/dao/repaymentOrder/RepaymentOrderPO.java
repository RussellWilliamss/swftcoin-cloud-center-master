package com.swftcoin.db.dao.repaymentOrder;

import java.util.Date;

public class RepaymentOrderPO {
    private Integer id;

    private String userNo;

    private String orderId;

    private String repaymentCoinCode;

    private String repaymentAmount;

    private String orderStatus;

    private Date createTime;

    private Date updateTime;

    private String ip;

    private String equipmentNo;

    private String remark;

    public RepaymentOrderPO(String userNo, String orderId, String repaymentCoinCode, String repaymentAmount, String orderStatus, Date createTime, Date updateTime, String ip, String equipmentNo, String remark) {
        this.userNo = userNo;
        this.orderId = orderId;
        this.repaymentCoinCode = repaymentCoinCode;
        this.repaymentAmount = repaymentAmount;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.ip = ip;
        this.equipmentNo = equipmentNo;
        this.remark = remark;
        this.orderStatus = orderStatus;
    }

    public RepaymentOrderPO() {
    }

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

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId == null ? null : orderId.trim();
    }

    public String getRepaymentCoinCode() {
        return repaymentCoinCode;
    }

    public void setRepaymentCoinCode(String repaymentCoinCode) {
        this.repaymentCoinCode = repaymentCoinCode == null ? null : repaymentCoinCode.trim();
    }

    public String getRepaymentAmount() {
        return repaymentAmount;
    }

    public void setRepaymentAmount(String repaymentAmount) {
        this.repaymentAmount = repaymentAmount == null ? null : repaymentAmount.trim();
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus == null ? null : orderStatus.trim();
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

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip == null ? null : ip.trim();
    }

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }
}