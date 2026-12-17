package com.swftcoin.db.dao.userTxRecordCopy;

import lombok.Data;

import java.util.List;

@Data
public class UserTxRecordCopyExtPO extends UserTxRecordCopyPO{
    private List<String> txStatusListIn;
    private List<String> tradeTypeListIn;


    private String orderBy = "id asc";

    private List<String> tradeTypeList;

    private String minCreateTime;

    private String maxCreateTime;
}
