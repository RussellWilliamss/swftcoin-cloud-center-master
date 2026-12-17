package com.swftcoin.swap.domain.aggr;

import cn.hutool.core.util.ObjectUtil;
import com.swftcoin.db.dao.coinOrder.CoinOrderExtPO;
import com.swftcoin.db.dao.coinOrder.CoinOrderPO;
import com.swftcoin.db.dao.userAccountThird.UserAccountThirdPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.KycDO;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Slf4j
@Data
public class OrderKycAggr {

    private OrderDO orderDO;

    private  KycDO kycDO;

    private KycTypeEnum kycTypeEnum;

    private ManagerUtils managerUtils;


    public  OrderKycAggr(OrderDO orderDO) {
        this.orderDO = orderDO;
        this.setKycDO(new KycDO(orderDO));
        this.setKycTypeEnum(chooseKycTpye());
        this.managerUtils = ServiceUtilMS.getManagerUtils();

    }

    /**
     * 没有登录并且不是 swftcoin 渠道的判定为第三方
     * @return
     */
    private KycTypeEnum chooseKycTpye() {
        if(!orderDO.getUserDO().isLogin()
                && !ObjectUtil.isEmpty(orderDO.getSourceFlag())
                && !orderDO.getSourceFlag().equals(Constants.SOURCE_FLAG_swftcoin)){

            return KycTypeEnum.THIRD;
        }else {
            this.setKycTypeEnum(KycTypeEnum.SWFT);
            return KycTypeEnum.SWFT;
        }
    }


    /**
     * 校验三方是否需要KYC
     * @return
     */
    public boolean checkIsKYC() {
        try {
            ManagerUtils managerUtils = ServiceUtilMS.getManagerUtils();
            //首先验证是否做过KYC
            UserAccountThirdPO thirdEntity = managerUtils.getUserAccountThirdMapper().findByUserNo(orderDO.getDestinationAddr().getAddr());
            UserAccountThirdPO thirdEntity2 = managerUtils.getUserAccountThirdMapper().findByUserNo(orderDO.getRefundAddr().getAddr());

            if ((thirdEntity != null && Constants.FLAG_Y.equals(thirdEntity.getKycState()))
                    ||  (thirdEntity2 != null && Constants.FLAG_Y.equals(thirdEntity2.getKycState()))) {
                log.info("OrderKycAggr.checkIsKYC third kyc is access. userNo: {}", orderDO.getDestinationAddr().getAddr());
                return true;
            }


            // btc等部分币种额度
            String otherConfigUSDT =
                    DataUtils.getConfig(Constants.THIRD_KYC_ADDITIONAL_AMT_USDT + "_" + orderDO.getSourceFlag() );

            String otherCoin = DataUtils.getConfig(Constants.CURRENCY_OF_ADDITIONAL_LIMIT, managerUtils);
            List otherCoinList = Arrays.asList(otherCoin.split(","));
            // 初始额度
            String initSwapAmt = CoinBalanceUtils.transferCoinBalance
                    (
                            orderDO.getDepositCoinCode().getCoinCode(),
                            Constants.COIN_CODE_USDT,
                            orderDO.getDepositCoinAmt()
                    );
            String otherTotalSwapAmt = "0";
            String totalSwapAmt = "0";
            if ((otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode()))
                    || otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getReceiveCoinCode().getCoinCode())))
                    &&  !StringUtils.isEmpty(otherConfigUSDT)   ){
                otherTotalSwapAmt = initSwapAmt;
            }else {
                totalSwapAmt =  initSwapAmt;
            }
            // 查询历史订单
            String nowDateStr = DateUtil.getStringByPattern(DateUtil.getNextDate(new Date(), -1), "yyyy-MM-dd HH:mm:ss");
            // 构造数据
            CoinOrderExtPO po = new CoinOrderExtPO();
            // 查询的订单状态
            List<CoinOrderPO> list = new ArrayList<>();
            List<String> detailStateList = new ArrayList<>();
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_wait_receive_send.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_wait_receive_confirm.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_receive_complete.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_ERROR.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_WAIT_KYC.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_wait_exchange_return.getCode());
            detailStateList.add(OrderDO.DetailStateEnum.DETAIL_STATE_wait_enough_send.getCode());
            // U的额度
            String configUSDT = DataUtils.getConfig(Constants.THIRD_KYC_AMT_USDT + "_" + orderDO.getSourceFlag());
            if (StringUtils.isEmpty(configUSDT)) {
                configUSDT = DataUtils.getConfig(Constants.THIRD_KYC_AMT_USDT, managerUtils);
            }

            po.setMinExchangeTime(nowDateStr);
            po.setDetailStateListIn(detailStateList);
            // 目标地址
            po.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
            // 退币地址
            po.setRefundAddr(orderDO.getRefundAddr().getAddr());


            // (1)根据设备号
            String riskEquipNoVal = DataUtils.getConfig(Constants.THIRD_KYC_RISK_EQUIP_NO);
            List<String> riskEquipNoList = Arrays.asList(riskEquipNoVal.split(","));
            // 校验设备号的渠道
            if (StringUtils.isEmpty(orderDO.getSourceFlag()) || !riskEquipNoList.contains(orderDO.getSourceFlag())) {
                po.setEquipmentNo(orderDO.getUserDO().getEquipmentNo());
            }
            // (2)根据IP判断
            String riskIpVal = DataUtils.getConfig(Constants.THIRD_KYC_RISK_IP, managerUtils);
            List<String> riskIpList = Arrays.asList(riskIpVal.split(","));
            if (!StringUtils.isEmpty(orderDO.getSourceFlag()) && riskIpList.contains(orderDO.getSourceFlag())) {
                po.setIp(orderDO.getUserDO().getIp());
            }



            list = managerUtils.getCoinOrderMapper().selectByKyc(po);

            if ((otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode()))
                    || otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getReceiveCoinCode().getCoinCode())))
                    &&  !StringUtils.isEmpty(otherConfigUSDT)   ){
                otherTotalSwapAmt = initSwapAmt;
                totalSwapAmt = "0";
            }else {
                otherTotalSwapAmt = "0";
                totalSwapAmt =  initSwapAmt;
            }
            for (CoinOrderPO hisEntity : list) {
                String hisCode = hisEntity.getDepositCoinCode();
                String hisAmt = hisEntity.getDepositCoinAmt();
                String hisReceiveCode = hisEntity.getReceiveCoinCode();
                String hisTransferDepoCode = ExchangeUtils.transferCoinCode(hisCode);
                String hisTransferReceCode = ExchangeUtils.transferCoinCode(hisReceiveCode);
                String eqUsdtAmt = CoinBalanceUtils.transferCoinBalance(hisCode, Constants.COIN_CODE_USDT, hisAmt);
                if ((otherCoinList.contains(hisTransferDepoCode) || otherCoinList.contains(hisTransferReceCode )) && !StringUtils.isEmpty(otherConfigUSDT) ) {
                    otherTotalSwapAmt = NumberValidationUtils.add(otherTotalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
                    if ( NumberValidationUtils.compare(otherTotalSwapAmt, otherConfigUSDT) > 0) {
                        log.info( "OrderKycAggr.checkIsKYC:  otherTotalSwapAmt:{}, "
                                + "otherConfigUSDT:{}", otherTotalSwapAmt,otherConfigUSDT );
                        return false;
                    }
                }else {
                    totalSwapAmt = NumberValidationUtils.add(totalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
                    if (NumberValidationUtils.compare(totalSwapAmt, configUSDT) > 0 ) {
                        log.info( "OrderKycAggr.checkIsKYC: totalSwapAmt:{}, configUSDT:{}", totalSwapAmt, configUSDT );
                        return false;
                    }
                }
            }



//            // (1)根据设备号
//            String riskEquipNoVal = DataUtils.getConfig(Constants.THIRD_KYC_RISK_EQUIP_NO);
//            List<String> riskEquipNoList = Arrays.asList(riskEquipNoVal.split(","));
//            // 校验设备号的渠道
//            if (StringUtils.isEmpty(orderDO.getSourceFlag()) || !riskEquipNoList.contains(orderDO.getSourceFlag())) {
//                po.setMinExchangeTime(nowDateStr);
//                po.setEquipmentNo(orderDO.getUserDO().getEquipmentNo());
//                po.setDetailStateListIn(detailStateList);
//                list = managerUtils.getCoinOrderMapper().selectByParams(po);
//                for (CoinOrderPO hisEntity : list) {
//                    String hisCode = hisEntity.getDepositCoinCode();
//                    String hisAmt = hisEntity.getDepositCoinAmt();
//                    String hisReceiveCode = hisEntity.getReceiveCoinCode();
//                    String hisTransferDepoCode = ExchangeUtils.transferCoinCode(hisCode);
//                    String hisTransferReceCode = ExchangeUtils.transferCoinCode(hisReceiveCode);
//                    String eqUsdtAmt = CoinBalanceUtils.transferCoinBalance(hisCode, Constants.COIN_CODE_USDT, hisAmt);
//                    if ((otherCoinList.contains(hisTransferDepoCode) || otherCoinList.contains(hisTransferReceCode )) && !StringUtils.isEmpty(otherConfigUSDT)){
//                        otherTotalSwapAmt = NumberValidationUtils.add(otherTotalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if ( NumberValidationUtils.compare(otherTotalSwapAmt, otherConfigUSDT) > 0) {
//                            log.info( "OrderKycAggr.checkIsKYC:  otherTotalSwapAmt:{}, "
//                                    + "otherConfigUSDT:{}", otherTotalSwapAmt,otherConfigUSDT );
//                            return false;
//                        }
//                    }else {
//                        totalSwapAmt = NumberValidationUtils.add(totalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if (NumberValidationUtils.compare(totalSwapAmt, configUSDT) > 0 ) {
//                            log.info( "OrderKycAggr.checkIsKYC: totalSwapAmt:{}, configUSDT:{}", totalSwapAmt, configUSDT );
//                            return false;
//                        }
//                    }
//                }
//
//            }
//
//            // (2)根据IP判断
//            String riskIpVal = DataUtils.getConfig(Constants.THIRD_KYC_RISK_IP, managerUtils);
//            List<String> riskIpList = Arrays.asList(riskIpVal.split(","));
//            if (!StringUtils.isEmpty(orderDO.getSourceFlag()) && riskIpList.contains(orderDO.getSourceFlag())) {
//                po = new CoinOrderExtPO();
//                po.setMinExchangeTime(nowDateStr);
//                po.setIp(orderDO.getUserDO().getIp());
//                po.setDetailStateListIn(detailStateList);
//                list = managerUtils.getCoinOrderMapper().selectByParams(po);
//                if ((otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode()))
//                             || otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getReceiveCoinCode().getCoinCode())))
//                        &&  !StringUtils.isEmpty(otherConfigUSDT)   ){
//                    otherTotalSwapAmt = initSwapAmt;
//                    totalSwapAmt = "0";
//                }else {
//                    otherTotalSwapAmt = "0";
//                    totalSwapAmt =  initSwapAmt;
//                }
//                for (CoinOrderPO hisEntity : list) {
//                    String hisCode = hisEntity.getDepositCoinCode();
//                    String hisAmt = hisEntity.getDepositCoinAmt();
//                    String hisReceiveCode = hisEntity.getReceiveCoinCode();
//                    String hisTransferDepoCode = ExchangeUtils.transferCoinCode(hisCode);
//                    String hisTransferReceCode = ExchangeUtils.transferCoinCode(hisReceiveCode);
//                    String eqUsdtAmt = CoinBalanceUtils.transferCoinBalance(hisCode, Constants.COIN_CODE_USDT, hisAmt);
//                    if ((otherCoinList.contains(hisTransferDepoCode) || otherCoinList.contains(hisTransferReceCode )) && !StringUtils.isEmpty(otherConfigUSDT) ) {
//                        otherTotalSwapAmt = NumberValidationUtils.add(otherTotalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if ( NumberValidationUtils.compare(otherTotalSwapAmt, otherConfigUSDT) > 0) {
//                            log.info( "OrderKycAggr.checkIsKYC:  otherTotalSwapAmt:{}, "
//                                    + "otherConfigUSDT:{}", otherTotalSwapAmt,otherConfigUSDT );
//                            return false;
//                        }
//                    }else {
//                        totalSwapAmt = NumberValidationUtils.add(totalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if (NumberValidationUtils.compare(totalSwapAmt, configUSDT) > 0 ) {
//                            log.info( "OrderKycAggr.checkIsKYC: totalSwapAmt:{}, configUSDT:{}", totalSwapAmt, configUSDT );
//                            return false;
//                        }
//                    }
//                }
//
//            }
//            // (3)根据收币地址判断
//            if (!StringUtils.isEmpty(orderDO.getReceiveCoinCode())) {
//                po = new CoinOrderExtPO();
//                po.setMinExchangeTime(nowDateStr);
//                po.setDestinationAddr(orderDO.getDestinationAddr().getAddr());
//                po.setDetailStateListIn(detailStateList);
//                list = managerUtils.getCoinOrderMapper().selectByParams(po);
//                if ((otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getDepositCoinCode().getCoinCode()))
//                             || otherCoinList.contains( ExchangeUtils.transferCoinCode(orderDO.getReceiveCoinCode().getCoinCode())))
//                        &&  !StringUtils.isEmpty(otherConfigUSDT)   ){
//                    otherTotalSwapAmt = initSwapAmt;
//                    totalSwapAmt = "0";
//                }else {
//                    otherTotalSwapAmt = "0";
//                    totalSwapAmt =  initSwapAmt;
//                }
//                for (CoinOrderPO hisEntity : list) {
//                    String hisCode = hisEntity.getDepositCoinCode();
//                    String hisAmt = hisEntity.getDepositCoinAmt();
//                    String hisReceiveCode = hisEntity.getReceiveCoinCode();
//                    String hisTransferDepoCode = ExchangeUtils.transferCoinCode(hisCode);
//                    String hisTransferReceCode = ExchangeUtils.transferCoinCode(hisReceiveCode);
//                    String eqUsdtAmt = CoinBalanceUtils.transferCoinBalance(hisCode, Constants.COIN_CODE_USDT, hisAmt);
//                    if ((otherCoinList.contains(hisTransferDepoCode) || otherCoinList.contains(hisTransferReceCode )) && !StringUtils.isEmpty(otherConfigUSDT) ) {
//                        otherTotalSwapAmt = NumberValidationUtils.add(otherTotalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if ( NumberValidationUtils.compare(otherTotalSwapAmt, otherConfigUSDT) > 0) {
//                            log.info( "OrderKycAggr.checkIsKYC:  otherTotalSwapAmt:{}, "
//                                    + "otherConfigUSDT:{}", otherTotalSwapAmt,otherConfigUSDT );
//                            return false;
//                        }
//                    }else {
//                        totalSwapAmt = NumberValidationUtils.add(totalSwapAmt, eqUsdtAmt, Constants.SYS_DECIMAL_NUMBER_6);
//                        if (NumberValidationUtils.compare(totalSwapAmt, configUSDT) > 0 ) {
//                            log.info( "OrderKycAggr.checkIsKYC: totalSwapAmt:{}, configUSDT:{}", totalSwapAmt, configUSDT );
//                            return false;
//                        }
//                    }
//                }
//            }
        } catch (Exception e) {
            log.error("OrderKycAggr.checkIsKYC: has Exception: ", e);
            return false;
        }
        return true;
    }


    public enum KycTypeEnum {

        THIRD("THIRD", "第三方"),
        SWFT("SWFT", "SWFT内部"),

        ;
        private String code;
        private String value;

        KycTypeEnum(String code, String value) {
            this.code = code;
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public String getCode() {
            return code;
        }

        public static OrderKycAggr.KycTypeEnum getEnumByCode(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (OrderKycAggr.KycTypeEnum value : values()) {
                if(value.getCode().equals(type)){
                    return value;
                }
            }
            return null;
        }
    }

}
