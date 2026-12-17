package com.swftcoin.db.dao.platformExAddress;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PlatformExAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformExAddressPO record);

    int insertSelective(PlatformExAddressPO record);

    PlatformExAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformExAddressPO record);

    int updateByPrimaryKey(PlatformExAddressPO record);

    List<PlatformExAddressPO> selectByParams(PlatformExAddressExtPO po);

    List<PlatformExAddressPO> selectAvailableList(PlatformExAddressExtPO po);

    int updateBatch(List<PlatformExAddressPO> records);

}