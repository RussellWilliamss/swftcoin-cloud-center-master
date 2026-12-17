package com.swftcoin.db.dao.minerRecord;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MinerRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(MinerRecordPO record);

    int insertSelective(MinerRecordPO record);

    MinerRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MinerRecordPO record);

    int updateByPrimaryKey(MinerRecordPO record);

    Page<MinerRecordPO> selectByParamsPage(MinerRecordExtPO minerRecordExtPO);
}