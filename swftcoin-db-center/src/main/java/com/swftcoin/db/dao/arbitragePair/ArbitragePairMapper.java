package com.swftcoin.db.dao.arbitragePair;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ArbitragePairMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ArbitragePairPO record);

    int insertSelective(ArbitragePairPO record);

    ArbitragePairPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ArbitragePairPO record);

    int updateByPrimaryKey(ArbitragePairPO record);

    List<ArbitragePairPO> selectByParams(ArbitragePairExtPO arbitragePairExtPO);

    Page<ArbitragePairPO> selectByParamsPage(ArbitragePairExtPO arbitragePairExtPO);

}