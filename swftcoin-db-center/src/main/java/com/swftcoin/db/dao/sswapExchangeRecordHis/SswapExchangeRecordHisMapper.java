package com.swftcoin.db.dao.sswapExchangeRecordHis;

import com.swftcoin.db.dao.scatterOrder.ScatterOrderPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SswapExchangeRecordHisMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ScatterOrderPO record);

    int insertSelective(ScatterOrderPO record);

    SswapExchangeRecordHisPO selectByPrimaryKey(Long id);

}