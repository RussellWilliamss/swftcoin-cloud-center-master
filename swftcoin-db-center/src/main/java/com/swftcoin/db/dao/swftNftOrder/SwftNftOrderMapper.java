package com.swftcoin.db.dao.swftNftOrder;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SwftNftOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(SwftNftOrderPO record);

    int insertSelective(SwftNftOrderPO record);

    SwftNftOrderPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SwftNftOrderPO record);

    int updateByPrimaryKey(SwftNftOrderPO record);


    List<SwftNftOrderPO> selectByParams(SwftNftOrderExtPO swftNftOrderPO);

    Integer updateDepositTxid(@Param("id") Long id, @Param("modifyDepositHash")String modifyDepositHash);

    Page<SwftNftOrderPO> selectByParamsPage(SwftNftOrderExtPO swftNftOrderPO);

}