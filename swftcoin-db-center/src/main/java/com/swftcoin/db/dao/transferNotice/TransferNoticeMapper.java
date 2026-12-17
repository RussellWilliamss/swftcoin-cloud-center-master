package com.swftcoin.db.dao.transferNotice;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.noticeInfo.NoticeInfoExtPO;
import com.swftcoin.db.dao.noticeInfo.NoticeInfoPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TransferNoticeMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TransferNoticePO record);

    int insertSelective(TransferNoticePO record);

    TransferNoticePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TransferNoticePO record);

    int updateByPrimaryKey(TransferNoticePO record);

    Page<TransferNoticePO> selectByParamsPage(TransferNoticeExtPO noticeInfoExtPO);

    int readAll(TransferNoticePO entity);
}