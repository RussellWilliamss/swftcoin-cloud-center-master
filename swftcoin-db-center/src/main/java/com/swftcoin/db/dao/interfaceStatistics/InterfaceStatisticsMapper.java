package com.swftcoin.db.dao.interfaceStatistics;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InterfaceStatisticsMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(InterfaceStatisticsPO record);

    int insertSelective(InterfaceStatisticsPO record);

    InterfaceStatisticsPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(InterfaceStatisticsPO record);

    int updateByPrimaryKey(InterfaceStatisticsPO record);

    InterfaceStatisticsPO selectOneByParams(InterfaceStatisticsExtPO params);

}