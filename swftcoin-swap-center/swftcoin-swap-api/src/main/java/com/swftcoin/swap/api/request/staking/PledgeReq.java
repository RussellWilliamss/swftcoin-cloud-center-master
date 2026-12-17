package com.swftcoin.swap.api.request.staking;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * 新增质押订单请求参数
 */
public class PledgeReq extends BaseReqModel {

    @ApiModelProperty(value = "存币数量", required = true)
    @NotBlank(message = "必填字段为空")
    @Min(message = "存币金额不合法", value = 0)
    private Long depositCoinAmt;

    @ApiModelProperty(value = "存币币种", required = true)
    @NotBlank(message = "必填字段为空")
    private String depositCoinCode;

    @ApiModelProperty(value = "用户地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String userAddress;

    @ApiModelProperty(value = "配置id", required = true)
    @NotBlank(message = "必填字段为空")
    private Long configId;

    public Long getDepositCoinAmt() {
        return depositCoinAmt;
    }

    public void setDepositCoinAmt(Long depositCoinAmt) {
        this.depositCoinAmt = depositCoinAmt;
    }

    public String getDepositCoinCode() {
        return depositCoinCode;
    }

    public void setDepositCoinCode(String depositCoinCode) {
        this.depositCoinCode = depositCoinCode;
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

}
