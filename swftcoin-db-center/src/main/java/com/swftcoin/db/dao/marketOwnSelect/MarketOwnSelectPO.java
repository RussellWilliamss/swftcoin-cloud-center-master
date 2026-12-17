package com.swftcoin.db.dao.marketOwnSelect;

import java.util.Date;

public class MarketOwnSelectPO {
    private Long id;

    private String userNo;

    private String mtCoinId;

    private Date createTime;

    private Date updateTime;

    private String cmcCoinId;

    private String marketCoinCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getMtCoinId() {
        return mtCoinId;
    }

    public void setMtCoinId(String mtCoinId) {
        this.mtCoinId = mtCoinId == null ? null : mtCoinId.trim();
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

    public String getCmcCoinId() {
        return cmcCoinId;
    }

    public void setCmcCoinId(String cmcCoinId) {
        this.cmcCoinId = cmcCoinId == null ? null : cmcCoinId.trim();
    }

    public String getMarketCoinCode() {
        return marketCoinCode;
    }

    public void setMarketCoinCode(String marketCoinCode) {
        this.marketCoinCode = marketCoinCode == null ? null : marketCoinCode.trim();
    }
}