package com.swftcoin.db.dao.downloadFile;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DownloadFileMapper {
    int deleteByPrimaryKey(Long id);

    int insert(DownloadFilePO record);

    int insertSelective(DownloadFilePO record);

    DownloadFilePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(DownloadFilePO record);

    int updateByPrimaryKeyWithBLOBs(DownloadFilePO record);

    int updateByPrimaryKey(DownloadFilePO record);

    List<DownloadFilePO> selectByFileFlag(@Param("fileFlag") String fileFlag);
}