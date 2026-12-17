package com.swftcoin.db.dao.projectCoinList;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProjectCoinListMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ProjectCoinListPO record);

    int insertSelective(ProjectCoinListPO record);

    ProjectCoinListPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ProjectCoinListPO record);

    int updateByPrimaryKey(ProjectCoinListPO record);
}