package com.swftcoin.db.dao.userAccountThird;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAccountThirdMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserAccountThirdPO record);

    int insertSelective(UserAccountThirdPO record);

    UserAccountThirdPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserAccountThirdPO record);

    int updateByPrimaryKey(UserAccountThirdPO record);

    UserAccountThirdPO findByUserNo(@Param("userNo") String walletAddress);

    List<UserAccountThirdPO> selectByParams(UserAccountThirdPO po);

}