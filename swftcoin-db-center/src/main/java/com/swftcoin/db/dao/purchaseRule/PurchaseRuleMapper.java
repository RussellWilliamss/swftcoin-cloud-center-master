package com.swftcoin.db.dao.purchaseRule;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PurchaseRuleMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(PurchaseRulePO record);

    int insertSelective(PurchaseRulePO record);

    PurchaseRulePO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(PurchaseRulePO record);

    int updateByPrimaryKey(PurchaseRulePO record);

    List<PurchaseRulePO> selectByIsShow(@Param("isShow") String flagY);

    PurchaseRulePO selectByCoinCode(@Param("coinCode") String coinCode);
}