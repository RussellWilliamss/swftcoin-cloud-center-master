package com.swftcoin.db.dao.redPacketStatus;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface RedPacketStatusMapper {
    int deleteByPrimaryKey(Long id);

    int insert(RedPacketStatusPO record);

    int insertSelective(RedPacketStatusPO record);

    RedPacketStatusPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(RedPacketStatusPO record);

    int updateByPrimaryKey(RedPacketStatusPO record);

    RedPacketStatusPO selectByPacketId(@Param("packetId") String packetId);

    Page<RedPacketStatusPO> selectByParams(RedPacketStatusExtPO po);

    List<RedPacketStatusPO> selectShareList();

}