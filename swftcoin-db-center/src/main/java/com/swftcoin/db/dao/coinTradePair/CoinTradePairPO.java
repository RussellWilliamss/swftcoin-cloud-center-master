package com.swftcoin.db.dao.coinTradePair;

import java.util.Date;

public class CoinTradePairPO {
    private Long id;

    private String tradeArea;

    private String tradeCode;

    private String coinCode;

    private String isShow;

    private String tradeFeeBuy;

    private String tradeFeeSell;

    private Integer tradeNumAccuracy;

    private Integer tradePriceAccuracy;

    private String allowCoinLow;

    private String allowTradeLow;

    private String limitDirectNum;

    private Integer sort;

    private Integer marketTradeNumAccuracy;

    private Integer marketPriceRmbAccuracy;

    private Integer marketPriceUsdtAccuracy;

    private Date createTime;

    private Date updateTime;

    private String freeTradeAcct;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTradeArea() {
        return tradeArea;
    }

    public void setTradeArea(String tradeArea) {
        this.tradeArea = tradeArea == null ? null : tradeArea.trim();
    }

    public String getTradeCode() {
        return tradeCode;
    }

    public void setTradeCode(String tradeCode) {
        this.tradeCode = tradeCode == null ? null : tradeCode.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getIsShow() {
        return isShow;
    }

    public void setIsShow(String isShow) {
        this.isShow = isShow == null ? null : isShow.trim();
    }

    public String getTradeFeeBuy() {
        return tradeFeeBuy;
    }

    public void setTradeFeeBuy(String tradeFeeBuy) {
        this.tradeFeeBuy = tradeFeeBuy == null ? null : tradeFeeBuy.trim();
    }

    public String getTradeFeeSell() {
        return tradeFeeSell;
    }

    public void setTradeFeeSell(String tradeFeeSell) {
        this.tradeFeeSell = tradeFeeSell == null ? null : tradeFeeSell.trim();
    }

    public Integer getTradeNumAccuracy() {
        return tradeNumAccuracy;
    }

    public void setTradeNumAccuracy(Integer tradeNumAccuracy) {
        this.tradeNumAccuracy = tradeNumAccuracy;
    }

    public Integer getTradePriceAccuracy() {
        return tradePriceAccuracy;
    }

    public void setTradePriceAccuracy(Integer tradePriceAccuracy) {
        this.tradePriceAccuracy = tradePriceAccuracy;
    }

    public String getAllowCoinLow() {
        return allowCoinLow;
    }

    public void setAllowCoinLow(String allowCoinLow) {
        this.allowCoinLow = allowCoinLow == null ? null : allowCoinLow.trim();
    }

    public String getAllowTradeLow() {
        return allowTradeLow;
    }

    public void setAllowTradeLow(String allowTradeLow) {
        this.allowTradeLow = allowTradeLow == null ? null : allowTradeLow.trim();
    }

    public String getLimitDirectNum() {
        return limitDirectNum;
    }

    public void setLimitDirectNum(String limitDirectNum) {
        this.limitDirectNum = limitDirectNum == null ? null : limitDirectNum.trim();
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getMarketTradeNumAccuracy() {
        return marketTradeNumAccuracy;
    }

    public void setMarketTradeNumAccuracy(Integer marketTradeNumAccuracy) {
        this.marketTradeNumAccuracy = marketTradeNumAccuracy;
    }

    public Integer getMarketPriceRmbAccuracy() {
        return marketPriceRmbAccuracy;
    }

    public void setMarketPriceRmbAccuracy(Integer marketPriceRmbAccuracy) {
        this.marketPriceRmbAccuracy = marketPriceRmbAccuracy;
    }

    public Integer getMarketPriceUsdtAccuracy() {
        return marketPriceUsdtAccuracy;
    }

    public void setMarketPriceUsdtAccuracy(Integer marketPriceUsdtAccuracy) {
        this.marketPriceUsdtAccuracy = marketPriceUsdtAccuracy;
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

    public String getFreeTradeAcct() {
        return freeTradeAcct;
    }

    public void setFreeTradeAcct(String freeTradeAcct) {
        this.freeTradeAcct = freeTradeAcct == null ? null : freeTradeAcct.trim();
    }
}