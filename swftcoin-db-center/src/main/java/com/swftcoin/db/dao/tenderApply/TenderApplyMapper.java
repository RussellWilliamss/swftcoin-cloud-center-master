package com.swftcoin.db.dao.tenderApply;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TenderApplyMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TenderApplyPO record);

    int insertSelective(TenderApplyPO record);

    TenderApplyPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TenderApplyPO record);

    int updateByPrimaryKey(TenderApplyPO record);
}