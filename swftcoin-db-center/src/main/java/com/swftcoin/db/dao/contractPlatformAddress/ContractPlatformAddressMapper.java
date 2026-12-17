package com.swftcoin.db.dao.contractPlatformAddress;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ContractPlatformAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ContractPlatformAddressPO record);

    int insertSelective(ContractPlatformAddressPO record);

    ContractPlatformAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ContractPlatformAddressPO record);

    int updateByPrimaryKey(ContractPlatformAddressPO record);

    List<ContractPlatformAddressPO> selectByParams(ContractPlatformAddressExtPO contractPlatformAddressExtPO);

}