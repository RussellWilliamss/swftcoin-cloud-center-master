package com.swftcoin.db.dao.userUsualAddress;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface UserUsualAddressMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(UserUsualAddressPO record);

    int insertSelective(UserUsualAddressPO record);

    UserUsualAddressPO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(UserUsualAddressPO record);

    int updateByPrimaryKey(UserUsualAddressPO record);

    List<UserUsualAddressPO> selectByList(UserUsualAddressExtPO coinOrderExtPO);

    List<UserUsualAddressPO> selectByEvm(UserUsualAddressExtPO coinOrderExtPO);
}