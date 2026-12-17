package com.swftcoin.db.dao.coinListWallet;

import java.util.Date;

public class CoinListWalletPO {
    private Long id;

    private String coinAllCode;

    private String coinCode;

    private String coinImageUrl;

    private String mainNetwork;

    private String contact;

    private Integer coinDecimal;

    private Integer coinVersion;

    private Float score;

    private String remark;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoinAllCode() {
        return coinAllCode;
    }

    public void setCoinAllCode(String coinAllCode) {
        this.coinAllCode = coinAllCode == null ? null : coinAllCode.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getCoinImageUrl() {
        return coinImageUrl;
    }

    public void setCoinImageUrl(String coinImageUrl) {
        this.coinImageUrl = coinImageUrl == null ? null : coinImageUrl.trim();
    }

    public String getMainNetwork() {
        return mainNetwork;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork == null ? null : mainNetwork.trim();
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact == null ? null : contact.trim();
    }

    public Integer getCoinDecimal() {
        return coinDecimal;
    }

    public void setCoinDecimal(Integer coinDecimal) {
        this.coinDecimal = coinDecimal;
    }

    public Integer getCoinVersion() {
        return coinVersion;
    }

    public void setCoinVersion(Integer coinVersion) {
        this.coinVersion = coinVersion;
    }

    public Float getScore() {
        return score;
    }

    public void setScore(Float score) {
        this.score = score;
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