package com.swftcoin.db.dao.exchangeAddress;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.financeRecord.FinanceRecordExtPO;
import com.swftcoin.db.dao.financeRecord.FinanceRecordPO;

import java.util.List;

public interface ExchangeAddressMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ExchangeAddressPO record);

    int insertSelective(ExchangeAddressPO record);

    ExchangeAddressPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ExchangeAddressPO record);

    int updateByPrimaryKey(ExchangeAddressPO record);

    Page<ExchangeAddressPO> selectByPage(ExchangeAddressExtPO record);

    List<ExchangeAddressPO> selectByList(ExchangeAddressExtPO record);
}