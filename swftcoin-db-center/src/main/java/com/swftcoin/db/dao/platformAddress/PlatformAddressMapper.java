package com.swftcoin.db.dao.platformAddress;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coldWalletBalance.ColdWalletBalanceExtPO;
import com.swftcoin.db.dao.coldWalletBalance.ColdWalletBalancePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PlatformAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PlatformAddressPO record);

    int insertSelective(PlatformAddressPO record);

    PlatformAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PlatformAddressPO record);

    int updateByPrimaryKey(PlatformAddressPO record);

    List<PlatformAddressPO> selectByParams(PlatformAddressExtPO po);

    List<PlatformAddressPO> selectAvailableList(PlatformAddressExtPO po);

    Page<PlatformAddressPO> selectByPage(PlatformAddressExtPO record);

    List<PlatformAddressPO> selectByList(PlatformAddressExtPO record);

    int insertBatch(List<PlatformAddressPO> list);

    String selectAmtByCode(@Param("coinCode")String coinCode);
}