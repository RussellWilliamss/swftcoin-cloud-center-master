package com.swftcoin.db.dao.coinOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface CoinOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(CoinOrderPO record);

    int insertSelective(CoinOrderPO record);

    CoinOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(CoinOrderPO record);

    int updateByPrimaryKey(CoinOrderPO record);

    Page<CoinOrderPO> selectAllTrade(CoinOrderExtPO coinOrderExtPO);

    List<CoinOrderPO> selectByParams(CoinOrderExtPO coinOrderExtPO);

    int updateDepositTxid(@Param("id") Long id, @Param("modifyDepositTxid") String modifyDepositTxid);

    CoinOrderPO selectTrade(CoinOrderExtPO coinOrderExtPO);

    CoinOrderPO selectByOrderId(@Param("orderId")String orderId);

    Page<CoinOrderPO> selectAllTradeV3(CoinOrderExtPO coinOrderExtPO);

    Page<CoinOrderPO> selectByParamsPage(CoinOrderExtPO coinOrderExtPO);

    Page<CoinOrderPO> selectThirdByParamsPage(CoinOrderExtPO coinOrderExtPO);

    BigDecimal selectFeeByParams(CoinOrderExtPO coinOrderExtPO);

    List<CoinOrderPO> selectThirdFeeByParams(CoinOrderExtPO coinOrderExtPO);

    List<CoinOrderPO> selectThirdByParams(CoinOrderExtPO coinOrderExtPO);

    BigDecimal selectswapUsdtAmeByParams(CoinOrderExtPO coinOrderExtPO);

    Page<CoinOrderPO> queryWithInThreeMonths(CoinOrderExtPO coinOrderExtPO);

    Page<CoinOrderPO> queryOrderDetails(CoinOrderExtPO coinOrderExtPO);
    Page<CoinOrderPO> queryOrderDetails2(CoinOrderExtPO coinOrderExtPO);

    List<CoinOrderPO> batchQueryByOrderIds(@Param("coinOrderExtPO") List<CoinOrderExtPO> coinOrderExtPO);

    int updateHashByOrderId(CoinOrderPO po);

    List<CoinOrderPO> selectLikeByHash (@Param("hash")String hash);

    List<CoinOrderPO> queryOrderBySwapType(CoinOrderExtPO coinOrderExtPO);

    List<CoinOrderPO> selectByKyc(CoinOrderExtPO coinOrderExtPO);
}