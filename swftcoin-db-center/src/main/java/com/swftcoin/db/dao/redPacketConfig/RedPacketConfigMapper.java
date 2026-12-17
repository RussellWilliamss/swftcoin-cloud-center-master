package com.swftcoin.db.dao.redPacketConfig;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RedPacketConfigMapper {
    int deleteByPrimaryKey(Long id);

    int insert(RedPacketConfigPO record);

    int insertSelective(RedPacketConfigPO record);

    RedPacketConfigPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(RedPacketConfigPO record);

    int updateByPrimaryKey(RedPacketConfigPO record);

    RedPacketConfigPO selectByCoinCode(@Param("coinCode") String coinCode);

    List<RedPacketConfigPO> selectListAll();

    List<RedPacketConfigPO> selectByParams(RedPacketConfigExtPO extPO);

}