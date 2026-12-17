package com.swftcoin.db.dao.scanAccountBalance;

import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ScanAccountBalanceMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(ScanAccountBalancePo record);

    ScanAccountBalancePo selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ScanAccountBalancePo record);

    int updateByPrimaryKey(ScanAccountBalancePo record);

    List<ScanAccountBalancePo> selectByParams(ScanAccountBalanceExtPo stakingOrderExtPO);

    List<ScanAccountBalancePo> selectByBalance();

    Page<ScanAccountBalancePo> selectByParamsPage(ScanAccountBalanceExtPo stakingOrderExtPO);

}
