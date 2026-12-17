package com.swftcoin.db.dao.stakingAddress;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StakingAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(StakingAddressPo record);

    StakingAddressPo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(StakingAddressPo record);

    int updateByPrimaryKey(StakingAddressPo record);

    List<StakingAddressPo> selectByParams(StakingAddressExtPo stakingOrderExtPO);

    Page<StakingAddressPo> selectByParamsPage(StakingAddressExtPo stakingOrderExtPO);

}
