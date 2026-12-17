package com.swftcoin.db.dao.errorMessage;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ErrorMessageMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ErrorMessagePo record);

    int insertSelective(ErrorMessagePo record);

    ErrorMessagePo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ErrorMessagePo record);

    int updateByPrimaryKey(ErrorMessagePo record);
}