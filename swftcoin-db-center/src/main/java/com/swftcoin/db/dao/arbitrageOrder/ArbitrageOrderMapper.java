package com.swftcoin.db.dao.arbitrageOrder;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArbitrageOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ArbitrageOrderPO record);

    int insertSelective(ArbitrageOrderPO record);

    ArbitrageOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ArbitrageOrderPO record);

    int updateByPrimaryKey(ArbitrageOrderPO record);

    List<ArbitrageOrderPO> selectByRelateOrderId(@Param("relateOrderId") String orderId);

}