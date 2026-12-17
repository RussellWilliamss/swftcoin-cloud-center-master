/*
 * Copyright (C) 2021 Baidu, Inc. All Rights Reserved.
 */
package com.swftcoin.infrastructure.common;

public enum ReasonEnum {
    REASONCNONE("手持证件不正确","one"),
    REASONCNTWO("照片不清晰","two"),
    REASONCNTHREE("照片有遮挡","three"),
    REASONCNFOUR("未满18周岁","four"),
    REASONCNFIVE("信息不一致","five"),
    REASONCNSIX("视频上传不正确","six"),
    REASONCNSEVEN("暂不支持该国家","seven"),
    REASONCNEIGHT("身份日期已过期","eight"),
    REASONENONE("Please hold your ID while taking the photo","enone"),
    REASONENTWO("Picture uploaded is not clear","entwo"),
    REASONENTHREE("Picture is covered","enthree"),
    REASONENFOUR("Must be over 18","enfour"),
    REASONENFIVE("Inconsistent information","enfive"),
    REASONENSIX("Video uploaded is not consistent with the information provided","ensix"),
    REASONENSEVEN("Sorry, the country is not supported at the moment","enseven"),
    REASONENEIGHT("Your ID is expired","eneight");

    private String reason;
    private String number;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    ReasonEnum(String reason, String number) {
        this.reason = reason;
        this.number = number;
    }

    @Override
    public String toString() {
        return "ReasonEnum{" +
                "reason='" + reason + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}
