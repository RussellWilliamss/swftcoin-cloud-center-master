package com.swftcoin.db.dao.eosDepositRecord;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EosDepositRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(EosDepositRecordPO record);

    int insertSelective(EosDepositRecordPO record);

    EosDepositRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(EosDepositRecordPO record);

    int updateByPrimaryKey(EosDepositRecordPO record);
}