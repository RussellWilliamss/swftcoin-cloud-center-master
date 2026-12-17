package com.swftcoin.db.dao.officialNotice;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OfficialNoticeMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(OfficialNoticePO record);

    int insertSelective(OfficialNoticePO record);

    OfficialNoticePO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(OfficialNoticePO record);

    int updateByPrimaryKeyWithBLOBs(OfficialNoticePO record);

    int updateByPrimaryKey(OfficialNoticePO record);
}