package com.swftcoin.db.dao.getuiUidCid;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.financeRecord.FinanceRecordExtPO;
import com.swftcoin.db.dao.financeRecord.FinanceRecordPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GetuiUidCidMapper {
    int deleteByPrimaryKey(Long id);

    int insert(GetuiUidCidPO record);

    int insertSelective(GetuiUidCidPO record);

    GetuiUidCidPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(GetuiUidCidPO record);

    int updateByPrimaryKey(GetuiUidCidPO record);

    Page<GetuiUidCidPO> selectByPage(GetuiUidCidExtPO record);

    List<GetuiUidCidPO> selectByList(GetuiUidCidExtPO record);
    List<GetuiUidCidPO> selectByUserNo(@Param("userNo") String userNo);
}