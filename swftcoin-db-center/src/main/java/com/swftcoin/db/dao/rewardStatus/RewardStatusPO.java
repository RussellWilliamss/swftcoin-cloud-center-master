package com.swftcoin.db.dao.rewardStatus;

public class RewardStatusPO {
    private Long id;

    private String userNo;

    private String c1;

    private String c2;

    private String c3;

    private String c1Prize;

    private String c2Prize;

    private String c3Prize;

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

    public String getC1() {
        return c1;
    }

    public void setC1(String c1) {
        this.c1 = c1 == null ? null : c1.trim();
    }

    public String getC2() {
        return c2;
    }

    public void setC2(String c2) {
        this.c2 = c2 == null ? null : c2.trim();
    }

    public String getC3() {
        return c3;
    }

    public void setC3(String c3) {
        this.c3 = c3 == null ? null : c3.trim();
    }

    public String getC1Prize() {
        return c1Prize;
    }

    public void setC1Prize(String c1Prize) {
        this.c1Prize = c1Prize == null ? null : c1Prize.trim();
    }

    public String getC2Prize() {
        return c2Prize;
    }

    public void setC2Prize(String c2Prize) {
        this.c2Prize = c2Prize == null ? null : c2Prize.trim();
    }

    public String getC3Prize() {
        return c3Prize;
    }

    public void setC3Prize(String c3Prize) {
        this.c3Prize = c3Prize == null ? null : c3Prize.trim();
    }
}