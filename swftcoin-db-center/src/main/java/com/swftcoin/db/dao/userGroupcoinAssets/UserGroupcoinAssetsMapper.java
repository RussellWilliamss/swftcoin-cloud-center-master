package com.swftcoin.db.dao.userGroupcoinAssets;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserGroupcoinAssetsMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(UserGroupcoinAssetsPO record);

    int insertSelective(UserGroupcoinAssetsPO record);

    UserGroupcoinAssetsPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(UserGroupcoinAssetsPO record);

    int updateByPrimaryKey(UserGroupcoinAssetsPO record);

    Page<UserGroupcoinAssetsPO> selectByPage(UserGroupcoinAssetsExtPO record);

    List<UserGroupcoinAssetsPO> selectByList(UserGroupcoinAssetsExtPO record);

}