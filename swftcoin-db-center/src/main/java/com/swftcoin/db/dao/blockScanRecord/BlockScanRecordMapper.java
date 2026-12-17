package com.swftcoin.db.dao.blockScanRecord;

import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BlockScanRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(BlockScanRecordPO record);

    int insertSelective(BlockScanRecordPO record);

    BlockScanRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(BlockScanRecordPO record);

    int updateByPrimaryKey(BlockScanRecordPO record);

    BlockScanRecordPO selectByTxId(String txId);

    List<BlockScanRecordPO> selectLikeByHash (@Param("hash")String hash);
}