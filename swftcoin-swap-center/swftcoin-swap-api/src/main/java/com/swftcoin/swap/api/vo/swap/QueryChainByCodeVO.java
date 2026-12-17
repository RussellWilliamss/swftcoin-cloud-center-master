package com.swftcoin.swap.api.vo.swap;

import java.io.Serializable;

import io.swagger.annotations.ApiModelProperty;

public class QueryChainByCodeVO implements Serializable {


    @ApiModelProperty(value = "货币编码")
    private String coinCode;
    @ApiModelProperty(value = "所属主网")
    private String mainNetwork;
    @ApiModelProperty(value = "代币合约")
    private String contact ;
    @ApiModelProperty(value = "币种精度")
    private Integer coinDecimal;
    @ApiModelProperty(value = "主网全称")
    private String networkName;




    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }


    public String getMainNetwork() {
        return mainNetwork;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {

        this.contact = contact == null ? "" : contact;
    }

    public Integer getCoinDecimal() {
        return coinDecimal;
    }

    public void setCoinDecimal(Integer coinDecimal) {
        this.coinDecimal = coinDecimal;
    }

    public String getNetworkName() {
        return networkName;
    }

    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }

    @Override
    public String toString() {
        return "QueryChainByCodeVO{" +
                "coinCode='" + coinCode + '\'' +
                ", mainNetwork='" + mainNetwork + '\'' +
                ", contact='" + contact + '\'' +
                ", coinDecimal=" + coinDecimal +
                ", networkName=" + networkName +
                '}';
    }
}
