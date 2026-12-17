package com.swftcoin.db.dao.limitCoinOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LimitCoinOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(LimitCoinOrderPO record);

    int insertSelective(LimitCoinOrderPO record);

    LimitCoinOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(LimitCoinOrderPO record);

    int updateByPrimaryKey(LimitCoinOrderPO record);

    List<LimitCoinOrderPO> selectByParams(LimitCoinOrderExtPO record);

    LimitCoinOrderPO selectByOrderId(@Param("orderId") String orderId);

    Page<LimitCoinOrderPO> selectByParamsPage(LimitCoinOrderExtPO record);

    Page<LimitCoinOrderPO> selectLimitedTradeV3(LimitCoinOrderExtPO record);

}