package com.swftcoin.db.dao.pettyCoinList;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface PettyCoinListMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PettyCoinListPO record);

    int insertSelective(PettyCoinListPO record);

    PettyCoinListPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PettyCoinListPO record);

    int updateByPrimaryKey(PettyCoinListPO record);

    PettyCoinListPO selectByContractAndNetwork(@Param("contract") String contract, @Param("mainNetwork") String mainNetwork);

    List<PettyCoinListPO> selectByParams(PettyCoinListExtPo pettyCoinListExtPo);
    List<PettyCoinListPO> groupBySymbol();


    PettyCoinListPO selectByContact(@Param("contract") String contract, @Param("mainNetwork") String mainNetwork);
}