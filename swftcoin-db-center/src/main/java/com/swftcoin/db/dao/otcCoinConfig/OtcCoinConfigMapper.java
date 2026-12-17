package com.swftcoin.db.dao.otcCoinConfig;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OtcCoinConfigMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OtcCoinConfigPO record);

    int insertSelective(OtcCoinConfigPO record);

    OtcCoinConfigPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OtcCoinConfigPO record);

    int updateByPrimaryKey(OtcCoinConfigPO record);
}