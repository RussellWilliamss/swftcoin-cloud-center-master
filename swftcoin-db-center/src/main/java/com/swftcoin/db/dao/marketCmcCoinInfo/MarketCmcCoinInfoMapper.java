package com.swftcoin.db.dao.marketCmcCoinInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MarketCmcCoinInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(MarketCmcCoinInfoPO record);

    int insertSelective(MarketCmcCoinInfoPO record);

    MarketCmcCoinInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MarketCmcCoinInfoPO record);

    int updateByPrimaryKey(MarketCmcCoinInfoPO record);

    Page<MarketCmcCoinInfoPO> selectByPage(MarketCmcCoinInfoExtPO record);

    List<MarketCmcCoinInfoPO> selectByList(MarketCmcCoinInfoExtPO record);

}