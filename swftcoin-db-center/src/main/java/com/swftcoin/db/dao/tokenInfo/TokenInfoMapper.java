package com.swftcoin.db.dao.tokenInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TokenInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TokenInfoPO record);

    int insertSelective(TokenInfoPO record);

    TokenInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TokenInfoPO record);

    int updateByPrimaryKey(TokenInfoPO record);

    List<TokenInfoPO> selectByParams(TokenInfoExtPO tokenInfoExtPO);

    Page<TokenInfoPO> selectByParamsPage(TokenInfoExtPO tokenInfoExtPO);

    Page<TokenInfoPO> selectByParamsPage2(TokenInfoExtPO tokenInfoExtPO);

    TokenInfoPO selectByTokenAddress(@Param("tokenAddress") String tokenAddress);

    int updateByTokenAddress(TokenInfoPO record);

    TokenInfoPO selectByHash(@Param("hash") String hash);
}