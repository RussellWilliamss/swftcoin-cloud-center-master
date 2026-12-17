package com.swftcoin.db.dao.tronRent;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import org.apache.ibatis.annotations.Mapper;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface TronRentMapper {
    Page<TronRentPO> selectByParamsPage(TronRentExtPO tronRentExtPO);

    List<TronRentPO> selectByParams(TronRentPO tronRentPO);

    List<TronRentPO> selectThirdFeeByParams(TronRentExtPO tronRentExtPO);
}