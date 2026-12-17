package com.swftcoin.db.dao.purchaseRule;

import java.util.Date;

public class PurchaseRulePO {
    private Integer id;

    private String ruleId;

    private String coinCode;

    private String discount;

    private String perLimit;

    private String leftLimit;

    private String totalLimit;

    private String fixedLimit;

    private String upFloat;

    private String isShow;

    private String walletForceShow;

    private String exchangeCode;

    private String exchangeRate;

    private String releaseRule;

    private String period;

    private Date beginTime;

    private Date endTime;

    private Date createTime;

    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId == null ? null : ruleId.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount == null ? null : discount.trim();
    }

    public String getPerLimit() {
        return perLimit;
    }

    public void setPerLimit(String perLimit) {
        this.perLimit = perLimit == null ? null : perLimit.trim();
    }

    public String getLeftLimit() {
        return leftLimit;
    }

    public void setLeftLimit(String leftLimit) {
        this.leftLimit = leftLimit == null ? null : leftLimit.trim();
    }

    public String getTotalLimit() {
        return totalLimit;
    }

    public void setTotalLimit(String totalLimit) {
        this.totalLimit = totalLimit == null ? null : totalLimit.trim();
    }

    public String getFixedLimit() {
        return fixedLimit;
    }

    public void setFixedLimit(String fixedLimit) {
        this.fixedLimit = fixedLimit == null ? null : fixedLimit.trim();
    }

    public String getUpFloat() {
        return upFloat;
    }

    public void setUpFloat(String upFloat) {
        this.upFloat = upFloat == null ? null : upFloat.trim();
    }

    public String getIsShow() {
        return isShow;
    }

    public void setIsShow(String isShow) {
        this.isShow = isShow == null ? null : isShow.trim();
    }

    public String getWalletForceShow() {
        return walletForceShow;
    }

    public void setWalletForceShow(String walletForceShow) {
        this.walletForceShow = walletForceShow == null ? null : walletForceShow.trim();
    }

    public String getExchangeCode() {
        return exchangeCode;
    }

    public void setExchangeCode(String exchangeCode) {
        this.exchangeCode = exchangeCode == null ? null : exchangeCode.trim();
    }

    public String getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(String exchangeRate) {
        this.exchangeRate = exchangeRate == null ? null : exchangeRate.trim();
    }

    public String getReleaseRule() {
        return releaseRule;
    }

    public void setReleaseRule(String releaseRule) {
        this.releaseRule = releaseRule == null ? null : releaseRule.trim();
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period == null ? null : period.trim();
    }

    public Date getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(Date beginTime) {
        this.beginTime = beginTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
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