package com.swftcoin.db.dao.webSubscribe;

import java.util.Date;

public class WebSubscribePO {
    private Long id;

    private String email;

    private String status;

    private Date createTime;

    private String subscribe_type;

    private String content;

    public WebSubscribePO(String email, String status, String subscribe_type) {
        this.subscribe_type = subscribe_type;
        this.email = email;
        this.status = status;

    }

    public WebSubscribePO(Long id, String email, String status, Date createTime, String subscribe_type, String content) {
        this.id = id;
        this.email = email;
        this.status = status;
        this.createTime = createTime;
        this.subscribe_type = subscribe_type;
        this.content = content;
    }

    public WebSubscribePO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getSubscribe_type() {
        return subscribe_type;
    }

    public void setType(String subscribe_type) {
        this.subscribe_type = subscribe_type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}