package com.swftcoin.db.dao.userAccountExSub;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.userTxRecord.UserTxRecordExtPO;
import com.swftcoin.db.dao.userTxRecord.UserTxRecordPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserAccountExSubMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserAccountExSubPO record);

    int insertSelective(UserAccountExSubPO record);

    UserAccountExSubPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserAccountExSubPO record);

    int updateByPrimaryKey(UserAccountExSubPO record);

    UserAccountExSubPO selectByUserNo(@Param("userNo") String userNo);

    List<UserAccountExSubPO> selectByParams(UserAccountExSubExtPO userAccountExSubExtPO);

    Page<UserAccountExSubPO> selectByParamsPage(UserAccountExSubExtPO po);
}