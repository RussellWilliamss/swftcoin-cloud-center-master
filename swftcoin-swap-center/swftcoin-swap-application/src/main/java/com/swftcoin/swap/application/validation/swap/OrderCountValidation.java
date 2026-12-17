package com.swftcoin.swap.application.validation.swap;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderMapper;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.exSubDepositRecord.ExSubDepositRecordExtPO;
import com.swftcoin.db.dao.exSubDepositRecord.ExSubDepositRecordMapper;
import com.swftcoin.db.dao.exSubDepositRecord.ExSubDepositRecordPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Slf4j
@Order(6)
public class OrderCountValidation implements SwapValidation{

    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private CoinOrderMapper coinOrderMapper;

    @Autowired
    private ExSubDepositRecordMapper exSubDepositRecordMapper;

    @SneakyThrows
    @Override
    public void verify(OrderDO orderDO) {
        try{
            String config = DataUtils.getConfig(Constants.COIN_ORDER_FREQUENCY);
            int count = Integer.parseInt(config);
            CoinOrderExtPO coinOrderExtPO = new CoinOrderExtPO();
            coinOrderExtPO.setRefundAddr(orderDO.getRefundAddr().getAddr());
            coinOrderExtPO.setDepositCoinCode(orderDO.getDepositCoinCode().getCoinCode());
            coinOrderExtPO.setDepositCoinAmt(NumberValidationUtils.cutByPoint(orderDO.getDepositCoinAmt(), Constants.SYS_DECIMAL_NUMBER_6));
            List<String> list = new ArrayList<>();
            list.add(Constants.DETAIL_STATE_wait_deposit_send);
            coinOrderExtPO.setDetailStateListIn(list);

            List<CoinOrderPO> coinOrderPOS = coinOrderMapper.selectByParams(coinOrderExtPO);

            if (!coinOrderPOS.isEmpty() && coinOrderPOS.size() >= count) {
                throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
            }

            String sourceOrderConfig = DataUtils.getConfig(Constants.BTC_SOURCE_ORDER_COUNT);
            if (!StringUtils.isEmpty(sourceOrderConfig)) {
                JSONObject codeJson = JSONObject.parseObject(sourceOrderConfig);
                Set<String> sourceList = codeJson.keySet();

                List<String> orderIdList = new ArrayList<>();
                String countConfig = "";

                for (String source : sourceList) {
                    List<String> sourceListConfig = new ArrayList<>(Arrays.asList(source.split(",")));
                    if (sourceListConfig.contains(orderDO.getSourceFlag())) {
                        countConfig = codeJson.getString(source);
                        CoinOrderExtPO extPO = new CoinOrderExtPO();
                        extPO.setDepositCoinCode(Constants.COIN_CODE_BTC);
                        extPO.setSourceFlagList(sourceListConfig);
                        List<String> detailState = new ArrayList<>();
                        detailState.add(Constants.DETAIL_STATE_wait_deposit_send);
                        extPO.setDetailStateListIn(detailState);
                        List<CoinOrderPO> coinOrderList = coinOrderMapper.selectThirdByParams(extPO);
                        orderIdList = coinOrderList.stream().map(CoinOrderPO::getOrderId).collect(Collectors.toList());
                        break;
                    }
                }

                if (!orderIdList.isEmpty() && !StringUtils.isEmpty(countConfig)) {
                    ExSubDepositRecordExtPO extPO = new ExSubDepositRecordExtPO();
                    extPO.setCoinCode(Constants.COIN_CODE_BTC);
                    extPO.setOrderIdList(orderIdList);
                    extPO.setRecordStatus("wait_sub_cex_check");
                    List<ExSubDepositRecordPO> exSubDepositRecordList = exSubDepositRecordMapper.selectByOrderIdList(extPO);
                    if (NumberValidationUtils.compare(String.valueOf(exSubDepositRecordList.size()), countConfig) >= 0) {
                        throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
                    }
                }
            }

        }catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("OrderCountValidation.verify has error", e);
            throw e;
        }
    }
}
