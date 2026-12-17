package com.swftcoin.db.dao.coinOrderCopy;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CoinOrderCopyMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinOrderCopyPO record);

    int insertSelective(CoinOrderCopyPO record);

    CoinOrderCopyPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinOrderCopyPO record);

    int updateByPrimaryKey(CoinOrderCopyPO record);

    Page<CoinOrderPO> queryOrderDetails(CoinOrderCopyExtPO coinOrderCopyExtPO);
}