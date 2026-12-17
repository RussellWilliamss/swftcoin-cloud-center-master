package com.swftcoin.db.dao.userTxRecordCopy;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserTxRecordCopyMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserTxRecordCopyPO record);

    int insertSelective(UserTxRecordCopyPO record);

    UserTxRecordCopyPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserTxRecordCopyPO record);

    int updateByPrimaryKey(UserTxRecordCopyPO record);

    List<UserTxRecordCopyPO> selectByParams(UserTxRecordCopyExtPO voCopy);
}