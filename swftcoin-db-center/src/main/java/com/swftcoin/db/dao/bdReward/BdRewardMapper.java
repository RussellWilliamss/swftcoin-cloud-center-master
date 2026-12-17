package com.swftcoin.db.dao.bdReward;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BdRewardMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(BdRewardPO record);

    int insertSelective(BdRewardPO record);

    BdRewardPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(BdRewardPO record);

    int updateByPrimaryKey(BdRewardPO record);

    List<BdRewardPO> selectByParams(BdRewardExtPO bdRewardExtPO);
}