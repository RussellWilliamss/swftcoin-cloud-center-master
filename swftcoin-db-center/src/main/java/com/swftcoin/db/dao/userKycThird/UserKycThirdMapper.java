package com.swftcoin.db.dao.userKycThird;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserKycThirdMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserKycThirdPO record);

    int insertSelective(UserKycThirdPO record);

    UserKycThirdPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserKycThirdPO record);

    int updateByPrimaryKey(UserKycThirdPO record);

    UserKycThirdPO selectByUserNo(@Param("userNo") String userNo);
}