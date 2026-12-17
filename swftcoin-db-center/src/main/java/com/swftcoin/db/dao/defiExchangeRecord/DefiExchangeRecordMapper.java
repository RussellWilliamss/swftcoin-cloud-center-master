package com.swftcoin.db.dao.defiExchangeRecord;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.github.pagehelper.Page;


@Mapper
public interface DefiExchangeRecordMapper {
    Page<DefiExchangeRecordPO> selectByParamsPage(DefiExchangeRecordExtPO defiChangeRecordExtPO);

    List<DefiExchangeRecordPO> selectByParams(DefiExchangeRecordPO defiExchangeRecordPO);

    List<DefiExchangeRecordPO> selectThirdByParams(DefiExchangeRecordPO defiExchangeRecordPO);

    Page<DefiExchangeRecordPO> selectThirdByParamsPage(DefiExchangeRecordPO defiExchangeRecordPO);

    BigDecimal selectFeeByParams(DefiExchangeRecordPO defiExchangeRecordPO);

}