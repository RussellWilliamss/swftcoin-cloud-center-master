package com.swftcoin.db.dao.financeConfig;

import java.util.Date;

public class FinanceConfigPO {
    private Long id;

    private String coinCode;

    private String financeType;

    private String profitModel;

    private Integer financeDays;

    private String financeYearRate;

    private String financeAmount;

    private String financeProfit;

    private String isEnable;

    private String remark;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getFinanceType() {
        return financeType;
    }

    public void setFinanceType(String financeType) {
        this.financeType = financeType == null ? null : financeType.trim();
    }

    public String getProfitModel() {
        return profitModel;
    }

    public void setProfitModel(String profitModel) {
        this.profitModel = profitModel == null ? null : profitModel.trim();
    }

    public Integer getFinanceDays() {
        return financeDays;
    }

    public void setFinanceDays(Integer financeDays) {
        this.financeDays = financeDays;
    }

    public String getFinanceYearRate() {
        return financeYearRate;
    }

    public void setFinanceYearRate(String financeYearRate) {
        this.financeYearRate = financeYearRate == null ? null : financeYearRate.trim();
    }

    public String getFinanceAmount() {
        return financeAmount;
    }

    public void setFinanceAmount(String financeAmount) {
        this.financeAmount = financeAmount == null ? null : financeAmount.trim();
    }

    public String getFinanceProfit() {
        return financeProfit;
    }

    public void setFinanceProfit(String financeProfit) {
        this.financeProfit = financeProfit == null ? null : financeProfit.trim();
    }

    public String getIsEnable() {
        return isEnable;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable == null ? null : isEnable.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}