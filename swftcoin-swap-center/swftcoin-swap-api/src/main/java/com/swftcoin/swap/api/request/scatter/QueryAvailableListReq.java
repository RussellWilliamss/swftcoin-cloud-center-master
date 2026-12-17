package com.swftcoin.swap.api.request.scatter;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

public class QueryAvailableListReq extends BaseReqModel {

    @ApiModelProperty(value = "用户名", required = true)
    private String userNo;

    @ApiModelProperty(value = "设备编号", required = true)
    private String equipmentNo;

    @ApiModelProperty(value = "请求来源设备(IOS,Android,h5)", required = true)
    private String sourceType;

    @ApiModelProperty(value = "用户唯一的登录标识sessionId, 安卓/ios", required = true)
    private String sessionUuid;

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

    @Override
    public String toString() {
        return "QueryAvailableListReq{" +
                "userNo='" + userNo + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", sessionUuid='" + sessionUuid + '\'' +
                '}';
    }
}
