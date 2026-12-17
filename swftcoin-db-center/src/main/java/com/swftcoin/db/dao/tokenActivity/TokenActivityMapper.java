package com.swftcoin.db.dao.tokenActivity;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.tokenTradeHis.TokenTradeHisExtPO;
import com.swftcoin.db.dao.tokenTradeHis.TokenTradeHisPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TokenActivityMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TokenActivityPO record);

    int insertSelective(TokenActivityPO record);

    TokenActivityPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TokenActivityPO record);

    int updateByPrimaryKey(TokenActivityPO record);

    TokenActivityPO selectByTokenAddress(@Param("tokenAddress") String tokenAddress);

    Page<TokenActivityExtPO> selectByParamsPage(TokenActivityExtPO record);
}