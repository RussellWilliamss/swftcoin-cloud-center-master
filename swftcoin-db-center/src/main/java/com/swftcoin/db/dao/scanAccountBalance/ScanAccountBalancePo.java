package com.swftcoin.db.dao.scanAccountBalance;

import java.io.Serializable;
import java.util.Date;

/**
 * ethf地址余额表(ScanAccountBalancePo)实体类
 *
 * @author makejava
 * @since 2023-12-01 09:21:56
 */
public class ScanAccountBalancePo implements Serializable {

    private Long id;
    /**
     * 地址
     */
    private String address;

    /**
     * 余额
     */
    private String balance;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 备注
     */
    private String coinCode;
    /**
     * 备注
     */
    private String mainNetwork;
    /**
     * 备注
     */
    private String type;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;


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

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode;
    }

    public String getMainNetwork() {
        return mainNetwork;
    }

    public void setMainNetwork(String mainNetwork) {
        this.mainNetwork = mainNetwork;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

}

