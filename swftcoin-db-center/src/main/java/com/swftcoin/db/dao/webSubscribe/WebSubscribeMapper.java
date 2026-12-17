package com.swftcoin.db.dao.webSubscribe;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WebSubscribeMapper {
    int deleteByPrimaryKey(Long id);

    int insert(WebSubscribePO record);

    int insertSelective(WebSubscribePO record);

    WebSubscribePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(WebSubscribePO record);

    int updateByPrimaryKey(WebSubscribePO record);

    List<WebSubscribePO> selectByEmail(@Param("email") String email);
}