package com.swftcoin.db.dao.orderFeeInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface OrderFeeInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OrderFeeInfoPO record);

    int insertSelective(OrderFeeInfoPO record);

    OrderFeeInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OrderFeeInfoPO record);

    int updateByPrimaryKey(OrderFeeInfoPO record);

    OrderFeeInfoPO selectByOrderId(@Param("orderId")String orderId, @Param("system")String system, @Param("feeType")String feeType);

    OrderFeeInfoPO selectByOrderIdAndFeeType(@Param("orderId")String orderId, @Param("feeType")String feeType);

    OrderFeeInfoPO selectBySerialId(@Param("serialId") String serialId);

    List<OrderFeeInfoPO> selectByDetail(@Param("detail") String detail);

    List<OrderFeeInfoPO> selectByOrderIdListAndDetail(@Param("orderIdList") ArrayList<String> orderIdList, @Param("detail") String detail);

}