package com.swftcoin.db.dao.sswapv3ExchangeRecord;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.github.pagehelper.Page;

@Mapper
public interface Sswapv3ExchangeRecordMapper {
    Page<Sswapv3ExchangeRecordPO> selectByParamsPage(Sswapv3ExchangeRecordExtPO sswapv3ExchangeRecordExtPO);

    List<Sswapv3ExchangeRecordPO> selectByParams(Sswapv3ExchangeRecordPO sswapv3ExchangeRecordPO);

    BigDecimal selectFeeByParams(Sswapv3ExchangeRecordPO sswapv3ExchangeRecordPO);

}