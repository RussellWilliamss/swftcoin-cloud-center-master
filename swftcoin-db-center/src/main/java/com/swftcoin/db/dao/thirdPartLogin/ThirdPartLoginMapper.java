package com.swftcoin.db.dao.thirdPartLogin;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ThirdPartLoginMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ThirdPartLoginPO record);

    int insertSelective(ThirdPartLoginPO record);

    ThirdPartLoginPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ThirdPartLoginPO record);

    int updateByPrimaryKey(ThirdPartLoginPO record);
}