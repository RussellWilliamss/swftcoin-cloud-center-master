package com.swftcoin.db.dao.marketOwnSelect;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MarketOwnSelectMapper {
    int deleteByPrimaryKey(Long id);

    int insert(MarketOwnSelectPO record);

    int insertSelective(MarketOwnSelectPO record);

    MarketOwnSelectPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MarketOwnSelectPO record);

    int updateByPrimaryKey(MarketOwnSelectPO record);

    Page<MarketOwnSelectPO> selectByPage(MarketOwnSelectExtPO record);

    List<MarketOwnSelectPO> selectByList(MarketOwnSelectExtPO record);

}