package com.swftcoin.db.dao.getuiUidCid;

import java.util.Date;

public class GetuiUidCidPO {
    private Long id;

    private String userNo;

    private String clientId;

    private String tags;

    private String alias;

    private Date updateTime;

    private Date createTime;

    private String sourceType;

    public GetuiUidCidPO() {
    }

    public GetuiUidCidPO(String userNo, String clientId, String tags, String alias, Date updateTime, Date createTime) {
        this.userNo = userNo;
        this.clientId = clientId;
        this.tags = tags;
        this.alias = alias;
        this.updateTime = updateTime;
        this.createTime = createTime;
    }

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

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId == null ? null : clientId.trim();
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags == null ? null : tags.trim();
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias == null ? null : alias.trim();
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType == null ? null : sourceType.trim();
    }
}