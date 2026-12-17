package com.swftcoin.db.dao.coinListWallet;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CoinListWalletMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinListWalletPO record);

    int insertSelective(CoinListWalletPO record);

    CoinListWalletPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinListWalletPO record);

    int updateByPrimaryKey(CoinListWalletPO record);

    List<CoinListWalletPO> selectByMainNetword(@Param("mainNetwork") String mainNetwork);

}