package com.swftcoin.db.dao.userAccountExSub;

import lombok.Data;

@Data
public class UserAccountExSubExtPO extends UserAccountExSubPO{
    private Integer pageNo = 1;

    private Integer pageSize = 10;

    private boolean userNoNotNull;
    private boolean userNoNotEmpty;


    public Integer getPageNo() {
        return pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
