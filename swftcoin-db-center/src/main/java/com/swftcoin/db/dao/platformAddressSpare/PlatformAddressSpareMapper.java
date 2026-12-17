package com.swftcoin.db.dao.platformAddressSpare;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.github.pagehelper.Page;

@Mapper
public interface PlatformAddressSpareMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformAddressSparePO record);

    int insertSelective(PlatformAddressSparePO record);

    PlatformAddressSparePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformAddressSparePO record);

    int updateByPrimaryKey(PlatformAddressSparePO record);

    List<PlatformAddressSparePO> selectByParams(PlatformAddressSpareExtPO po);

    Page<PlatformAddressSparePO> selectByPage(PlatformAddressSpareExtPO record);

    List<PlatformAddressSparePO> selectByList(PlatformAddressSpareExtPO record);
}