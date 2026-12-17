package com.swftcoin.db.dao.otcCoinConfig;

import java.util.Date;

public class OtcCoinConfigPO {
    private Long id;

    private String coinCode;

    private String type;

    private Integer coinPrecision;

    private Integer sort;

    private String isEnable;

    private String isExchange;

    private String isPromiseCoin;

    private String merchantId;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public Integer getCoinPrecision() {
        return coinPrecision;
    }

    public void setCoinPrecision(Integer coinPrecision) {
        this.coinPrecision = coinPrecision;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public String getIsEnable() {
        return isEnable;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable == null ? null : isEnable.trim();
    }

    public String getIsExchange() {
        return isExchange;
    }

    public void setIsExchange(String isExchange) {
        this.isExchange = isExchange == null ? null : isExchange.trim();
    }

    public String getIsPromiseCoin() {
        return isPromiseCoin;
    }

    public void setIsPromiseCoin(String isPromiseCoin) {
        this.isPromiseCoin = isPromiseCoin == null ? null : isPromiseCoin.trim();
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId == null ? null : merchantId.trim();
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