package com.swftcoin.db.dao.userKycThirdBackup;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserKycThirdBackupMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserKycThirdBackupPO record);

    int insertSelective(UserKycThirdBackupPO record);

    UserKycThirdBackupPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserKycThirdBackupPO record);

    int updateByPrimaryKey(UserKycThirdBackupPO record);
}