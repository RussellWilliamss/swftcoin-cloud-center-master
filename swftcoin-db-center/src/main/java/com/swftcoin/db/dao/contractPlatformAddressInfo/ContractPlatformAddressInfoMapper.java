package com.swftcoin.db.dao.contractPlatformAddressInfo;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ContractPlatformAddressInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ContractPlatformAddressInfoPO record);

    int insertSelective(ContractPlatformAddressInfoPO record);

    ContractPlatformAddressInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ContractPlatformAddressInfoPO record);

    int updateByPrimaryKey(ContractPlatformAddressInfoPO record);

    List<ContractPlatformAddressInfoPO> selectByParams(ContractPlatformAddressInfoExtPO contractPlatformAddressInfoExtPO);

    List<ContractPlatformAddressInfoPO> selectByList(ContractPlatformAddressInfoExtPO contractPlatformAddressInfoExtPO);
}