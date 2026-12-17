package com.swftcoin.db.dao.interfaceMonitoring;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InterfaceMonitoringMapper {
    int deleteByPrimaryKey(Long id);

    int insert(InterfaceMonitoringPO record);

    int insertSelective(InterfaceMonitoringPO record);

    InterfaceMonitoringPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(InterfaceMonitoringPO record);

    int updateByPrimaryKey(InterfaceMonitoringPO record);
}