package com.swftcoin.db.dao.stakingConfig;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.stakingOrder.StakingOrderExtPO;
import com.swftcoin.db.dao.stakingOrder.StakingOrderPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StakingConfigMapper {
    int deleteByPrimaryKey(Long id);

    int insert(StakingConfigPo record);

    int insertSelective(StakingConfigPo record);

    StakingConfigPo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(StakingConfigPo record);

    int updateByPrimaryKey(StakingConfigPo record);

    List<StakingConfigPo> selectByParams(StakingConfigExtPo stakingOrderExtPO);

    Page<StakingConfigPo> selectByParamsPage(StakingConfigExtPo stakingOrderExtPO);
}
