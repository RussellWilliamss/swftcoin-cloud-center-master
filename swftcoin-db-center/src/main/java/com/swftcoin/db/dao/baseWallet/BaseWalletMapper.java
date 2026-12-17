package com.swftcoin.db.dao.baseWallet;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.financeRecord.FinanceRecordExtPO;
import com.swftcoin.db.dao.financeRecord.FinanceRecordPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BaseWalletMapper {
    int deleteByPrimaryKey(Long id);

    int insert(BaseWalletPO record);

    int insertSelective(BaseWalletPO record);

    BaseWalletPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(BaseWalletPO record);

    int updateByPrimaryKey(BaseWalletPO record);

    List<BaseWalletPO> selectByAddress(@Param("address") String address);

    List<BaseWalletPO> selectByAccountId(@Param("accountId") String accountId);

    BaseWalletPO selectByCoinCode(@Param("coinCode")String coinCode);

    Page<BaseWalletPO> selectByPage(BaseWalletExtPO record);

    List<BaseWalletPO> selectByList(BaseWalletExtPO record);

    List<BaseWalletPO> selectByContact( @Param("address")String address);
}