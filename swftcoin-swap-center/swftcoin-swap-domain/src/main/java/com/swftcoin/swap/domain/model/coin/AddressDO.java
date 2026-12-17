package com.swftcoin.swap.domain.model.coin;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.infrastructure.utils.BlockChainUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.VerifyUtils;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

/**
 * 地址值对象
 */
@Data
@Slf4j
public class AddressDO {



    private String addr;

    private String balance;

    private CoinDO coinCode;

    public AddressDO(String addr) {
        this.setAddr(addr);
    }

    public AddressDO(String coinCode, String addr) {
        this.setAddr(addr);
        this.setCoinCode(new CoinDO(coinCode));
    }

    public AddressDO() {

    }


    /**
     * 检测是否有 50 万速币
     * @return
     */
    public boolean hasEnoughSwftcCoin(String origin) {

        return false;
//        String method = "AddressDO.hasEnoughSwftcCoin";
//        try {
//            //域名筛选
//            String domains = DataUtils.getConfig(Constants.DOMAIN_NOT_DISCOUNTS);
//            if (!StringUtils.isEmpty(domains)) {
//                List<String> domainList = Arrays.asList(domains.toLowerCase().split(","));
//                for (String domain : domainList) {
//                    if (!StringUtils.isEmpty(origin) && !StringUtils.isEmpty(domain)
//                            && origin.toLowerCase().endsWith(domain)) {
//                        return false;
//                    }
//                }
//            }
//
//            if (StringUtils.isEmpty(addr) || !VerifyUtils.checkETHAddr(addr)) {
//                return false;
//            }
//
//            List<String> sameCodeList = new CoinDO(Constants.COIN_CODE_SWFTC).getExSameCoin();
//            String holdNumSwftc = DataUtils.getConfig(Constants.HOLD_ADDRESS_NUM_SWFTC);
//
//            for (String sameCode : sameCodeList) {
//                String coinBalance = new AddressDO(sameCode, addr).getCoinCodeBalance();
//                if(ObjectUtil.isEmpty(coinBalance)){
//                    return false;
//                }
//                if (NumberValidationUtils.compare(coinBalance, holdNumSwftc) >= 0) {
//                    log.info(method + " fromAddr: {}, support HOLD_ADDRESS_NUM_SWFTC.", addr);
//                    return true;
//                }
//            }
//        } catch (Exception e) {
//            log.error(method + " Exception:{}", e);
//        }
//
//        return false;
    }


    /**
     * 获取币种余额
     * @return
     */
    public String getCoinCodeBalance() throws Exception {

        BusinessException.thorwExceptionIfEmpty(coinCode, addr);

        return BlockChainUtils.getCoinCodeBalance(coinCode.getCoinCode(), addr);
    }

    public boolean verifyAddressByCode() throws Exception {
        return VerifyUtils.verifyAddressByCode(addr, coinCode.getCoinCode());
    }

    public boolean verifyAddressByCode(String coinCode) throws Exception {
        return VerifyUtils.verifyAddressByCode(addr, coinCode);
    }
}
