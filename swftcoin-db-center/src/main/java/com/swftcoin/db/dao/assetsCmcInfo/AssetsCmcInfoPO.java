package com.swftcoin.db.dao.assetsCmcInfo;

import java.io.Serializable;
import java.util.Date;

public class AssetsCmcInfoPO implements Serializable {
    private Long id;

    private String coinCode;

    private Long cmcCodeId;

    private String slug;

    private Date createTime;

    private Date updateTime;

    private Long myCoinId;

    private Long tickerId;

    private String percent;

    private String usdtAmt;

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

    public Long getCmcCodeId() {
        return cmcCodeId;
    }

    public void setCmcCodeId(Long cmcCodeId) {
        this.cmcCodeId = cmcCodeId;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug == null ? null : slug.trim();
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

    public Long getMyCoinId() {
        return myCoinId;
    }

    public void setMyCoinId(Long myCoinId) {
        this.myCoinId = myCoinId;
    }

    public Long getTickerId() {
        return tickerId;
    }

    public void setTickerId(Long tickerId) {
        this.tickerId = tickerId;
    }

    public String getPercent() {
        return percent;
    }

    public void setPercent(String percent) {
        this.percent = percent == null ? null : percent.trim();
    }

    public String getUsdtAmt() {
        return usdtAmt;
    }

    public void setUsdtAmt(String usdtAmt) {
        this.usdtAmt = usdtAmt == null ? null : usdtAmt.trim();
    }
}