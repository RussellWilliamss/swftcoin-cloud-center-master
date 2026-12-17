package com.swftcoin.db.dao.repaymentOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RepaymentOrderMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(RepaymentOrderPO record);

    int insertSelective(RepaymentOrderPO record);

    RepaymentOrderPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(RepaymentOrderPO record);

    int updateByPrimaryKey(RepaymentOrderPO record);

    List<RepaymentOrderPO> selectByOrderId(@Param("orderId") String orderId);

    Page<RepaymentOrderPO> selectByParamsPage(RepaymentOrderExtPO repaymentOrderExtPO);

}