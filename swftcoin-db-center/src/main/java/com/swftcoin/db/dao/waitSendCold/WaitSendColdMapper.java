package com.swftcoin.db.dao.waitSendCold;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WaitSendColdMapper {
    int deleteByPrimaryKey(Long id);

    int insert(WaitSendColdPO record);

    int insertSelective(WaitSendColdPO record);

    WaitSendColdPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(WaitSendColdPO record);

    int updateByPrimaryKey(WaitSendColdPO record);
}