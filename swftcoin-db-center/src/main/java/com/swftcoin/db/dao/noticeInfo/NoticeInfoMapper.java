package com.swftcoin.db.dao.noticeInfo;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NoticeInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(NoticeInfoPO record);

    int insertSelective(NoticeInfoPO record);

    NoticeInfoPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(NoticeInfoPO record);

    int updateByPrimaryKeyWithBLOBs(NoticeInfoPO record);

    int updateByPrimaryKey(NoticeInfoPO record);

    Page<NoticeInfoPO> selectByParamsPage(NoticeInfoExtPO noticeInfoExtPO);

}