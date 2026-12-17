package com.swftcoin.db.dao.scanAddressRecord;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.tokenHolder.TokenHolderPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ScanAddressRecordMapper {

    List<ScanAddressRecordPO> selectByParams(ScanAddressRecordExtPO extPO);

}