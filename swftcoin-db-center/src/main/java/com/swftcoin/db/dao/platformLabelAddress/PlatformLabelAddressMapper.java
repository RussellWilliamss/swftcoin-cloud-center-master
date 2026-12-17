package com.swftcoin.db.dao.platformLabelAddress;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

public interface PlatformLabelAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformLabelAddressPO record);

    int insertSelective(PlatformLabelAddressPO record);

    PlatformLabelAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformLabelAddressPO record);

    int updateByPrimaryKey(PlatformLabelAddressPO record);

    PlatformLabelAddressPO selectByAddress(@Param("address") String address);

    List<PlatformLabelAddressPO> selectByAddressSet(@Param("addressList") Set<String> addressList);

    List<PlatformLabelAddressPO> selectByLabelSet(@Param("labelList") Set<String> labelList);

    PlatformLabelAddressPO selectOneByLabel(@Param("label") String label);


}