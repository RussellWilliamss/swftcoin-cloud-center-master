package com.swftcoin.db.dao.coinList;

import lombok.Data;

import java.util.List;

@Data
public class CoinListExtPO extends CoinListPO{

    private List<String> coinCodeNotIn;

    private String orderBy = "score";

    private List<String> coinCodeIn;


}
