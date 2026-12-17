package com.swftcoin.db.dao.userKyc;

import java.util.Date;

public class UserKycPO {
    private Long id;

    private String userNo;

    private String realUserNo;

    private String nationality;

    private String idType;

    private String idCard;

    private String overleafPng;

    private String frontPng;

    private String holdPng;

    private Date creatTime;

    private String video;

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

    public String getRealUserNo() {
        return realUserNo;
    }

    public void setRealUserNo(String realUserNo) {
        this.realUserNo = realUserNo == null ? null : realUserNo.trim();
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality == null ? null : nationality.trim();
    }

    public String getIdType() {
        return idType;
    }

    public void setIdType(String idType) {
        this.idType = idType == null ? null : idType.trim();
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard == null ? null : idCard.trim();
    }

    public String getOverleafPng() {
        return overleafPng;
    }

    public void setOverleafPng(String overleafPng) {
        this.overleafPng = overleafPng == null ? null : overleafPng.trim();
    }

    public String getFrontPng() {
        return frontPng;
    }

    public void setFrontPng(String frontPng) {
        this.frontPng = frontPng == null ? null : frontPng.trim();
    }

    public String getHoldPng() {
        return holdPng;
    }

    public void setHoldPng(String holdPng) {
        this.holdPng = holdPng == null ? null : holdPng.trim();
    }

    public Date getCreatTime() {
        return creatTime;
    }

    public void setCreatTime(Date creatTime) {
        this.creatTime = creatTime;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video == null ? null : video.trim();
    }
}