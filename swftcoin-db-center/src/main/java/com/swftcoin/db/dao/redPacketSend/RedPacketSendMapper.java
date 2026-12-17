package com.swftcoin.db.dao.redPacketSend;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RedPacketSendMapper {
    int deleteByPrimaryKey(Long id);

    int insert(RedPacketSendPO record);

    int insertSelective(RedPacketSendPO record);

    RedPacketSendPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(RedPacketSendPO record);

    int updateByPrimaryKey(RedPacketSendPO record);

    List<RedPacketSendPO> selectByParams(RedPacketSendExtPO po);
}