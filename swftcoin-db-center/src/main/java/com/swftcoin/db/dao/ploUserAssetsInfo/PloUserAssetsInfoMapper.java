package com.swftcoin.db.dao.ploUserAssetsInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PloUserAssetsInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PloUserAssetsInfoPO record);

    int insertSelective(PloUserAssetsInfoPO record);

    PloUserAssetsInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PloUserAssetsInfoPO record);

    int updateByPrimaryKey(PloUserAssetsInfoPO record);

    List<PloUserAssetsInfoPO> selectByCurrencyAddress(@Param("currencyAddress") String address);

    PloUserAssetsInfoPO selectByParamsUnique(PloUserAssetsInfoPO infoVO);
}