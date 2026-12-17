package com.swftcoin.db.dao.tokenTradeHis;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TokenTradeHisMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TokenTradeHisPO record);

    int insertSelective(TokenTradeHisPO record);

    TokenTradeHisPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TokenTradeHisPO record);

    int updateByPrimaryKey(TokenTradeHisPO record);

    List<TokenTradeHisPO> selectByParams(TokenTradeHisExtPO tokenTradeHisExtPO);

    Page<TokenTradeHisPO> selectByParamsPage(TokenTradeHisExtPO tokenTradeHisExtPO);

    String countSwapAmt(TokenTradeHisExtPO tokenTradeHisExtPO);

    String countFromAmt(TokenTradeHisExtPO tokenTradeHisExtPO);

    String countToAmt(TokenTradeHisExtPO tokenTradeHisExtPO);
}