package com.swftcoin.db.dao.stakingConfig;

import java.util.Date;
import java.io.Serializable;

/**
 * staking配置表(StakingConfigPo)实体类
 *
 * @author makejava
 * @since 2023-12-01 09:18:05
 */
public class StakingConfigPo implements Serializable {
    
    private Long id;
    /**
     * 币种
     */
    private String coinCode;
    /**
     * 利率
     */
    private String interestRate;
    /**
     * 赎回所需天数
     */
    private String redemptionDays;
    /**
     * 最少存入数量
     */
    private String minDepositAmt;
    /**
     * 最大存入数量
     */
    private String maxDepositAmt;
    /**
     * 一次最少提取收益数量
     */
    private String minWithdrawAmt;

    /**
     * 是否开启
     */
    private String isOpen;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 锁仓配置
     */
    private String lockPosition;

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
        this.coinCode = coinCode;
    }

    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public String getRedemptionDays() {
        return redemptionDays;
    }

    public void setRedemptionDays(String redemptionDays) {
        this.redemptionDays = redemptionDays;
    }

    public String getMinDepositAmt() {
        return minDepositAmt;
    }

    public void setMinDepositAmt(String minDepositAmt) {
        this.minDepositAmt = minDepositAmt;
    }

    public String getMinWithdrawAmt() {
        return minWithdrawAmt;
    }

    public void setMinWithdrawAmt(String minWithdrawAmt) {
        this.minWithdrawAmt = minWithdrawAmt;
    }


    public String getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(String isOpen) {
        this.isOpen = isOpen;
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

    public String getLockPosition() {
        return lockPosition;
    }

    public void setLockPosition(String lockPosition) {
        this.lockPosition = lockPosition;
    }

    public String getMaxDepositAmt() {
        return maxDepositAmt;
    }

    public void setMaxDepositAmt(String maxDepositAmt) {
        this.maxDepositAmt = maxDepositAmt;
    }
}

