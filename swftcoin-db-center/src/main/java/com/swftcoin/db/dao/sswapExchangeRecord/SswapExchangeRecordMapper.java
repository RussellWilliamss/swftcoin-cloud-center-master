package com.swftcoin.db.dao.sswapExchangeRecord;

import java.math.BigDecimal;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.github.pagehelper.Page;

@Mapper
public interface SswapExchangeRecordMapper {
    Page<SswapExchangeRecordPO> selectByParamsPage(SswapExchangeRecordExtPO sswapExchangeRecordExtPO);

    BigDecimal selectFeeByParams(SswapExchangeRecordPO sswapExchangeRecordPO);
    List<SswapExchangeRecordPO> selectThirdFeeByParams(SswapExchangeRecordPO sswapExchangeRecordPO);

    List<SswapExchangeRecordPO> selectByParams(SswapExchangeRecordPO sswapExchangeRecordPO);

    BigDecimal selectswapUsdtAmeByParams(SswapExchangeRecordPO sswapExchangeRecordPO);

    Page<SswapExchangeRecordPO> queryOrderDetails(SswapExchangeRecordExtPO sswapExchangeRecordPO);
    Page<SswapExchangeRecordPO> queryOrderDetails2(SswapExchangeRecordExtPO sswapExchangeRecordPO);

}