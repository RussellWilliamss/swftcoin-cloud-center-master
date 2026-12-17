package com.swftcoin.db.dao.purchaseOrder;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PurchaseOrderMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(PurchaseOrderPO record);

    int insertSelective(PurchaseOrderPO record);

    PurchaseOrderPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(PurchaseOrderPO record);

    int updateByPrimaryKey(PurchaseOrderPO record);

    List<PurchaseOrderPO> selectByRuleId(@Param("ruleId") String ruleId);

    List<PurchaseOrderPO> selectByParams(PurchaseOrderExtPO purchaseOrderExtPO);
}