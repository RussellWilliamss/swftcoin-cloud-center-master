package com.swftcoin.db.dao.hourlyCheck;

import java.util.Date;

public class HourlyCheckPO {
    private Long id;

    private String batchNo;

    private String coinCode;

    private String chainAmt;

    private String dbAmt;

    private String baseAmt;

    private String coldAmt;

    private String ownBaseAmt;

    private String ownPlatformAmt;

    private String exTotalAmt;

    private String profitAmt;

    private String hourlyProfitAmt;

    private String totalProfitAmt;

    private Date createTime;

    private String memo;

    private String loanDeductAmt;

    private String loanSendAmt;

    private String totalAssets;

    private String exDetailsAmt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo == null ? null : batchNo.trim();
    }

    public String getCoinCode() {
        return coinCode;
    }

    public void setCoinCode(String coinCode) {
        this.coinCode = coinCode == null ? null : coinCode.trim();
    }

    public String getChainAmt() {
        return chainAmt;
    }

    public void setChainAmt(String chainAmt) {
        this.chainAmt = chainAmt == null ? null : chainAmt.trim();
    }

    public String getDbAmt() {
        return dbAmt;
    }

    public void setDbAmt(String dbAmt) {
        this.dbAmt = dbAmt == null ? null : dbAmt.trim();
    }

    public String getBaseAmt() {
        return baseAmt;
    }

    public void setBaseAmt(String baseAmt) {
        this.baseAmt = baseAmt == null ? null : baseAmt.trim();
    }

    public String getColdAmt() {
        return coldAmt;
    }

    public void setColdAmt(String coldAmt) {
        this.coldAmt = coldAmt == null ? null : coldAmt.trim();
    }

    public String getOwnBaseAmt() {
        return ownBaseAmt;
    }

    public void setOwnBaseAmt(String ownBaseAmt) {
        this.ownBaseAmt = ownBaseAmt == null ? null : ownBaseAmt.trim();
    }

    public String getOwnPlatformAmt() {
        return ownPlatformAmt;
    }

    public void setOwnPlatformAmt(String ownPlatformAmt) {
        this.ownPlatformAmt = ownPlatformAmt == null ? null : ownPlatformAmt.trim();
    }

    public String getExTotalAmt() {
        return exTotalAmt;
    }

    public void setExTotalAmt(String exTotalAmt) {
        this.exTotalAmt = exTotalAmt == null ? null : exTotalAmt.trim();
    }

    public String getProfitAmt() {
        return profitAmt;
    }

    public void setProfitAmt(String profitAmt) {
        this.profitAmt = profitAmt == null ? null : profitAmt.trim();
    }

    public String getHourlyProfitAmt() {
        return hourlyProfitAmt;
    }

    public void setHourlyProfitAmt(String hourlyProfitAmt) {
        this.hourlyProfitAmt = hourlyProfitAmt == null ? null : hourlyProfitAmt.trim();
    }

    public String getTotalProfitAmt() {
        return totalProfitAmt;
    }

    public void setTotalProfitAmt(String totalProfitAmt) {
        this.totalProfitAmt = totalProfitAmt == null ? null : totalProfitAmt.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo == null ? null : memo.trim();
    }

    public String getLoanDeductAmt() {
        return loanDeductAmt;
    }

    public void setLoanDeductAmt(String loanDeductAmt) {
        this.loanDeductAmt = loanDeductAmt == null ? null : loanDeductAmt.trim();
    }

    public String getLoanSendAmt() {
        return loanSendAmt;
    }

    public void setLoanSendAmt(String loanSendAmt) {
        this.loanSendAmt = loanSendAmt == null ? null : loanSendAmt.trim();
    }

    public String getTotalAssets() {
        return totalAssets;
    }

    public void setTotalAssets(String totalAssets) {
        this.totalAssets = totalAssets == null ? null : totalAssets.trim();
    }

    public String getExDetailsAmt() {
        return exDetailsAmt;
    }

    public void setExDetailsAmt(String exDetailsAmt) {
        this.exDetailsAmt = exDetailsAmt == null ? null : exDetailsAmt.trim();
    }
}