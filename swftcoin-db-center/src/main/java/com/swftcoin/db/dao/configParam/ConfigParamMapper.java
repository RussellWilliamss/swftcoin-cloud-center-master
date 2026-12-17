package com.swftcoin.db.dao.configParam;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConfigParamMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ConfigParamPO record);

    int insertSelective(ConfigParamPO record);

    ConfigParamPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ConfigParamPO record);

    int updateByPrimaryKeyWithBLOBs(ConfigParamPO record);

    int updateByPrimaryKey(ConfigParamPO record);


    ConfigParamPO selectByConfigCode(@Param("configCode") String configCode);

    List<ConfigParamPO> selectByParams(ConfigParamExtPO configParamExtPO);

}