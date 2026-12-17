package com.swftcoin.db.dao.assetsCmcInfo;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AssetsCmcInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(AssetsCmcInfoPO record);

    int insertSelective(AssetsCmcInfoPO record);

    AssetsCmcInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(AssetsCmcInfoPO record);

    int updateByPrimaryKey(AssetsCmcInfoPO record);

    int insertBatch(List<AssetsCmcInfoPO> list);

    List<AssetsCmcInfoPO> selectAll();


    List<AssetsCmcInfoPO> selectByCurrencyList(List<String> currencyTypeList);

}