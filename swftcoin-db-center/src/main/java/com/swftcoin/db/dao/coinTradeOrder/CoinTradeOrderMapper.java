package com.swftcoin.db.dao.coinTradeOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CoinTradeOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinTradeOrderPO record);

    int insertSelective(CoinTradeOrderPO record);

    CoinTradeOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinTradeOrderPO record);

    int updateByPrimaryKey(CoinTradeOrderPO record);

    Page<CoinTradeOrderPO> selectByPage(CoinTradeOrderExtPO record);

    List<CoinTradeOrderPO> selectByList(CoinTradeOrderExtPO record);
}