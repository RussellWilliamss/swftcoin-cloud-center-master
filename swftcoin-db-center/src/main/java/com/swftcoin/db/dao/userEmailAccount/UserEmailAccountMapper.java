package com.swftcoin.db.dao.userEmailAccount;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserEmailAccountMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserEmailAccountPO record);

    int insertSelective(UserEmailAccountPO record);

    UserEmailAccountPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserEmailAccountPO record);

    int updateByPrimaryKey(UserEmailAccountPO record);

    List<UserEmailAccountPO> selectByUserNo(@Param("userNo") String userNo);
}