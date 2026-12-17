package com.swftcoin.db.dao.coinOrderCopy;

import lombok.Data;

import java.util.List;

@Data
public class CoinOrderCopyExtPO extends CoinOrderCopyPO {

    private Integer pageNum;
    private String orderBy = "create_time desc";
    private String flag;
    private List<String> detailStateListIn;
    private String queryTime;

}
