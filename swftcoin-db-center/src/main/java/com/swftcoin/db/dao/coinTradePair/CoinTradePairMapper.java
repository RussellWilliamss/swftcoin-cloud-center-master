package com.swftcoin.db.dao.coinTradePair;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CoinTradePairMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinTradePairPO record);

    int insertSelective(CoinTradePairPO record);

    CoinTradePairPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinTradePairPO record);

    int updateByPrimaryKeyWithBLOBs(CoinTradePairPO record);

    int updateByPrimaryKey(CoinTradePairPO record);

    CoinTradePairPO selectByCoin(CoinTradePairExtPO po);
}