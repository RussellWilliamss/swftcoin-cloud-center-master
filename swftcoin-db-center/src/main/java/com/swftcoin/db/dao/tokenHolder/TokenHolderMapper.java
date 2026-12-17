package com.swftcoin.db.dao.tokenHolder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TokenHolderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TokenHolderPO record);

    int insertSelective(TokenHolderPO record);

    TokenHolderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TokenHolderPO record);

    int updateByPrimaryKey(TokenHolderPO record);

    List<TokenHolderPO> selectByParams(TokenHolderExtPO tokenHolderExtPO);

    Page<TokenHolderPO> selectByParamsPage(TokenHolderExtPO tokenHolderExtPO);
}