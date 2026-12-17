package com.swftcoin.swap.api.request.scatter;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlaceOrderReq extends BaseReqModel {


    @ApiModelProperty(value = "用户名", required = true)
    @NotBlank(message = "必填字段为空")
    private String userNo;

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "必填字段为空")
    private String equipmentNo;

    @ApiModelProperty(value = "请求来源设备(IOS,Android,h5)", required = true)
    @NotBlank(message = "必填字段为空")
    private String sourceType;

    @ApiModelProperty(value = "用户唯一的登录标识sessionId, 安卓/ios", required = true)
    private String sessionUuid;

    @ApiModelProperty(value = "用户下单信息", required = true)
    @Size(min = 1, message = "必填字段为空")
    private List<OrderInfo> orderInfoList;



    public static class OrderInfo {
        @ApiModelProperty(value = "存币数量", required = true)
        @NotBlank(message = "必填字段为空")
        private String depositCoinAmt;

        @ApiModelProperty(value = "存币币种", required = true)
        @NotBlank(message = "必填字段为空")
        private String depositCoinCode;

        @Override
        public String toString() {
            return "OrderInfo{" +
                    "depositCoinAmt='" + depositCoinAmt + '\'' +
                    ", depositCoinCode='" + depositCoinCode + '\'' +
                    '}';
        }

        public OrderInfo() {
        }

        public String getDepositCoinAmt() {
            return depositCoinAmt;
        }

        public void setDepositCoinAmt(String depositCoinAmt) {
            this.depositCoinAmt = depositCoinAmt;
        }

        public String getDepositCoinCode() {
            return depositCoinCode;
        }

        public void setDepositCoinCode(String depositCoinCode) {
            this.depositCoinCode = depositCoinCode;
        }
    }

    @Override
    public String getUserNo() {
        return userNo;
    }

    @Override
    public void setUserNo(String userNo) {
        super.setUserNo(userNo);
        this.userNo = userNo;
    }

    @Override
    public String getEquipmentNo() {
        return equipmentNo;
    }

    @Override
    public void setEquipmentNo(String equipmentNo) {
        super.setEquipmentNo(equipmentNo);
        this.equipmentNo = equipmentNo;
    }

    @Override
    public String getSourceType() {
        return sourceType;
    }

    @Override
    public void setSourceType(String sourceType) {
        super.setSourceType(sourceType);
        this.sourceType = sourceType;
    }

    @Override
    public String getSessionUuid() {
        return sessionUuid;
    }

    @Override
    public void setSessionUuid(String sessionUuid) {
        super.setSessionUuid(sessionUuid);
        this.sessionUuid = sessionUuid;
    }

    public List<OrderInfo> getOrderInfoList() {
        return orderInfoList;
    }

    public void setOrderInfoList(List<OrderInfo> orderInfoList) {
        this.orderInfoList = orderInfoList;
    }

    @Override
    public String toString() {
        return "PlaceNftOrderReq{" +
                "userNo='" + userNo + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", sessionUuid='" + sessionUuid + '\'' +
                ", orderInfoList=" + orderInfoList +
                '}';
    }

}
