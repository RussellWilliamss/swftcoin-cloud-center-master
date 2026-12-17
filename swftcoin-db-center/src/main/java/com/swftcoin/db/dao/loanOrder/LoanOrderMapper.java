package com.swftcoin.db.dao.loanOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LoanOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(LoanOrderPO record);

    int insertSelective(LoanOrderPO record);

    LoanOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(LoanOrderPO record);

    int updateByPrimaryKey(LoanOrderPO record);

    LoanOrderPO selectByOrderId(@Param("orderId") String orderId);

    Page<LoanOrderPO> selectByParamsPage(LoanOrderExtPO loanOrderExtPO);

}