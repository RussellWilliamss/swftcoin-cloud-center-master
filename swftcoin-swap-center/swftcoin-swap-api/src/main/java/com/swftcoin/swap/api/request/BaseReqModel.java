package com.swftcoin.swap.api.request;


import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 必填参数
 */
public class BaseReqModel implements SwftSwapReq, Serializable {


    @ApiModelProperty(value = "用户名", required = false)
    private String userNo;

    @ApiModelProperty(value = "设备编号", required = false)
    private String equipmentNo;

    @ApiModelProperty(value = "请求来源设备(IOS,Android,h5)", required = false)
    private String sourceType;

    @ApiModelProperty(value = "用户唯一的登录标识sessionId", required = false)
    private String sessionUuid;

    @ApiModelProperty(value = "订单来源用于标识是哪个平台创建的订单，需要与SWFT BlockChain进行协商设置")
    private String sourceFlag = "swftc";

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

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getSessionUuid() {
        return sessionUuid;
    }

    public void setSessionUuid(String sessionUuid) {
        this.sessionUuid = sessionUuid;
    }

    @Override
    public String toString() {
        return "BaseReqModel{" +
                "userNo='" + userNo + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", sessionUuid='" + sessionUuid + '\'' +
                ", sourceFlag='" + sourceFlag + '\'' +
                '}';
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag;
    }

}
