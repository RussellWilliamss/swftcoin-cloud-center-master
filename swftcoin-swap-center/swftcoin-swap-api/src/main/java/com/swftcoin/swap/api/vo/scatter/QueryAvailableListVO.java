package com.swftcoin.swap.api.vo.scatter;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class QueryAvailableListVO implements Serializable {

    @ApiModelProperty(value = "usdt兑换限额")
    private String limitUsdtAmt;

    @ApiModelProperty(value = "总手续费,单笔手续费相加")
    private String totalFeeAmt;

    @ApiModelProperty(value = "用户余额折合usdt总量")
    private String totalUsdtAmt;

    @ApiModelProperty(value = "用户余额折合swftc总量")
    private String totalSwftcAmt;

    @ApiModelProperty(value = "可兑换币种列表")
    private List<AvailableListVO> availableList;


    public QueryAvailableListVO() {
    }


    public QueryAvailableListVO(String limitUsdtAmt, BigDecimal totalFeeAmt, BigDecimal totalUsdtAmt, BigDecimal totalSwftcAmt, List<AvailableListVO> availableList) {
        this.limitUsdtAmt = limitUsdtAmt;
        this.totalFeeAmt = totalFeeAmt.toPlainString();
        this.totalUsdtAmt = totalUsdtAmt.toPlainString();
        this.totalSwftcAmt = totalSwftcAmt.toPlainString();
        this.availableList = availableList;
    }

    public static class AvailableListVO{
        @ApiModelProperty(value = "币种名称")
        private String coinCode;
        @ApiModelProperty(value = "可用余额")
        private String availableAmt;
        @ApiModelProperty(value = "折合swftc数量,可兑换速币数量,包括手续费")
        private String swftAmt;
        @ApiModelProperty(value = "折合usdt数量,前端用来校验是否超额")
        private String usdtAmt;
        @ApiModelProperty(value = "手续费")
        private String feeAmt;


        public String getCoinCode() {
            return coinCode;
        }

        public void setCoinCode(String coinCode) {
            this.coinCode = coinCode;
        }

        public String getAvailableAmt() {
            return availableAmt;
        }

        public void setAvailableAmt(String availableAmt) {
            this.availableAmt = availableAmt;
        }

        public String getSwftAmt() {
            return swftAmt;
        }

        public void setSwftAmt(String swftAmt) {
            this.swftAmt = swftAmt;
        }

        public String getUsdtAmt() {
            return usdtAmt;
        }

        public void setUsdtAmt(String usdtAmt) {
            this.usdtAmt = usdtAmt;
        }

        public String getFeeAmt() {
            return feeAmt;
        }

        public void setFeeAmt(String feeAmt) {
            this.feeAmt = feeAmt;
        }

        @Override
        public String toString() {
            return "AvailableListVO{" +
                    "coinCode='" + coinCode + '\'' +
                    ", availableAmt='" + availableAmt + '\'' +
                    ", swftAmt='" + swftAmt + '\'' +
                    ", usdtAmt='" + usdtAmt + '\'' +
                    ", feeAmt='" + feeAmt + '\'' +
                    '}';
        }
    }


    public String getLimitUsdtAmt() {
        return limitUsdtAmt;
    }

    public void setLimitUsdtAmt(String limitUsdtAmt) {
        this.limitUsdtAmt = limitUsdtAmt;
    }

    public String getTotalFeeAmt() {
        return totalFeeAmt;
    }

    public void setTotalFeeAmt(String totalFeeAmt) {
        this.totalFeeAmt = totalFeeAmt;
    }

    public List<AvailableListVO> getAvailableList() {
        return availableList;
    }

    public void setAvailableList(List<AvailableListVO> availableList) {
        this.availableList = availableList;
    }

    public String getTotalUsdtAmt() {
        return totalUsdtAmt;
    }

    public void setTotalUsdtAmt(String totalUsdtAmt) {
        this.totalUsdtAmt = totalUsdtAmt;
    }

    public String getTotalSwftcAmt() {
        return totalSwftcAmt;
    }

    public void setTotalSwftcAmt(String totalSwftcAmt) {
        this.totalSwftcAmt = totalSwftcAmt;
    }

    @Override
    public String toString() {
        return "QueryAvailableListVO{" +
                "limitUsdtAmt='" + limitUsdtAmt + '\'' +
                ", totalFeeAmt='" + totalFeeAmt + '\'' +
                ", totalUsdtAmt='" + totalUsdtAmt + '\'' +
                ", totalSwftcAmt='" + totalSwftcAmt + '\'' +
                ", availableList=" + availableList +
                '}';
    }
}
