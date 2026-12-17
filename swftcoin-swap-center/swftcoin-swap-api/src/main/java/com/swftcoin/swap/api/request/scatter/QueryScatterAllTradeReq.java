package com.swftcoin.swap.api.request.scatter;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

public class QueryScatterAllTradeReq extends BaseReqModel {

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

    @ApiModelProperty(value = "页码")
    @Min(value = 1, message = "必填字段为空")
    private Integer pageNo = 1;

    @ApiModelProperty(value = "条数")
    @Max(value = 200, message = "必填字段为空")
    private Integer pageSize = 10;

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
        return "QueryScatterAllTradeReq{" +
                "userNo='" + userNo + '\'' +
                ", equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", sessionUuid='" + sessionUuid + '\'' +
                ", pageNo=" + pageNo +
                ", pageSize=" + pageSize +
                '}';
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

}
