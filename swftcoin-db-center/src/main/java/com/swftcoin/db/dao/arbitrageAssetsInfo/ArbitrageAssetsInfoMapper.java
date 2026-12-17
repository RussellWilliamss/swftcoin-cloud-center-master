package com.swftcoin.db.dao.arbitrageAssetsInfo;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArbitrageAssetsInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ArbitrageAssetsInfoPO record);

    int insertSelective(ArbitrageAssetsInfoPO record);

    ArbitrageAssetsInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ArbitrageAssetsInfoPO record);

    int updateByPrimaryKey(ArbitrageAssetsInfoPO record);

    ArbitrageAssetsInfoPO selectByParamsUnique(ArbitrageAssetsInfoExtPO po);
}