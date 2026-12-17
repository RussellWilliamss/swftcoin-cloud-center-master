package com.swftcoin.db.dao.marketCmcCoinInfo;

import java.util.Date;

public class MarketCmcCoinInfoPO {
    private Long id;

    private String cmcCoinId;

    private String marketCode;

    private String marketAllCode;

    private String slug;

    private String coinImage;

    private String isShow;

    private String isOwnOnline;

    private Integer rank;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCmcCoinId() {
        return cmcCoinId;
    }

    public void setCmcCoinId(String cmcCoinId) {
        this.cmcCoinId = cmcCoinId == null ? null : cmcCoinId.trim();
    }

    public String getMarketCode() {
        return marketCode;
    }

    public void setMarketCode(String marketCode) {
        this.marketCode = marketCode == null ? null : marketCode.trim();
    }

    public String getMarketAllCode() {
        return marketAllCode;
    }

    public void setMarketAllCode(String marketAllCode) {
        this.marketAllCode = marketAllCode == null ? null : marketAllCode.trim();
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug == null ? null : slug.trim();
    }

    public String getCoinImage() {
        return coinImage;
    }

    public void setCoinImage(String coinImage) {
        this.coinImage = coinImage == null ? null : coinImage.trim();
    }

    public String getIsShow() {
        return isShow;
    }

    public void setIsShow(String isShow) {
        this.isShow = isShow == null ? null : isShow.trim();
    }

    public String getIsOwnOnline() {
        return isOwnOnline;
    }

    public void setIsOwnOnline(String isOwnOnline) {
        this.isOwnOnline = isOwnOnline == null ? null : isOwnOnline.trim();
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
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