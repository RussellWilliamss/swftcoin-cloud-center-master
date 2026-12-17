package com.swftcoin.db.dao.coinList;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CoinListMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinListPO record);

    int insertSelective(CoinListPO record);

    CoinListPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinListPO record);

    int updateByPrimaryKey(CoinListPO record);

    List<CoinListPO> selectByParams(CoinListExtPO coinListPO);

    CoinListPO selectByCoinCode(@Param("coinCode") String coinCode);

    List<CoinListPO> selectLikeCoinCode(CoinListExtPO coinListPO);

    CoinListPO selectByContactAndChainId(CoinListExtPO coinListPO);

    CoinListPO selectMainCode(@Param("mainNetwork") String mainNetwork);

    CoinListPO selectMainUSDT(@Param("mainNetwork") String mainNetwork);
    CoinListPO selectMainETH(@Param("mainNetwork") String mainNetwork);
}