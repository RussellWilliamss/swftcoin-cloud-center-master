package com.swftcoin.db.dao.tokenActivity;

import lombok.Data;

import java.util.List;

@Data
public class TokenActivityExtPO extends TokenActivityPO{
    private String tokenSymbol;

    private String tokenName;

    private String imageUrl;

    private List<String> statusListIn;

    private String orderBy = "id desc";
}