package com.swftcoin.db.dao.financeConfig;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FinanceConfigMapper {
    int deleteByPrimaryKey(Long id);

    int insert(FinanceConfigPO record);

    int insertSelective(FinanceConfigPO record);

    FinanceConfigPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(FinanceConfigPO record);

    int updateByPrimaryKey(FinanceConfigPO record);

    Page<FinanceConfigPO> selectByPage(FinanceConfigExtPO record);

    List<FinanceConfigPO> selectByList(FinanceConfigExtPO record);
}