package com.swftcoin.swap.api.request.staking;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 新增质押订单请求参数
 */
public class AddOrderReq extends BaseReqModel {

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private String depositCoinAmt;

    @ApiModelProperty(value = "存币币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "存币hash", required = true)
    @NotBlank(message = "必填字段为空")
    private String hash;

    @ApiModelProperty(value = "用户地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String userAddress;

    @ApiModelProperty(value = "配置id", required = true)
    @NotBlank(message = "必填字段为空")
    private Long configId;

    @ApiModelProperty(value = "存币地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String toAddress;

    @ApiModelProperty(value = "utm来源", required = true)
    private String utmSource;

    @ApiModelProperty(value = "续约天数", required = true)
    private String renewalDays;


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

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public Long getConfigId() {
        return configId;
    }

    public void setConfigId(Long configId) {
        this.configId = configId;
    }

    public String getToAddress() {
        return toAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public String getUtmSource() {
        return utmSource;
    }

    public void setUtmSource(String utmSource) {
        this.utmSource = utmSource;
    }

    public String getRenewalDays() {
        return renewalDays;
    }

    public void setRenewalDays(String renewalDays) {
        this.renewalDays = renewalDays;
    }

    @Override
    public String toString() {
        return "AddOrderReq{" +
                "depositCoinAmt='" + depositCoinAmt + '\'' +
                ", depositCoinCode='" + depositCoinCode + '\'' +
                ", hash='" + hash + '\'' +
                ", userAddress='" + userAddress + '\'' +
                ", configId=" + configId +
                ", toAddress='" + toAddress + '\'' +
                ", utmSource='" + utmSource + '\'' +
                ", renewalDays='" + renewalDays + '\'' +
                '}';
    }
}
