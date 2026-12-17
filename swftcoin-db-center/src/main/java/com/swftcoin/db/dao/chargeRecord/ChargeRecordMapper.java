package com.swftcoin.db.dao.chargeRecord;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChargeRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ChargeRecordPO record);

    int insertSelective(ChargeRecordPO record);

    ChargeRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ChargeRecordPO record);

    int updateByPrimaryKey(ChargeRecordPO record);
}