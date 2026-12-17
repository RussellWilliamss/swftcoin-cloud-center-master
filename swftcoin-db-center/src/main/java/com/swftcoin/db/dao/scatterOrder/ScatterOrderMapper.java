package com.swftcoin.db.dao.scatterOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ScatterOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ScatterOrderPO record);

    int insertSelective(ScatterOrderPO record);

    ScatterOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ScatterOrderPO record);

    int updateByPrimaryKey(ScatterOrderPO record);

    Page<ScatterOrderPO> selectByParamsPage(ScatterOrderExtPO scatterOrderExtPO);

    int insertBatch(@Param("list") List<ScatterOrderExtPO> scatterOrderExtPOList);

    List<ScatterOrderPO> selectByParams(ScatterOrderExtPO scatterOrderExtPO);
}