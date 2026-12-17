package com.swftcoin.db.dao.platformNonreusableAddress;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PlatformNonreusableAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformNonreusableAddressPO record);

    int insertSelective(PlatformNonreusableAddressPO record);

    PlatformNonreusableAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformNonreusableAddressPO record);

    int updateByPrimaryKey(PlatformNonreusableAddressPO record);

    int updateBatchBySwapType(PlatformNonreusableAddressExtPO record);

    List<PlatformNonreusableAddressPO> selectByParams(PlatformNonreusableAddressExtPO po);

    List<PlatformNonreusableAddressPO> selectAvailableList(PlatformNonreusableAddressExtPO po);

    List<PlatformNonreusableAddressPO> selectReleaseAddress(PlatformNonreusableAddressExtPO po);
}