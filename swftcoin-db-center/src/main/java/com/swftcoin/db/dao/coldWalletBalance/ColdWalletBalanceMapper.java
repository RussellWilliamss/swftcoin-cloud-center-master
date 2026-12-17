package com.swftcoin.db.dao.coldWalletBalance;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.financeRecord.FinanceRecordExtPO;
import com.swftcoin.db.dao.financeRecord.FinanceRecordPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ColdWalletBalanceMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(ColdWalletBalancePO record);

    int insertSelective(ColdWalletBalancePO record);

    ColdWalletBalancePO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ColdWalletBalancePO record);

    int updateByPrimaryKey(ColdWalletBalancePO record);

    Page<ColdWalletBalancePO> selectByPage(ColdWalletBalanceExtPO record);

    List<ColdWalletBalancePO> selectByList(ColdWalletBalanceExtPO record);
}