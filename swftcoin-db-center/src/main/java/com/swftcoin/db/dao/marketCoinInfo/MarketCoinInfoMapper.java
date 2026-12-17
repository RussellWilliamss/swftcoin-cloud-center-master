package com.swftcoin.db.dao.marketCoinInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MarketCoinInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(MarketCoinInfoPO record);

    int insertSelective(MarketCoinInfoPO record);

    MarketCoinInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MarketCoinInfoPO record);

    int updateByPrimaryKey(MarketCoinInfoPO record);

    Page<MarketCoinInfoPO> selectByPage(MarketCoinInfoExtPO record);

    List<MarketCoinInfoPO> selectByList(MarketCoinInfoExtPO record);
}