package com.swftcoin.db.dao.rewardStatus;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RewardStatusMapper {
    int deleteByPrimaryKey(Long id);

    int insert(RewardStatusPO record);

    int insertSelective(RewardStatusPO record);

    RewardStatusPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(RewardStatusPO record);

    int updateByPrimaryKey(RewardStatusPO record);

    RewardStatusPO selectByUserNo(@Param("userNo") String userNo);
}