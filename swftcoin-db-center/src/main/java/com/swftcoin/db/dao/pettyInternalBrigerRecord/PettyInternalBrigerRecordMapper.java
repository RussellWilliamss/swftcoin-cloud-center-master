package com.swftcoin.db.dao.pettyInternalBrigerRecord;

import org.apache.ibatis.annotations.Mapper;



@Mapper
public interface PettyInternalBrigerRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PettyInternalBrigerRecordPO record);

    int insertSelective(PettyInternalBrigerRecordPO record);

    PettyInternalBrigerRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PettyInternalBrigerRecordPO record);

    int updateByPrimaryKey(PettyInternalBrigerRecordPO record);

}