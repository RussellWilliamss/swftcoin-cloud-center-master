package com.swftcoin.swap.api.request.staking;

import com.swftcoin.swap.api.request.BaseReqModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;

public class RenewalReq extends BaseReqModel {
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

    @ApiModelProperty(value = "续约天数", required = true)
    @NotBlank(message = "必填字段为空")
    private String renewalDays;

    @ApiModelProperty(value = "类型", required = true)
    @NotBlank(message = "必填字段为空")
    private String type;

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

    public String getRenewalDays() {
        return renewalDays;
    }

    public void setRenewalDays(String renewalDays) {
        this.renewalDays = renewalDays;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUniqueKey() {
        return uniqueKey;
    }

    public void setUniqueKey(String uniqueKey) {
        this.uniqueKey = uniqueKey;
    }

    @Override
    public String toString() {
        return "RenewalReq{" +
                "address='" + address + '\'' +
                ", orderId='" + orderId + '\'' +
                ", signMessage='" + signMessage + '\'' +
                ", connectWalletType='" + connectWalletType + '\'' +
                ", uniqueKey='" + uniqueKey + '\'' +
                ", renewalDays='" + renewalDays + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
