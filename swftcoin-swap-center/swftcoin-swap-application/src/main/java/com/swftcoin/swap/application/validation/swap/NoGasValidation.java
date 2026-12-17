package com.swftcoin.swap.application.validation.swap;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.baseWallet.BaseWalletMapper;
import com.swftcoin.db.dao.baseWallet.BaseWalletPO;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.infrastructure.blockchain.BaseBlockChainPath;
import com.swftcoin.infrastructure.blockchain.eth.xdc.XDCBlockChainPath;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.ApplicationUtils;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.domainservice.OrderDomainService;
import com.swftcoin.swap.domain.model.coin.AddressDO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.infrastructure.client.dex.DexClient;
import com.swftcoin.swap.infrastructure.client.dex.req.EstimateGasTransferReq;
import com.swftcoin.swap.infrastructure.client.dex.resp.EstimateGasTransferResp;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.utils.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
@Order(5)
public class NoGasValidation implements SwapValidation{

    @Autowired
    private CoinListRepository coinListRepository;

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private BaseWalletMapper baseWalletMapper;
    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private ApplicationUtils applicationUtils;

    @Autowired
    private DexClient dexClient;



    @SneakyThrows
    @Override
    public void verify(OrderDO orderDO) {
        try {
            log.info("NoGasValidation.verify begin, orderId is {}", orderDO.getOrderId());
            if(orderDO.isNoGas()){
                //是否开启免 gas
                String enable = DataUtils.getConfig(Constants.ENABLE_NO_GAS);
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(enable) || !enable.equals(Constants.FLAG_Y), ResponseErrorCodeEnum.CODE50012);

                //校验用户原币链上够不够
                String coinCodeBalance = BlockChainUtils.getCoinCodeBalance(orderDO.getDepositCoinCode().getCoinCode(), orderDO.getRefundAddr().getAddr());
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinCodeBalance)
                                || NumberValidationUtils.compare(coinCodeBalance, orderDO.getDepositCoinAmt()) < 0,
                        ResponseErrorCodeEnum.CODE50014);

                CoinListPO coinListPO = coinListMapper.selectByCoinCode(orderDO.getDepositCoinCode().getCoinCode());
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinListPO), ResponseErrorCodeEnum.LLEGAL_REQUEST);

                //校验链是否支持
                List<String> noGasMainNetList = Arrays.asList(applicationUtils.getNoGasMainNet().split(","));
                BusinessException.thorwExceptionIfTrue(ObjectUtil.isEmpty(coinListPO.getMainNetwork())
                                || coinListPO.getNftContact().equalsIgnoreCase("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee")
                                || !noGasMainNetList.contains(coinListPO.getMainNetwork()),
                        ResponseErrorCodeEnum.CODE50013);

            }
            log.info("NoGasValidation.verify end, orderId is {}", orderDO.getOrderId());
        }catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("NoGasValidation.verify has error", e);
           throw e;
        }
    }
}
