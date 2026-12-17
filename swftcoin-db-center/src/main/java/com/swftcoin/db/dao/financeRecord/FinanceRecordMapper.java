package com.swftcoin.db.dao.financeRecord;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FinanceRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(FinanceRecordPO record);

    int insertSelective(FinanceRecordPO record);

    FinanceRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(FinanceRecordPO record);

    int updateByPrimaryKey(FinanceRecordPO record);

    Page<FinanceRecordPO> selectByPage(FinanceRecordExtPO record);

    List<FinanceRecordPO> selectByList(FinanceRecordExtPO record);

    List<FinanceRecordPO> selectUnfreezeByCoin(FinanceRecordPO record);
}