package com.swftcoin.db.dao.thirdPartAuth;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ThirdPartAuthMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ThirdPartAuthPO record);

    int insertSelective(ThirdPartAuthPO record);

    ThirdPartAuthPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ThirdPartAuthPO record);

    int updateByPrimaryKey(ThirdPartAuthPO record);

    List<ThirdPartAuthPO> selectByUnionid(@Param("unionId") String unionId);

    ThirdPartAuthPO selectByOpenidAndSource(@Param("openid") String openid, @Param("source") String weChat);

    List<ThirdPartAuthPO> selectByUserNo(@Param("userNo")String userNo);
}