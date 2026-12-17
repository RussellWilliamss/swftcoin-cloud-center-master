package com.swftcoin.db.dao.userPrivate;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface UserPrivateMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserPrivatePO record);

    int insertSelective(UserPrivatePO record);

    UserPrivatePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserPrivatePO record);

    int updateByPrimaryKey(UserPrivatePO record);

    UserPrivatePO findByUserNo(@Param("userNo") String userNo);

    UserPrivatePO findByChannelId(@Param("channelId") String channelId);


}