package com.swftcoin.db.dao.failureExchangeRecord;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FailureExchangeMapper {

    int saveFailureExchangeRecord(FailureExchangePo record);
}
