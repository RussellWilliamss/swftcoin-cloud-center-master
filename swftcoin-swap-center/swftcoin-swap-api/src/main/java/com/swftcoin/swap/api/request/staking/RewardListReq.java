package com.swftcoin.swap.api.request.staking;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class RewardListReq extends BaseReqModel {

    @ApiModelProperty(value = "地址", required = true)
    @NotBlank(message = "必填字段为空")
    private String address;

    @ApiModelProperty(value = "订单号", required = true)
    @NotBlank(message = "必填字段为空")
    private String orderId;

    @ApiModelProperty(value = "标记", required = true)
    @NotBlank(message = "必填字段为空")
    private String signMessage;

    @ApiModelProperty(value = "钱包类型", required = true)
    private String connectWalletType;

    @ApiModelProperty(value = "钱包key", required = true)
    private String uniqueKey;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getSignMessage() {
        return signMessage;
    }

    public void setSignMessage(String signMessage) {
        this.signMessage = signMessage;
    }

    public String getConnectWalletType() {
        return connectWalletType;
    }

    public void setConnectWalletType(String connectWalletType) {
        this.connectWalletType = connectWalletType;
    }

    public String getUniqueKey() {
        return uniqueKey;
    }

    public void setUniqueKey(String uniqueKey) {
        this.uniqueKey = uniqueKey;
    }
}
