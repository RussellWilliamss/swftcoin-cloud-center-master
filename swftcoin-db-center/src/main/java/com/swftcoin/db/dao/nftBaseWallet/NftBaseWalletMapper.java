package com.swftcoin.db.dao.nftBaseWallet;

import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface NftBaseWalletMapper {
    int deleteByPrimaryKey(Long id);

    int insert(NftBaseWalletPO record);

    int insertSelective(NftBaseWalletPO record);

    NftBaseWalletPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(NftBaseWalletPO record);

    int updateByPrimaryKey(NftBaseWalletPO record);

    NftBaseWalletPO selectByCoinCode(@Param("coinCode") String coinCode);
}