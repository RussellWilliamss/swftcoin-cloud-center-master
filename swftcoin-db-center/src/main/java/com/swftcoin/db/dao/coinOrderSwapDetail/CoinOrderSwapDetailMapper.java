package com.swftcoin.db.dao.coinOrderSwapDetail;

public interface CoinOrderSwapDetailMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinOrderSwapDetailPO record);

    int insertSelective(CoinOrderSwapDetailPO record);

    CoinOrderSwapDetailPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinOrderSwapDetailPO record);

    int updateByPrimaryKey(CoinOrderSwapDetailPO record);
}