package com.swftcoin.db.dao.userAssetsInfoAddress1;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAssetsInfoAddress1Mapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserAssetsInfoAddress1PO record);

    int insertSelective(UserAssetsInfoAddress1PO record);

    UserAssetsInfoAddress1PO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserAssetsInfoAddress1PO record);

    int updateByPrimaryKey(UserAssetsInfoAddress1PO record);

    List<UserAssetsInfoAddress1PO> selectByList(UserAssetsInfoAddress1ExtPO record);

    String selectAmtByCode(@Param("currencyType")String currencyType);

}