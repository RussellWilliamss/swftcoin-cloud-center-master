package com.swftcoin.db.dao.limitRemoveOrder;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.limitCoinOrder.LimitCoinOrderExtPO;
import com.swftcoin.db.dao.limitCoinOrder.LimitCoinOrderPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LimitRemoveOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(LimitRemoveOrderPO record);

    int insertSelective(LimitRemoveOrderPO record);

    LimitRemoveOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(LimitRemoveOrderPO record);

    int updateByPrimaryKey(LimitRemoveOrderPO record);

    Page<LimitRemoveOrderPO> selectLimitedRemoveTradeV3(LimitRemoveOrderExtPO record);
}