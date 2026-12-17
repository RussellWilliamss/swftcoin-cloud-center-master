package com.swftcoin.db.dao.thirdAccountInfo;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ThirdAccountInfoMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ThirdAccountInfoPO record);

    int insertSelective(ThirdAccountInfoPO record);

    ThirdAccountInfoPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ThirdAccountInfoPO record);

    int updateByPrimaryKey(ThirdAccountInfoPO record);

    ThirdAccountInfoPO selectByThirdId(@Param("thirdId") String thirdId, @Param("thirdType")String thirdType);
    ThirdAccountInfoPO selectByUserId(@Param("userId") String userId);
}