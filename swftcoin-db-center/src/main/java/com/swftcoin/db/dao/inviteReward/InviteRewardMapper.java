package com.swftcoin.db.dao.inviteReward;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface InviteRewardMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(InviteRewardPO record);

    int insertSelective(InviteRewardPO record);

    InviteRewardPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(InviteRewardPO record);

    int updateByPrimaryKey(InviteRewardPO record);

    List<InviteRewardPO> selectByParams(InviteRewardExtPO record);
}