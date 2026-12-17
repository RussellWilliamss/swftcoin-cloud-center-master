package com.swftcoin.db.dao.pettyCoinOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface PettyCoinOrderMapper {

    int insert(PettyCoinOrderPO record);

    int insertSelective(PettyCoinOrderPO record);

    PettyCoinOrderPO selectByFromHash(@Param("fromHash")String fromHash);

    int updateByPrimaryKey(PettyCoinOrderPO record);

    PettyCoinOrderPO selectByOrderId(PettyCoinOrderExtPo pettyCoinOrderExtPo);

    Page<PettyCoinOrderPO> selectByAddress(PettyCoinOrderExtPo pettyCoinOrderExtPo);

    Page<PettyCoinOrderPO> queryOrderDetails2(PettyCoinOrderExtPo po);

    Page<PettyCoinOrderPO> queryOrderDetails(PettyCoinOrderExtPo po);
}