package com.swftcoin.db.dao.otcPromiseUser;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OtcPromiseUserMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OtcPromiseUserPO record);

    int insertSelective(OtcPromiseUserPO record);

    OtcPromiseUserPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OtcPromiseUserPO record);

    int updateByPrimaryKey(OtcPromiseUserPO record);
}