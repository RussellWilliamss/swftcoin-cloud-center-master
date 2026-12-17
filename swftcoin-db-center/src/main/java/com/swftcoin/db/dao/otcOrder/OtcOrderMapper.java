package com.swftcoin.db.dao.otcOrder;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OtcOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OtcOrderPO record);

    int insertSelective(OtcOrderPO record);

    OtcOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OtcOrderPO record);

    int updateByPrimaryKey(OtcOrderPO record);
}