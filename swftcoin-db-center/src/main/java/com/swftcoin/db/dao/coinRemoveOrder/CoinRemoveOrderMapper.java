package com.swftcoin.db.dao.coinRemoveOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CoinRemoveOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinRemoveOrderPO record);

    int insertSelective(CoinRemoveOrderPO record);

    CoinRemoveOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinRemoveOrderPO record);

    int updateByPrimaryKey(CoinRemoveOrderPO record);

    Page<CoinRemoveOrderPO> selectRemoveTradePage(CoinRemoveOrderExtPO coinOrderExtPO);
}