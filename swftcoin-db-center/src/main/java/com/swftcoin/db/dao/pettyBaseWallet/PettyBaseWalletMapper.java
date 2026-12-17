package com.swftcoin.db.dao.pettyBaseWallet;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.baseWallet.BaseWalletExtPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PettyBaseWalletMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PettyBaseWalletPO record);

    int insertSelective(PettyBaseWalletPO record);

    PettyBaseWalletPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PettyBaseWalletPO record);

    int updateByPrimaryKey(PettyBaseWalletPO record);

    List<PettyBaseWalletPO> selectByAddress(@Param("address") String address);

    PettyBaseWalletPO selectByCoinCode(@Param("coinCode") String coinCode);

    Page<PettyBaseWalletPO> selectByPage(BaseWalletExtPO record);

    List<PettyBaseWalletPO> selectByList(BaseWalletExtPO record);

    List<PettyBaseWalletPO> selectByContact(@Param("address") String address);
}