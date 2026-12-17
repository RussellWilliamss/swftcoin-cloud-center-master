package com.swftcoin.db.dao.tokenHolder;

import lombok.Data;

@Data
public class TokenHolderExtPO extends TokenHolderPO {
    private Integer pageNum;

    private String orderBy = "holder_amount desc";
}
