package com.swftcoin.db.dao.stakingAddress;

import java.io.Serializable;
import java.util.Date;

/**
 * staking质押地址表(StakingAddressPo)实体类
 *
 * @author makejava
 * @since 2023-12-01 09:21:56
 */
public class StakingAddressPo implements Serializable {

    private Long id;
    /**
     * 地址
     */
    private String address;

    private String label;
    /**
     * 是否可用
     */
    private String isAvailable;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 质押类型
     */
    private String stakingType;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(String isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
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

    public String getStakingType() {
        return stakingType;
    }

    public void setStakingType(String stakingType) {
        this.stakingType = stakingType;
    }
}

