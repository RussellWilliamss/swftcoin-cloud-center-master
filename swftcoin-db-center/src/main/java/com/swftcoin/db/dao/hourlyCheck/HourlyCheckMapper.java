package com.swftcoin.db.dao.hourlyCheck;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HourlyCheckMapper {
    int deleteByPrimaryKey(Long id);

    int insert(HourlyCheckPO record);

    int insertSelective(HourlyCheckPO record);

    HourlyCheckPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(HourlyCheckPO record);

    int updateByPrimaryKeyWithBLOBs(HourlyCheckPO record);

    int updateByPrimaryKey(HourlyCheckPO record);
}