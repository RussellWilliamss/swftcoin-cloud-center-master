package com.swftcoin.db.dao.userKyc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserKycMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserKycPO record);

    int insertSelective(UserKycPO record);

    UserKycPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserKycPO record);

    int updateByPrimaryKey(UserKycPO record);

    UserKycPO selectByUserNo(@Param("userNo") String userNo);
}