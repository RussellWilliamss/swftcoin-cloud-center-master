package com.swftcoin.swap.api.request.swap;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 高级兑换入参
 * message = "必填字段为空" 内容必须存在 ResponseErrorCodeEnum里面,否则会返回 900:当前访问人数过多，请稍后重试
 * @see com.swftcoin.swap.common.constant.ResponseErrorCodeEnum
 * 目的是根据内容找到对应的响应码
 */
public class AccountExchangeReq extends BaseReqModel {

    @ApiModelProperty(value = "设备编号", required = true)
    @NotBlank(message = "必填字段为空")
    private String equipmentNo;

    @ApiModelProperty(value = "设备来源", required = true)
    @NotBlank(message = "必填字段为空")
    private String sourceType;

    @ApiModelProperty(value = "存币币种", required = true)
    private String depositCoinCode;

    @ApiModelProperty(value = "接收币币种", required = true)
    private String receiveCoinCode;

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private String depositCoinAmt;

    @ApiModelProperty(value = "接收币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "接收币金额不合法", value = 0)
    private String receiveCoinAmt;

    @ApiModelProperty(value = "速币数量", required = true)
    private String receiveSwftAmt = "0";

    @ApiModelProperty(value = "手续费方式", required = true)
    private String choiseFeeType;

    @ApiModelProperty(value = "收币地址", required = true)
    @NotBlank(message = "目标地址不合法")
    private String destinationAddr;

    @ApiModelProperty(value = "退币地址", required = true)
    @NotBlank(message = "退款地址不合法")
    private String refundAddr;


    @ApiModelProperty(value = " 开发者id，其他平台传过来的订单号")
    private String developerId;

    @ApiModelProperty(value = "渠道来源")
    private String platformSource;

    @ApiModelProperty(value = "是否免 gas")
    private boolean isNoGas;

    @ApiModelProperty(value = "utmSource")
    private String utmSource;

    @ApiModelProperty(value = "存币链ID")
    private Integer fromChainId;

    @ApiModelProperty(value = " 存币币种合约")
    private String fromTokenAddress;

    @ApiModelProperty(value = " 目标币链id")
    private Integer toChainId;

    @ApiModelProperty(value = " 目标币币种合约")
    private String toTokenAddress;

    @ApiModelProperty(value = " 自定义滑点")
    private String slippage;

    @ApiModelProperty(value = " 兑换模式")
    private String swapModel;

    private String source;


    public void setSwapModel(String swapModel) {
        this.swapModel = swapModel;
    }

    @Override
    public String toString() {
        return "AccountExchangeReq{" +
                "equipmentNo='" + equipmentNo + '\'' +
                ", sourceType='" + sourceType + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", receiveCoinAmt='" + receiveCoinAmt + '\'' +
                ", receiveSwftAmt='" + receiveSwftAmt + '\'' +
                ", choiseFeeType='" + choiseFeeType + '\'' +
                ", destinationAddr='" + destinationAddr + '\'' +
                ", refundAddr='" + refundAddr + '\'' +
                ", developerId='" + developerId + '\'' +
                ", platformSource='" + platformSource + '\'' +
                ", isNoGas=" + isNoGas +
                ", utmSource='" + utmSource + '\'' +
                ", fromChainId=" + fromChainId +
                ", fromTokenAddress='" + fromTokenAddress + '\'' +
                ", toChainId=" + toChainId +
                ", toTokenAddress='" + toTokenAddress + '\'' +
                ", slippage='" + slippage + '\'' +
                ", swapModel='" + swapModel + '\'' +
                ", source='" + source + '\'' +
                '}';
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSwapModel() {
        return swapModel;
    }

    public String getPlatformSource() {
        return platformSource;
    }

    public boolean getIsNoGas() {
        return isNoGas;
    }

    public void setIsNoGas(boolean isNoGas) {
        this.isNoGas = isNoGas;
    }

    public void setPlatformSource(String platformSource) {
        this.platformSource = platformSource;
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

    public String getReceiveSwftAmt() {
        return receiveSwftAmt;
    }

    public void setReceiveSwftAmt(String receiveSwftAmt) {
        this.receiveSwftAmt = receiveSwftAmt;
    }

    public String getChoiseFeeType() {
        return choiseFeeType;
    }

    public void setChoiseFeeType(String choiseFeeType) {
        this.choiseFeeType = choiseFeeType;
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


    public String getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(String developerId) {
        this.developerId = developerId;
    }

    public String getUtmSource() {
        return utmSource;
    }

    public void setUtmSource(String utmSource) {
        this.utmSource = utmSource;
    }

    public Integer getFromChainId() {
        return fromChainId;
    }

    public void setFromChainId(Integer fromChainId) {
        this.fromChainId = fromChainId;
    }

    public String getFromTokenAddress() {
        return fromTokenAddress;
    }

    public void setFromTokenAddress(String fromTokenAddress) {
        this.fromTokenAddress = fromTokenAddress;
    }

    public Integer getToChainId() {
        return toChainId;
    }

    public void setToChainId(Integer toChainId) {
        this.toChainId = toChainId;
    }

    public String getToTokenAddress() {
        return toTokenAddress;
    }

    public void setToTokenAddress(String toTokenAddress) {
        this.toTokenAddress = toTokenAddress;
    }

    public String getSlippage() {
        return slippage;
    }

    public void setSlippage(String slippage) {
        this.slippage = slippage;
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
