package com.swftcoin.db.dao.otcPromiseConfig;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OtcPromiseConfigMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OtcPromiseConfigPO record);

    int insertSelective(OtcPromiseConfigPO record);

    OtcPromiseConfigPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OtcPromiseConfigPO record);

    int updateByPrimaryKey(OtcPromiseConfigPO record);
}