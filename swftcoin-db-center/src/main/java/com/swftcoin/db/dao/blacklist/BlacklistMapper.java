package com.swftcoin.db.dao.blacklist;

import com.github.pagehelper.Page;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BlacklistMapper {
    int deleteByPrimaryKey(Long id);

    int insert(BlacklistPO record);

    int insertSelective(BlacklistPO record);

    BlacklistPO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(BlacklistPO record);

    int updateByPrimaryKey(BlacklistPO record);

    List<BlacklistPO> selectByParams(BlacklistPO po);
    List<BlacklistPO> selectByLikeParams(@Param("blacklistPO") List<BlacklistPO> blacklistPO);

    BlacklistPO selectByThirdId(String thirdId);

    List<BlacklistPO> selectLastByParams(BlacklistPO po);
    Page<BlacklistPO> queryBlackListInfo(BlacklistPO po);

    List<BlacklistPO> selectByExtParams(BlacklistExtPO po);


}