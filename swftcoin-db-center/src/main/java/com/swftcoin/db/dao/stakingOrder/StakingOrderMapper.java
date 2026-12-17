package com.swftcoin.db.dao.stakingOrder;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.swftNftOrder.SwftNftOrderPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StakingOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(StakingOrderPO record);

    int insertSelective(StakingOrderPO record);

    StakingOrderPO selectByPrimaryKey(Long id);

    StakingOrderPO selectByOrderId(String orderId);

    int updateByPrimaryKeySelective(StakingOrderPO record);

    int updateByPrimaryKey(StakingOrderPO record);

    List<StakingOrderPO> selectByParams(StakingOrderExtPO stakingOrderExtPO);

    Page<StakingOrderPO> selectByParamsPage(StakingOrderExtPO stakingOrderExtPO);

    String totalDepositAmtByCoinCode(@Param("coinCode") String coinCode,  @Param("redemptionDays")String redemptionDays);

    String totalRevenueAmtByCoinCode(@Param("coinCode") String coinCode,  @Param("redemptionDays")String redemptionDays);

    String totalDepositAmtByAddress(@Param("address") String address);

    List<StakingOrderPO> selectLikeByHash (@Param("hash")String hash);

    List<StakingOrderPO> queryPositionList (StakingOrderExtPO stakingOrderExtPO);
}
