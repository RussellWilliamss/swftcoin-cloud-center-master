package com.swftcoin.db.dao.platformLabelAddress;

import java.util.Date;

public class PlatformLabelAddressPO {
    private Long id;

    private String address;

    private String label;

    private String isAvail;

    private Date createTime;

    private Date updateTime;

    private String chain;

    @Override
    public String toString() {
        return "PlatformLabelAddressPO{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", label='" + label + '\'' +
                ", isAvail='" + isAvail + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                ", chain='" + chain + '\'' +
                '}';
    }

    public String getChain() {
        return chain;
    }

    public void setChain(String chain) {
        this.chain = chain;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public String getIsAvail() {
        return isAvail;
    }

    public void setIsAvail(String isAvail) {
        this.isAvail = isAvail;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label == null ? null : label.trim();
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