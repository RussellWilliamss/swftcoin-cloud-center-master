package com.swftcoin.db.dao.userUsualFriends;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserUsualFriendsMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserUsualFriendsPO record);

    int insertSelective(UserUsualFriendsPO record);

    UserUsualFriendsPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserUsualFriendsPO record);

    int updateByPrimaryKey(UserUsualFriendsPO record);

    List<UserUsualFriendsPO> selectByUserNo(@Param("userNo") String userNo);

    List<UserUsualFriendsPO> selectByParams(UserUsualFriendsExtPO vo);
}