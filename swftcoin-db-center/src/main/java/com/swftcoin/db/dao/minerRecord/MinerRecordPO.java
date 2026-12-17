package com.swftcoin.db.dao.minerRecord;

import java.util.Date;

public class MinerRecordPO {
    private Long id;

    private String recordId;

    private String userNo;

    private String coinCode;

    private String minerType;

    private String minerNum;

    private String minerReferrer;

    private Date createTime;

    private Date updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId == null ? null : recordId.trim();
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo == null ? null : userNo.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getMinerType() {
        return minerType;
    }

    public void setMinerType(String minerType) {
        this.minerType = minerType == null ? null : minerType.trim();
    }

    public String getMinerNum() {
        return minerNum;
    }

    public void setMinerNum(String minerNum) {
        this.minerNum = minerNum == null ? null : minerNum.trim();
    }

    public String getMinerReferrer() {
        return minerReferrer;
    }

    public void setMinerReferrer(String minerReferrer) {
        this.minerReferrer = minerReferrer == null ? null : minerReferrer.trim();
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