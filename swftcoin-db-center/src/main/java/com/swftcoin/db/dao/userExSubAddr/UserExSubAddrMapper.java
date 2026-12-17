package com.swftcoin.db.dao.userExSubAddr;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserExSubAddrMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserExSubAddrPO record);

    int insertSelective(UserExSubAddrPO record);

    UserExSubAddrPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserExSubAddrPO record);

    int updateByPrimaryKey(UserExSubAddrPO record);

    List<UserExSubAddrPO> selectByParams(UserExSubAddrExtPO userExSubAddrExtPO);

}