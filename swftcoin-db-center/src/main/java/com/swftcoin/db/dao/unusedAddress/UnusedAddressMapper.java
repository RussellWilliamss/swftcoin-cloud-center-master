package com.swftcoin.db.dao.unusedAddress;

import com.swftcoin.db.dao.userAssetsInfo.UserAssetsInfoPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UnusedAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UnusedAddressPO record);

    int insertSelective(UnusedAddressPO record);

    UnusedAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UnusedAddressPO record);

    int updateByPrimaryKey(UnusedAddressPO record);

    List<UnusedAddressPO> selectByParams(UserAssetsInfoPO po);
}