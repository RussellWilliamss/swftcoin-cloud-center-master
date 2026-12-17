package com.swftcoin.db.dao.automaticCoinRecord;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AutomaticCoinRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(AutomaticCoinRecordPO record);

    int insertSelective(AutomaticCoinRecordPO record);

    AutomaticCoinRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(AutomaticCoinRecordPO record);

    int updateByPrimaryKey(AutomaticCoinRecordPO record);


}