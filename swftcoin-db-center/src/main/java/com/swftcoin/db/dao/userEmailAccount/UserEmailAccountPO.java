package com.swftcoin.db.dao.userEmailAccount;

import java.util.Date;

public class UserEmailAccountPO {
    private Long id;

    private String userNo;

    private String realUserNo;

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

    public String getRealUserNo() {
        return realUserNo;
    }

    public void setRealUserNo(String realUserNo) {
        this.realUserNo = realUserNo == null ? null : realUserNo.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}