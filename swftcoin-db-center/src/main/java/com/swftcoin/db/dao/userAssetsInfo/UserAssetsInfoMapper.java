package com.swftcoin.db.dao.userAssetsInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAssetsInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserAssetsInfoPO record);

    int insertSelective(UserAssetsInfoPO record);

    UserAssetsInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserAssetsInfoPO record);

    int updateByPrimaryKey(UserAssetsInfoPO record);

    List<UserAssetsInfoPO> selectByUserNo(@Param("userNo") String userNo);

    UserAssetsInfoPO selectByUserNoAndCoin(@Param("userNo")String userNo, @Param("currencyType")String currencyType);

    int insertBatch(List<UserAssetsInfoPO> assetsList);

    List<UserAssetsInfoPO> selectByAddress(@Param("currencyAddress") String currencyAddress);

    UserAssetsInfoPO selectByParamsUnique(UserAssetsInfoExtPO infoVO);

    Page<UserAssetsInfoPO> selectByPage(UserAssetsInfoExtPO record);

    List<UserAssetsInfoPO> selectByList(UserAssetsInfoExtPO record);

    String selectAmtByCode(@Param("currencyType")String currencyType);
}