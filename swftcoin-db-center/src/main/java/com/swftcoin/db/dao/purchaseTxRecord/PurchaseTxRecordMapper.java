package com.swftcoin.db.dao.purchaseTxRecord;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PurchaseTxRecordMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(PurchaseTxRecordPO record);

    int insertSelective(PurchaseTxRecordPO record);

    PurchaseTxRecordPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(PurchaseTxRecordPO record);

    int updateByPrimaryKey(PurchaseTxRecordPO record);

    List<PurchaseTxRecordPO> selectByParams(PurchaseTxRecordExtPO record);

}