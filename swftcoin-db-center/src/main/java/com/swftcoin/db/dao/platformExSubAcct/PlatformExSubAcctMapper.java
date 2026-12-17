package com.swftcoin.db.dao.platformExSubAcct;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PlatformExSubAcctMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformExSubAcctPO record);

    int insertSelective(PlatformExSubAcctPO record);

    PlatformExSubAcctPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformExSubAcctPO record);

    int updateByPrimaryKey(PlatformExSubAcctPO record);

    List<PlatformExSubAcctPO> selectAvailList();

}