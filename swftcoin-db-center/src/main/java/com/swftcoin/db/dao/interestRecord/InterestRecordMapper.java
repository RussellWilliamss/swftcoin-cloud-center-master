package com.swftcoin.db.dao.interestRecord;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface InterestRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(InterestRecordPO record);

    int insertSelective(InterestRecordPO record);

    InterestRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(InterestRecordPO record);

    int updateByPrimaryKey(InterestRecordPO record);

    Page<InterestRecordPO> selectByPage(InterestRecordExtPO record);

    List<InterestRecordPO> selectByList(InterestRecordExtPO record);
}