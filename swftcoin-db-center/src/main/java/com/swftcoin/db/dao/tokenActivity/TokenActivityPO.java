package com.swftcoin.db.dao.tokenActivity;

import java.util.Date;

public class TokenActivityPO {
    private Long id;

    private String tokenAddress;

    private String marketCap;

    private String volume;

    private String queryTimestamp;

    private String score;

    private String forecastBonus;

    private String isAvailable;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenAddress() {
        return tokenAddress;
    }

    public void setTokenAddress(String tokenAddress) {
        this.tokenAddress = tokenAddress == null ? null : tokenAddress.trim();
    }

    public String getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(String marketCap) {
        this.marketCap = marketCap == null ? null : marketCap.trim();
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume == null ? null : volume.trim();
    }

    public String getQueryTimestamp() {
        return queryTimestamp;
    }

    public void setQueryTimestamp(String queryTimestamp) {
        this.queryTimestamp = queryTimestamp == null ? null : queryTimestamp.trim();
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score == null ? null : score.trim();
    }

    public String getForecastBonus() {
        return forecastBonus;
    }

    public void setForecastBonus(String forecastBonus) {
        this.forecastBonus = forecastBonus == null ? null : forecastBonus.trim();
    }

    public String getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(String isAvailable) {
        this.isAvailable = isAvailable;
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