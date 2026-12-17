package com.swftcoin.swap.api.request.path;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

public class ModifyOrderTxIdReq extends BaseReqModel {

    @ApiModelProperty(value = "订单号", required = true)
    @NotEmpty(message = "必填字段为空")
    private String orderId;

    @ApiModelProperty(value = "用户地址", required = true)
    @NotEmpty(message = "必填字段为空")
    private String userAddress;

    @ApiModelProperty(value = "退币地址", required = true)
    @NotEmpty(message = "必填字段为空")
    private String refundAddress;

    @ApiModelProperty(value = "设备号", required = true)
    @NotEmpty(message = "必填字段为空")
    private String equipmentNo;

    @ApiModelProperty(value = "交易哈希", required = true)
    @NotEmpty(message = "必填字段为空")
    private String depositTxid;


    public String getOrderId() {
        return orderId;
    }

    @Override
    public String toString() {
        return "ModifyOrderTxIdReq{" +
                "orderId='" + orderId + '\'' +
                ", userAddress='" + userAddress + '\'' +
                ", refundAddress='" + refundAddress + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", depositTxid='" + depositTxid + '\'' +
                '}';
    }

    public String getRefundAddress() {
        return refundAddress;
    }

    public void setRefundAddress(String refundAddress) {
        this.refundAddress = refundAddress;
    }

    @Override
    public String getEquipmentNo() {
        return equipmentNo;
    }

    @Override
    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public String getDepositTxid() {
        return depositTxid;
    }

    public void setDepositTxid(String depositTxid) {
        this.depositTxid = depositTxid;
    }
}
