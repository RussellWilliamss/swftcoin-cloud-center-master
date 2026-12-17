package com.swftcoin.db.dao.tokenTradeHis;

import lombok.Data;

import java.util.List;

@Data
public class TokenTradeHisExtPO extends TokenTradeHisPO {
    private Integer pageNum;

    private String orderBy = "create_time desc";

    private String tokenAddress;

    private List<String> tradeStatusListIn;

    private String createTimeStart;

    private String createTimeEnd;
}
