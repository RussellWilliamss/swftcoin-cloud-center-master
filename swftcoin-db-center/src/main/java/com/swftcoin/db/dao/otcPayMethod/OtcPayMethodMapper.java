package com.swftcoin.db.dao.otcPayMethod;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OtcPayMethodMapper {
    int deleteByPrimaryKey(Long id);

    int insert(OtcPayMethodPO record);

    int insertSelective(OtcPayMethodPO record);

    OtcPayMethodPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(OtcPayMethodPO record);

    int updateByPrimaryKey(OtcPayMethodPO record);
}