package com.swftcoin.db.dao.tokenInfo;

import java.util.Date;

public class TokenInfoPO {
    private Long id;

    private String tokenAddress;

    private String tokenName;

    private String tokenSymbol;

    private String tokenDesc;

    private String website;

    private String telegram;

    private String twitter;

    private String initBuy;

    private String price;

    private String marketCap;

    private String liquidity;

    private String vol24;

    private String imageUrl;

    private String status;

    private String createUser;

    private String hash;

    private String saleAmount;

    private String gainers24;

    private String launchPool;

    private String holderCount;

    private String platform;

    private Date launchTime;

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

    public String getTokenName() {
        return tokenName;
    }

    public void setTokenName(String tokenName) {
        this.tokenName = tokenName == null ? null : tokenName.trim();
    }

    public String getTokenSymbol() {
        return tokenSymbol;
    }

    public void setTokenSymbol(String tokenSymbol) {
        this.tokenSymbol = tokenSymbol == null ? null : tokenSymbol.trim();
    }

    public String getTokenDesc() {
        return tokenDesc;
    }

    public void setTokenDesc(String tokenDesc) {
        this.tokenDesc = tokenDesc == null ? null : tokenDesc.trim();
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website == null ? null : website.trim();
    }

    public String getTelegram() {
        return telegram;
    }

    public void setTelegram(String telegram) {
        this.telegram = telegram == null ? null : telegram.trim();
    }

    public String getTwitter() {
        return twitter;
    }

    public void setTwitter(String twitter) {
        this.twitter = twitter == null ? null : twitter.trim();
    }

    public String getInitBuy() {
        return initBuy;
    }

    public void setInitBuy(String initBuy) {
        this.initBuy = initBuy == null ? null : initBuy.trim();
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price == null ? null : price.trim();
    }

    public String getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(String marketCap) {
        this.marketCap = marketCap == null ? null : marketCap.trim();
    }

    public String getLiquidity() {
        return liquidity;
    }

    public void setLiquidity(String liquidity) {
        this.liquidity = liquidity == null ? null : liquidity.trim();
    }

    public String getVol24() {
        return vol24;
    }

    public void setVol24(String vol24) {
        this.vol24 = vol24 == null ? null : vol24.trim();
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Date getLaunchTime() {
        return launchTime;
    }

    public void setLaunchTime(Date launchTime) {
        this.launchTime = launchTime;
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

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getSaleAmount() {
        return saleAmount;
    }

    public void setSaleAmount(String saleAmount) {
        this.saleAmount = saleAmount;
    }

    public String getGainers24() {
        return gainers24;
    }

    public void setGainers24(String gainers24) {
        this.gainers24 = gainers24;
    }

    public String getLaunchPool() {
        return launchPool;
    }

    public void setLaunchPool(String launchPool) {
        this.launchPool = launchPool;
    }

    public String getHolderCount() {
        return holderCount;
    }

    public void setHolderCount(String holderCount) {
        this.holderCount = holderCount;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}