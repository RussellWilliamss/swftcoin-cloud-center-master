package com.swftcoin.db.dao.stakingTxRecord;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.stakingConfig.StakingConfigExtPo;
import com.swftcoin.db.dao.stakingConfig.StakingConfigPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StakingTxRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(StakingTxRecordPo record);

    int insertSelective(StakingTxRecordPo record);

    StakingTxRecordPo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(StakingTxRecordPo record);

    int updateByPrimaryKey(StakingTxRecordPo record);

    List<StakingTxRecordPo> selectByParams(StakingTxRecordExtPo stakingOrderExtPO);

    Page<StakingTxRecordPo> selectByParamsPage(StakingTxRecordExtPo stakingOrderExtPO);

    List<StakingTxRecordPo> selectByCreatTime(StakingTxRecordPo stakingTxRecordPo);

    List<StakingTxRecordPo> selectUserReward();

    String selectVoteReward();
}
