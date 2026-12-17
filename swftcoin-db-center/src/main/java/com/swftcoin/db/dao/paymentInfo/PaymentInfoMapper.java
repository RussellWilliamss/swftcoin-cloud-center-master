package com.swftcoin.db.dao.paymentInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PaymentInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(PaymentInfoPO record);

    int insertSelective(PaymentInfoPO record);

    PaymentInfoPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(PaymentInfoPO record);

    int updateByPrimaryKey(PaymentInfoPO record);

    List<PaymentInfoPO> selectByPayId(@Param("payId") String payId);

    List<PaymentInfoPO> selectByParams(PaymentInfoExtPO paymentInfoExtPO);

}