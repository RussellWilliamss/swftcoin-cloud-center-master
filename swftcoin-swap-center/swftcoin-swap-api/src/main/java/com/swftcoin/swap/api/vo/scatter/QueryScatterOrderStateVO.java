package com.swftcoin.swap.api.vo.scatter;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.api.request.scatter.PlaceOrderReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

public class QueryScatterOrderStateVO implements Serializable {


    @ApiModelProperty(value = "用户名", required = true)
    private String userNo;

    @ApiModelProperty(value = "批次订单兑换总额", required = true)
    private String totalAmt;

    @ApiModelProperty(value = "批次订单状态, success:该批次所有订单全部成功,fail:该批次所有订单未全部成功", required = true)
    private BatchStateEmun batchState;

    @ApiModelProperty(value = "批次订单号", required = true)
    private String batchId;


    @ApiModelProperty(value = "用户下单信息", required = true)
    private List<OrderInfoVO> orderInfoList;

    public void cumTotalAmt(String receiveCoinAmt) {
        this.totalAmt = NumberUtil.add(getTotalAmt(), receiveCoinAmt).toPlainString();
    }


    public static class OrderInfoVO {

        @ApiModelProperty(value = "设备编号", required = true)
        private String equipmentNo;

        @ApiModelProperty(value = "请求来源设备(IOS,Android,h5)", required = true)
        private String sourceType;

        @ApiModelProperty(value = "存币数量", required = true)
        private String depositCoinAmt;

        @ApiModelProperty(value = "存币币种", required = true)
        private String depositCoinCode;

        @ApiModelProperty(value = "接收数量", required = true)
        private String receiveCoinAmt;

        @ApiModelProperty(value = "接收币种", required = true)
        private String receiveCoinCode;

        @ApiModelProperty(value = "订单状态", required = true)
        private String orderState;

        @ApiModelProperty(value = "手续费数量", required = true)
        private String fee;

        @ApiModelProperty(value = "订单号", required = true)
        private String orderId;

        @ApiModelProperty(value = "创建时间", required = true)
        private String createTime;

        public String getReceiveCoinAmt() {
            return receiveCoinAmt;
        }

        public void setReceiveCoinAmt(String receiveCoinAmt) {
            this.receiveCoinAmt = receiveCoinAmt;
        }

        public String getReceiveCoinCode() {
            return receiveCoinCode;
        }

        public void setReceiveCoinCode(String receiveCoinCode) {
            this.receiveCoinCode = receiveCoinCode;
        }

        public String getOrderState() {
            return orderState;
        }

        public void setOrderState(String orderState) {
            this.orderState = orderState;
        }

        public String getFee() {
            return fee;
        }

        public void setFee(String fee) {
            this.fee = fee;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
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

        @Override
        public String toString() {
            return "OrderInfoVO{" +
                    "equipmentNo='" + equipmentNo + '\'' +
                    ", sourceType='" + sourceType + '\'' +
                    ", depositCoinAmt='" + depositCoinAmt + '\'' +
                    ", depositCoinCode='" + depositCoinCode + '\'' +
                    ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                    ", receiveCoinCode='" + receiveCoinCode + '\'' +
                    ", orderState='" + orderState + '\'' +
                    ", fee='" + fee + '\'' +
                    ", orderId='" + orderId + '\'' +
                    ", createTime='" + createTime + '\'' +
                    '}';
        }

        public String getEquipmentNo() {
            return equipmentNo;
        }

        public void setEquipmentNo(String equipmentNo) {
            this.equipmentNo = equipmentNo;
        }

        public String getSourceType() {
            return sourceType;
        }

        public void setSourceType(String sourceType) {
            this.sourceType = sourceType;
        }
    }

    public BatchStateEmun getBatchState() {
        return batchState;
    }

    public void setBatchState(BatchStateEmun batchState) {
        this.batchState = batchState;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getTotalAmt() {
        return totalAmt == null ? "0" : totalAmt;
    }

    public void setTotalAmt(String totalAmt) {
        this.totalAmt = totalAmt;
    }

    public List<OrderInfoVO> getOrderInfoList() {
        return orderInfoList;
    }

    public void setOrderInfoList(List<OrderInfoVO> orderInfoList) {
        this.orderInfoList = orderInfoList;
    }

    public enum BatchStateEmun {
        complete("complete", "成功"),
        fail("fail", "失败"),
        wait_exchange("wait_exchange", "等待兑换"),
        empty("", ""),
        ;

        private String code;


        private String value;

        BatchStateEmun(String code, String value) {
            this.code = code;
            this.value = value;
        }

        @Override
        public String toString() {
            return "BatchStateEmun{" +
                    "code='" + code + '\'' +
                    ", value='" + value + '\'' +
                    '}';
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static BatchStateEmun getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (BatchStateEmun value : values()) {
                if(value.getCode().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    @Override
    public String toString() {
        return "QueryScatterOrderStateVO{" +
                "userNo='" + userNo + '\'' +
                ", totalAmt='" + totalAmt + '\'' +
                ", batchState=" + batchState +
                ", batchId='" + batchId + '\'' +
                ", orderInfoList=" + orderInfoList +
                '}';
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
}
