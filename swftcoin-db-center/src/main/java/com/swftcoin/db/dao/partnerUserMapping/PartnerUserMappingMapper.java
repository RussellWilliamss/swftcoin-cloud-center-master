package com.swftcoin.db.dao.partnerUserMapping;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PartnerUserMappingMapper {
    int deleteByPrimaryKey(Long id);

    int insert(PartnerUserMappingPO record);

    int insertSelective(PartnerUserMappingPO record);

    PartnerUserMappingPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PartnerUserMappingPO record);

    int updateByPrimaryKey(PartnerUserMappingPO record);
}