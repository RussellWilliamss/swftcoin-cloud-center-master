package com.swftcoin.swap.api.request.swap;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 高级兑换入参
 * message = "必填字段为空" 内容必须存在 ResponseErrorCodeEnum里面,否则会返回 900:当前访问人数过多，请稍后重试
 * @see com.swftcoin.swap.common.constant.ResponseErrorCodeEnum
 * 目的是根据内容找到对应的响应码
 */
public class SwapReq extends BaseReqModel {

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "必填字段为空")
    private String equipmentNo;

    @ApiModelProperty(value = "设备来源", required = true)
    @NotBlank(message = "必填字段为空")
    private String sourceType;

    @ApiModelProperty(value = "存币币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "接收币币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String receiveCoinCode;

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private String depositCoinAmt;

    @ApiModelProperty(value = "接收币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "接收币金额不合法", value = 0)
    private String receiveCoinAmt;

    @ApiModelProperty(value = "收币地址", required = true)
    @NotBlank(message = "目标地址不合法")
    private String destinationAddr;

    @ApiModelProperty(value = "退币地址", required = true)
    @NotBlank(message = "退款地址不合法")
    private String refundAddr;

    @ApiModelProperty(value = "滑点", required = true)
    private String slippage = "1";

    @ApiModelProperty(value = "渠道来源")
    private String platformSource;

    public String getPlatformSource() {
        return platformSource;
    }

    public void setPlatformSource(String platformSource) {
        this.platformSource = platformSource;
    }

    @Override
    public String toString() {
        return "SwapReq{" +
                "equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", slippage='" + slippage + '\'' +
                ", platformSource='" + platformSource + '\'' +
                '}';
    }

    public String getSlippage() {
        return slippage;
    }

    public void setSlippage(String slippage) {
        this.slippage = slippage;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode;
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getReceiveCoinAmt() {
        return receiveCoinAmt;
    }

    public void setReceiveCoinAmt(String receiveCoinAmt) {
        this.receiveCoinAmt = receiveCoinAmt;
    }



    public String getDestinationAddr() {
        return destinationAddr;
    }

    public void setDestinationAddr(String destinationAddr) {
        this.destinationAddr = destinationAddr;
    }

    public String getRefundAddr() {
        return refundAddr;
    }

    public void setRefundAddr(String refundAddr) {
        this.refundAddr = refundAddr;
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
    public String getSourceFlag() {

        if(ObjectUtil.isEmpty(super.getSourceFlag())
                || super.getSourceFlag().equalsIgnoreCase("swftc")){
            return "swft-ad";
        }
        return super.getSourceFlag();
    }

}
