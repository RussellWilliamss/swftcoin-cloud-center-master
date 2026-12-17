package com.swftcoin.swap.api.request.swap;

import com.swftcoin.swap.api.request.BaseReqModel;
import com.swftcoin.swap.api.request.SwftSwapReq;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;

public class QueryBaseInfoReq extends BaseReqModel {

    @ApiModelProperty(value = "存入货币")
    @NotEmpty(message = "必填字段为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "接收货币编号")
    @NotEmpty(message = "必填字段为空")
    private String receiveCoinCode;

    @ApiModelProperty(value = "换币方式")
    private String changeType = "advanced";

    @ApiModelProperty(value = "渠道来源")
    private String sourceFlag;

    @ApiModelProperty(value = "钱包地址")
    private String walletAddress;

    @ApiModelProperty(value = "存币数量")
    private String depositCoinAmt;

    private String source;

    @Override
    public String toString() {
        return "QueryBaseInfoReq{" +
                "depositCoinCode='" + depositCoinCode + '\'' +
                ", receiveCoinCode='" + receiveCoinCode + '\'' +
                ", changeType='" + changeType + '\'' +
                ", sourceFlag='" + sourceFlag + '\'' +
                ", walletAddress='" + walletAddress + '\'' +
                ", depositCoinAmt='" + depositCoinAmt + '\'' +
                ", source='" + source + '\'' +
                '}';
    }

    public String getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(String depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public String getSourceFlag() {
        return sourceFlag;
    }

    public void setSourceFlag(String sourceFlag) {
        this.sourceFlag = sourceFlag;
    }

    public String getDepositCoinCode() {
        return depositCoinCode == null ? "" : depositCoinCode.trim();
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
    }

    public String getReceiveCoinCode() {
        return receiveCoinCode == null ? "" : receiveCoinCode.trim();
    }

    public void setReceiveCoinCode(String receiveCoinCode) {
        this.receiveCoinCode = receiveCoinCode;
    }

    public String getChangeType() {
        return changeType == null ? "" : changeType.trim();
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
