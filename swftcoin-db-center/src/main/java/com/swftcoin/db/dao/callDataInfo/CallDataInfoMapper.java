package com.swftcoin.db.dao.callDataInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CallDataInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CallDataInfoPO record);

    int insertSelective(CallDataInfoPO record);

    CallDataInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CallDataInfoPO record);

    int updateByPrimaryKey(CallDataInfoPO record);

    CallDataInfoPO selectByOrderId(@Param("orderId") String orderId);

    List<CallDataInfoPO> selectByParams(CallDataInfoExtPO po);

}