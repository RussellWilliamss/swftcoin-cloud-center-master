package com.swftcoin.db.dao.redPacketWechat;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RedPacketWechatMapper {
    int deleteByPrimaryKey(Long id);

    int insert(RedPacketWechatPO record);

    int insertSelective(RedPacketWechatPO record);

    RedPacketWechatPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(RedPacketWechatPO record);

    int updateByPrimaryKey(RedPacketWechatPO record);

    List<RedPacketWechatPO> selectByParams(RedPacketWechatExtPO redPacketWechatExtPO);
}