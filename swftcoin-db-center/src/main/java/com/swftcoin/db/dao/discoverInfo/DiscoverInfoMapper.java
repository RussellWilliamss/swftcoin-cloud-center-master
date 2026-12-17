package com.swftcoin.db.dao.discoverInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DiscoverInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(DiscoverInfoPO record);

    int insertSelective(DiscoverInfoPO record);

    DiscoverInfoPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(DiscoverInfoPO record);

    int updateByPrimaryKeyWithBLOBs(DiscoverInfoPO record);

    int updateByPrimaryKey(DiscoverInfoPO record);

    Page<DiscoverInfoPO> selectByPage(DiscoverInfoExtPO record);

    List<DiscoverInfoPO> selectByList(DiscoverInfoExtPO record);

}