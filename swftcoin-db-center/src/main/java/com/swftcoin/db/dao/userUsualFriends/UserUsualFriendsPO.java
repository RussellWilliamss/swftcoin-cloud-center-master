package com.swftcoin.db.dao.userUsualFriends;

import java.util.Date;

public class UserUsualFriendsPO {
    private Long id;

    private String userNo;

    private String equipmentNo;

    private String usualFriends;

    private String remarks;

    private Date createTime;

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

    public String getEquipmentNo() {
        return equipmentNo;
    }

    public void setEquipmentNo(String equipmentNo) {
        this.equipmentNo = equipmentNo == null ? null : equipmentNo.trim();
    }

    public String getUsualFriends() {
        return usualFriends;
    }

    public void setUsualFriends(String usualFriends) {
        this.usualFriends = usualFriends == null ? null : usualFriends.trim();
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks == null ? null : remarks.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}