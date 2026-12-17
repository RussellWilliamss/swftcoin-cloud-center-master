package com.swftcoin.db.dao.userTxRecord;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserTxRecordMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserTxRecordPO record);

    int insertSelective(UserTxRecordPO record);

    UserTxRecordPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserTxRecordPO record);

    int updateByPrimaryKey(UserTxRecordPO record);

    List<UserTxRecordPO> selectByCreatTime(UserTxRecordExtPO record);

    Page<UserTxRecordPO> selectByPage(UserTxRecordExtPO extPO);

    List<UserTxRecordPO> selectByList(UserTxRecordExtPO record);

    List<UserTxRecordPO> selectByListForRedpacket(UserTxRecordExtPO record);

    Page<UserTxRecordPO> selectByParamsPage(UserTxRecordExtPO po);

    UserTxRecordPO selectByTxId(@Param("trxId") String trxId);
}