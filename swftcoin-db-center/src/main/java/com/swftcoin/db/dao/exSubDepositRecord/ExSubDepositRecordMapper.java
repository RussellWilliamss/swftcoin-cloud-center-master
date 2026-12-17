package com.swftcoin.db.dao.exSubDepositRecord;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ExSubDepositRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ExSubDepositRecordPO record);

    int insertSelective(ExSubDepositRecordPO record);

    ExSubDepositRecordPO selectByPrimaryKey(Long id);

    List<ExSubDepositRecordPO> selectByOrderIdList(ExSubDepositRecordExtPO exSubDepositRecordExtPO);

    int updateByPrimaryKeySelective(ExSubDepositRecordPO record);

    int updateByPrimaryKey(ExSubDepositRecordPO record);

    ExSubDepositRecordPO selectByTxId(String txId);

    ExSubDepositRecordPO selectBySubAddr(String subAddr);
}