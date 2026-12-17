package com.swftcoin.db.dao.arbitrageLiquid;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArbitrageLiquidMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ArbitrageLiquidPO record);

    int insertSelective(ArbitrageLiquidPO record);

    ArbitrageLiquidPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ArbitrageLiquidPO record);

    int updateByPrimaryKey(ArbitrageLiquidPO record);
}