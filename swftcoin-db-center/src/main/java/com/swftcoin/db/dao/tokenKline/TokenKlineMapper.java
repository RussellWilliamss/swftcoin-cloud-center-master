package com.swftcoin.db.dao.tokenKline;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TokenKlineMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TokenklinePO record);

    int insertSelective(TokenklinePO record);

    TokenklinePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TokenklinePO record);

    int updateByPrimaryKey(TokenklinePO record);

    TokenklinePO selectByParams(TokenklineExtPO po);

    List<TokenklinePO> selectListByParams(TokenklineExtPO po);

}