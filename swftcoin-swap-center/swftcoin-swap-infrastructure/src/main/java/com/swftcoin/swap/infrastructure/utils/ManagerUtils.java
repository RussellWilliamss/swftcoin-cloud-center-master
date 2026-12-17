package com.swftcoin.swap.infrastructure.utils;

import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.blacklist.BlacklistMapper;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.configParam.ConfigParamMapper;
import com.swftcoin.db.dao.contractPlatformAddress.ContractPlatformAddressMapper;
import com.swftcoin.db.dao.contractPlatformAddressInfo.ContractPlatformAddressInfoMapper;
import com.swftcoin.db.dao.errorMessage.ErrorMessageMapper;
import com.swftcoin.db.dao.platformAddress.PlatformAddressMapper;
import com.swftcoin.db.dao.platformAddressSpare.PlatformAddressSpareMapper;
import com.swftcoin.db.dao.userAccount.UserAccountMapper;
import com.swftcoin.db.dao.userAccountThird.UserAccountThirdMapper;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.infrastructure.client.aggr.AggrClient;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data
public class ManagerUtils {

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private SwapApplicationUtils swapApplicationUtils;

    @Autowired
    private ConfigParamMapper configParamMapper;

    @Autowired
    private BaseWalletMapper baseWalletMapper;

    @Autowired
    private UserAccountThirdMapper userAccountThirdMapper;

    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private UserAccountMapper userAccountMapper;

    @Autowired
    private BlacklistMapper blacklistMapper;

    @Autowired
    private PlatformAddressMapper PlatformAddressMapper;

    @Autowired
    private PlatformAddressSpareMapper PlatformAddressSpareMapper;

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private DexClient dexClient;


    @Autowired
    private ContractPlatformAddressInfoMapper contractPlatformAddressInfoMapper;

    @Autowired
    private ContractPlatformAddressMapper contractPlatformAddressMapper;

    @Autowired
    private ErrorMessageMapper errorMessageMapper;

    @Autowired
    private AggrClient aggrClient;

}
