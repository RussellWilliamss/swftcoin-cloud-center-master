package com.swftcoin.db.dao.temporaryWallet;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TemporaryWalletMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TemporaryWalletPO record);

    int insertSelective(TemporaryWalletPO record);

    TemporaryWalletPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TemporaryWalletPO record);

    int updateByPrimaryKey(TemporaryWalletPO record);
}