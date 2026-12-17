package com.swftcoin.db.dao.userAccount;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAccountMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserAccountPO record);

    int insertSelective(UserAccountPO record);

    UserAccountPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserAccountPO record);

    int updateByPrimaryKey(UserAccountPO record);

    UserAccountPO selectByUserNo(@Param("userNo") String userNo);

    List<UserAccountPO> findByBalckList();

    UserAccountPO selectByEmail(@Param("email")String email);

    UserAccountPO selectByTelephone(@Param("telephone")String telephone);

    List<UserAccountPO> selectByParams(UserAccountExtPO userAccountExtPO);
}