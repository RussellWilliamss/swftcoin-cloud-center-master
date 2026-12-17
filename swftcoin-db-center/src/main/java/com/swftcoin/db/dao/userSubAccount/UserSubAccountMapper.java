package com.swftcoin.db.dao.userSubAccount;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.userPrivate.UserPrivatePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserSubAccountMapper {
    int deleteByPrimaryKey(Long id);

    int insert(UserPrivatePO record);

    int insertSelective(UserPrivatePO record);

    UserPrivatePO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserPrivatePO record);

    int updateByPrimaryKey(UserPrivatePO record);

    int batchInsertUserSubAccount(@Param("userSubAccountPo") List<UserSubAccountPo> userSubAccountPo);

    Page<UserSubAccountPo> selectByPage(UserSubAccountPo userSubAccountPo);

    List<UserSubAccountPo> selectByUserNo(@Param("userNo") String userNo);

    UserSubAccountPo selectByParamsUnique(UserSubAccountPo infoVO);
}
