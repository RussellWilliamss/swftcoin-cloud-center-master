package com.swftcoin.db.dao.webBusiness;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WebBusinessMapper {
    int deleteByPrimaryKey(Long id);

    int insert(WebBusinessPO record);

    int insertSelective(WebBusinessPO record);

    WebBusinessPO selectByPrimaryKey(Long id);

    List<WebBusinessPO> selectByList(WebBusinessPO record);

    int updateByPrimaryKeySelective(WebBusinessPO record);

    int updateByPrimaryKey(WebBusinessPO record);
}