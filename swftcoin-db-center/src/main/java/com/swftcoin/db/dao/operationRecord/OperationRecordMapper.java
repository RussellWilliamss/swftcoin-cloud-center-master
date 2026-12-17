package com.swftcoin.db.dao.operationRecord;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OperationRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OperationRecordPO record);

    int insertSelective(OperationRecordPO record);

    OperationRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OperationRecordPO record);

    int updateByPrimaryKey(OperationRecordPO record);
}