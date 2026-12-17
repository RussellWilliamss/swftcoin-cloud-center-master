package com.swftcoin.swap.application.applicationservice;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import com.swftcoin.db.dao.stakingAddress.StakingAddressExtPo;
import com.swftcoin.db.dao.stakingAddress.StakingAddressMapper;
import com.swftcoin.db.dao.stakingAddress.StakingAddressPo;
import com.swftcoin.db.dao.stakingConfig.StakingConfigExtPo;
import com.swftcoin.db.dao.stakingConfig.StakingConfigMapper;
import com.swftcoin.db.dao.stakingConfig.StakingConfigPo;
import com.swftcoin.db.dao.stakingOrder.StakingOrderExtPO;
import com.swftcoin.db.dao.stakingOrder.StakingOrderMapper;
import com.swftcoin.db.dao.stakingOrder.StakingOrderPO;
import com.swftcoin.db.dao.stakingTxRecord.StakingTxRecordExtPo;
import com.swftcoin.db.dao.stakingTxRecord.StakingTxRecordMapper;
import com.swftcoin.db.dao.stakingTxRecord.StakingTxRecordPo;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.staking.*;
import com.swftcoin.swap.api.vo.staking.*;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.common.utils.locker.RedissLockUtil;
import com.swftcoin.swap.domain.model.staking.StakingOrderDO;
import com.swftcoin.swap.domain.model.staking.StakingTxRecordDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.StakingOrderRepository;
import com.swftcoin.swap.infrastructure.client.tronify.TronifyClient;
import com.swftcoin.swap.infrastructure.client.tronify.req.NulsPledgeReq;
import com.swftcoin.swap.infrastructure.client.tronify.req.TronifyPledgeReq;
import com.swftcoin.swap.infrastructure.client.tronify.resp.NulsTransactionResp;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyPledgeResp;
import com.swftcoin.swap.infrastructure.client.tronify.resp.TronifyTransactionResp;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class StakingApplicationService {

    private static final String REDIS_LOCK_STAKING_TRANSFER_REVENUE = "lock-staking-transfer-revenue:";

    private static final String REDIS_LOCK_STAKING_WITHDRAW_FUND = "lock-staking-withdraw-fund:";

    private static final String REDIS_LOCK_STAKING_RENEWAL = "lock-staking-renewal:";

    @Autowired
    private TronifyClient tronifyClient;
    @Autowired
    private StakingOrderMapper stakingOrderMapper;
    @Autowired
    private StakingOrderRepository stakingOrderRepository;
    @Autowired
    private StakingConfigMapper stakingConfigMapper;
    @Autowired
    private StakingTxRecordMapper stakingTxRecordMapper;
    @Autowired
    private StakingAddressMapper stakingAddressMapper;
    @Autowired
    private ManagerUtils managerUtils;

    private static String contractAddress = "TTV5qBAxekwQ546axyRjY93pU3dmo2eVa2";

    @SneakyThrows
    public TronifyPledgeResp pledge(PledgeReq req) {
        //查配置信息
        StakingConfigPo configPo = stakingConfigMapper.selectByPrimaryKey(req.getConfigId());
        BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(configPo), ResponseErrorCodeEnum.LLEGAL_REQUEST);
        BusinessException.thorwExceptionIfNotEquals(configPo.getCoinCode(), req.getDepositCoinCode(),
                ResponseErrorCodeEnum.LLEGAL_REQUEST);

        // 校验配置锁仓数量
        String lockPosition = configPo.getLockPosition();
        String coinCode = configPo.getCoinCode();
        String redemptionDays = configPo.getRedemptionDays();
        String totalDepositAmt = stakingOrderMapper.totalDepositAmtByCoinCode(coinCode, redemptionDays);
        if (StringUtils.isEmpty(totalDepositAmt)){
            totalDepositAmt = "0";
        }

        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && "NULS".equals(req.getDepositCoinCode())){
            //地址是否合法
            BusinessException.thorwExceptionIfFalse(VerifyUtils.isTNulsTypeAddress(req.getUserAddress()), ResponseErrorCodeEnum.ADDRESS_INVALID);
            totalDepositAmt = NumberValidationUtils.add(totalDepositAmt,
                    req.getDepositCoinAmt().toString() , Constants.SYS_DECIMAL_NUMBER_2);
            BusinessException.thorwExceptionIfTrue(
                    NumberValidationUtils.compare(totalDepositAmt, lockPosition) > 0,
                    ResponseErrorCodeEnum.CODE1055);
        } else {
            //地址是否合法
            BusinessException.thorwExceptionIfFalse(VerifyUtils.verifyAddressByCode(req.getUserAddress(), req.getDepositCoinCode()), ResponseErrorCodeEnum.ADDRESS_INVALID);
            BusinessException.thorwExceptionIfTrue(
                    NumberUtil.compare(NumberUtil.mul(configPo.getMinDepositAmt(), "1000000").longValue(),req.getDepositCoinAmt())>0,
                    ResponseErrorCodeEnum.CODE216);
            BusinessException.thorwExceptionIfTrue(
                    NumberUtil.compare(NumberUtil.mul(configPo.getMaxDepositAmt(), "1000000").longValue(),req.getDepositCoinAmt())<0,
                    ResponseErrorCodeEnum.CODE216);
            totalDepositAmt = NumberValidationUtils.add(totalDepositAmt,
                    NumberUtil.toStr(NumberUtil.div(req.getDepositCoinAmt().toString(), "1000000")) , Constants.SYS_DECIMAL_NUMBER_2);
            BusinessException.thorwExceptionIfTrue(
                    NumberValidationUtils.compare(totalDepositAmt, lockPosition) > 0,
                    ResponseErrorCodeEnum.CODE1055);
        }

        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && "NULS".equals(req.getDepositCoinCode())) {
            TronifyPledgeReq nulsReq = new TronifyPledgeReq();
            nulsReq.setAmount(req.getDepositCoinAmt().toString());
            nulsReq.setUserAddress(req.getUserAddress());
            nulsReq.setProductId(req.getConfigId().toString());
            return tronifyClient.pledgeNuls(nulsReq);
        } else {
            TronifyPledgeReq tronifyPledgeReq = new TronifyPledgeReq();
            tronifyPledgeReq.setAmount(req.getDepositCoinAmt().toString());
            tronifyPledgeReq.setUserAddress(req.getUserAddress());
            return tronifyClient.pledge(tronifyPledgeReq);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public String repairOrder(RepairOrderAddr req) {
        StakingConfigExtPo extPo = new StakingConfigExtPo();
        extPo.setCoinCode(req.getCoinCode());
        extPo.setRedemptionDays(req.getRedemptionDays());
        List<StakingConfigPo> stakingConfigPos = stakingConfigMapper.selectByParams(extPo);
        BusinessException.thorwExceptionIfTrue(stakingConfigPos.isEmpty(), ResponseErrorCodeEnum.CODE50022);
        StakingConfigPo configPo = stakingConfigPos.get(0);

        AddOrderReq addOrderReq = new AddOrderReq();
        addOrderReq.setHash(req.getHash());
        addOrderReq.setDepositCoinCode(req.getCoinCode());
        addOrderReq.setConfigId(configPo.getId());
        addOrderReq.setUtmSource("null");
        addOrderReq.setSourceFlag("management");

        return addOrder(addOrderReq);
    }

    @Transactional(rollbackFor = Exception.class)
    public String addOrder(AddOrderReq req) {
        //登录模型
        UserLoginDO userDO = new UserLoginDO(req).build();
        //订单模型
        StakingOrderDO orderDO = new StakingOrderDO(req, userDO);
        String hash = orderDO.getHash();
        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && "NULS".equals(req.getDepositCoinCode())) {
            //检查格式
            BusinessException.thorwExceptionIfFalse(HashVerifyUtils.checkNulsHash(hash), ResponseErrorCodeEnum.CODE50019);
        } else {
            //检查格式
            BusinessException.thorwExceptionIfFalse(HashVerifyUtils.checkTronHash(hash), ResponseErrorCodeEnum.CODE50019);
        }
        //校验hash是否已经上传过
        List<StakingOrderPO> poList = stakingOrderMapper.selectLikeByHash(hash.substring(hash.length()/2));
        BusinessException.thorwExceptionIfFalse(CollUtil.isEmpty(poList), ResponseErrorCodeEnum.CODE50011);
        //查配置信息
        StakingConfigPo configPo = stakingConfigMapper.selectByPrimaryKey(req.getConfigId());
        BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(configPo), ResponseErrorCodeEnum.LLEGAL_REQUEST);
        BusinessException.thorwExceptionIfNotEquals(configPo.getCoinCode(), orderDO.getCoinCode(),
                ResponseErrorCodeEnum.LLEGAL_REQUEST);


        String realAmount = "0";
        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && "NULS".equals(req.getDepositCoinCode())) {
            NulsTransactionResp nulsTransaction = tronifyClient.getNulsTransaction(hash);
            if (StringUtils.isEmpty(nulsTransaction.getBaseFree())) {
                nulsTransaction.setBaseFree("0");
            }
            BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(nulsTransaction), ResponseErrorCodeEnum.CODE50020);
            realAmount = NumberValidationUtils.divide(nulsTransaction.getTransferTo(), "100000000", Constants.SYS_DECIMAL_NUMBER_7);
            realAmount = NumberValidationUtils.subtract(realAmount, nulsTransaction.getBaseFree(), Constants.SYS_DECIMAL_NUMBER_7);
            orderDO.setToAddress(nulsTransaction.getTo());
            orderDO.setAddress(nulsTransaction.getFrom());
            orderDO.setStakingAddress(nulsTransaction.getTo());
        } else {
            //检查hash信息
            TronifyTransactionResp transactionResp = tronifyClient.getTransaction(hash);
            BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(transactionResp), ResponseErrorCodeEnum.CODE50020);
            BusinessException.thorwExceptionIfNotEquals(transactionResp.getStatus(), "0", ResponseErrorCodeEnum.CODE50021);
            realAmount = NumberValidationUtils.divide(transactionResp.getAmount(), "1000000", Constants.SYS_DECIMAL_NUMBER_7);
            orderDO.setNonce(transactionResp.getNonce());
            orderDO.setToAddress(transactionResp.getContractAddress());
            orderDO.setAddress(transactionResp.getSender());
            orderDO.setStakingAddress(transactionResp.getReceiver());
        }

        // 校验配置锁仓数量
        String lockPosition = configPo.getLockPosition();
        String coinCode = configPo.getCoinCode();
        String redemptionDays = configPo.getRedemptionDays();
        String totalDepositAmt = stakingOrderMapper.totalDepositAmtByCoinCode(coinCode, redemptionDays);
        if (StringUtils.isEmpty(totalDepositAmt)){
            totalDepositAmt = "0";
        }
        totalDepositAmt = NumberValidationUtils.add(totalDepositAmt, realAmount, Constants.SYS_DECIMAL_NUMBER_2);
        BusinessException.thorwExceptionIfTrue(
                NumberValidationUtils.compare(totalDepositAmt, lockPosition) > 0,
                ResponseErrorCodeEnum.CODE1055);

        //校验最小存币数
        String minDepositAmt = configPo.getMinDepositAmt();
        BusinessException.thorwExceptionIfTrue(
                NumberValidationUtils.compare(minDepositAmt, realAmount) > 0,
                ResponseErrorCodeEnum.CODE216);

        orderDO.setAmount(realAmount);
        orderDO.setInterestRate(configPo.getInterestRate());
        orderDO.setRedemptionDays(configPo.getRedemptionDays());
        //入库
        orderDO.setDepositTime(new Date());
        orderDO.setTotalRevenue(
                NumberValidationUtils.multiply(
                        NumberValidationUtils.multiply(orderDO.getAmount(), orderDO.getInterestRate(), Constants.SYS_DECIMAL_NUMBER_7),
                        NumberValidationUtils.subtract(orderDO.getRedemptionDays(), "1", Constants.SYS_DECIMAL_NUMBER_7),
                        Constants.SYS_DECIMAL_NUMBER_7)
                );
        orderDO.setUnreceivedRevenue("0");
        orderDO.setLastRevenue("0");
        orderDO.setStatus(StakingOrderDO.OrderStatusEnum.assign_address.getCode());
        orderDO.setCreateTime(new Date());

        String host = "";
        String platformSource  = userDO.getRequest().getHeader("Origin");
        if (!StringUtils.isEmpty(platformSource)) {
            // https://defi.swftc.pro
            host = platformSource.substring(platformSource.indexOf("//") + 2).split(":")[0];
        }
        if(StringUtils.isEmpty(host)){
            platformSource = "api" + "_swft_" + req.getSourceFlag() + "_" + req.getUtmSource();
        }else {
            platformSource = host + "_swft_" + req.getSourceFlag() + "_" + req.getUtmSource();
        }
        orderDO.setPlatformSource(platformSource);
        orderDO.setSource(req.getSourceFlag());
        if (!StringUtils.isEmpty(req.getRenewalDays())){
            orderDO.setRenewalDays(req.getRenewalDays());
        } else {
            orderDO.setRenewalDays("0");
        }
        stakingOrderRepository.save(orderDO);
        log.info("StakingOrder.insert:{}", orderDO);

        //入库流水表
        StakingTxRecordPo txRecord = new StakingTxRecordPo();
        txRecord.setUuid(UUID.randomUUID().toString().replace("-", ""));
        txRecord.setOrderId(orderDO.getOrderId());
        txRecord.setAddress(orderDO.getAddress());
        txRecord.setCoinCode(orderDO.getCoinCode());
        txRecord.setOperationType(StakingTxRecordDO.OperationTypeEnum.IN.getCode());
        txRecord.setChangeBalance(orderDO.getAmount());
        txRecord.setChangeBefore("0");
        txRecord.setChangeAfter(orderDO.getAmount());
        txRecord.setFlowType(StakingTxRecordDO.FlowTypeEnum.deposit_send.getCode());
        txRecord.setStatus(StakingTxRecordDO.StatusEnum.complete.getCode());
        txRecord.setHash(orderDO.getHash());
        txRecord.setCreateTime(new Date());
        stakingTxRecordMapper.insertSelective(txRecord);
        log.info("StakingTxRecord.insert:{}", txRecord);

        if (!StringUtils.isEmpty(req.getDepositCoinCode()) && "NULS".equals(req.getDepositCoinCode())) {
            NulsPledgeReq nulsPledgeReq = new NulsPledgeReq();
            nulsPledgeReq.setOrderId(orderDO.getOrderId());
            nulsPledgeReq.setAddress(orderDO.getToAddress());
            tronifyClient.pledgeNulsListenOrder(nulsPledgeReq);
        }
        return orderDO.getOrderId();
    }

    @Transactional(rollbackFor = Exception.class)
    public String transferRevenue(TransferRevenueReq req) {

        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_STAKING_TRANSFER_REVENUE + req.getOrderId(),
                0,
                10)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }

        StakingOrderPO orderPO = stakingOrderMapper.selectByOrderId(req.getOrderId());
        BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(orderPO), ResponseErrorCodeEnum.ORDER_NOT_EXIST);
        BusinessException.thorwExceptionIfNotEquals(orderPO.getAddress(), req.getAddress(), ResponseErrorCodeEnum.OPERATION_FAILED);
        BusinessException.thorwExceptionIfNotEquals(orderPO.getStatus(),
                StakingOrderDO.OrderStatusEnum.management_proceed.getCode(), ResponseErrorCodeEnum.OPERATION_FAILED);
        StakingConfigExtPo configParam = new StakingConfigExtPo();
        configParam.setCoinCode(orderPO.getCoinCode());
        configParam.setRedemptionDays(orderPO.getRedemptionDays());
        List<StakingConfigPo> configPoList = stakingConfigMapper.selectByParams(configParam);
        BusinessException.thorwExceptionIfTrue(CollUtil.isEmpty(configPoList), ResponseErrorCodeEnum.LLEGAL_REQUEST);
        StakingConfigPo configPo = configPoList.get(0);
        //todo code要新加
        BusinessException.thorwExceptionIfTrue(
                NumberUtil.compare(Double.parseDouble(orderPO.getUnreceivedRevenue()),Double.parseDouble(configPo.getMinWithdrawAmt()))<0,
                ResponseErrorCodeEnum.CODE50023);
        //检查流水表
        StakingTxRecordExtPo txRecordExtPo = new StakingTxRecordExtPo();
        txRecordExtPo.setOrderId(orderPO.getOrderId());
        txRecordExtPo.setFlowType(StakingTxRecordDO.FlowTypeEnum.earnings_withdraw.getCode());
        txRecordExtPo.setStatus(StakingTxRecordDO.StatusEnum.pending.getCode());
        List<StakingTxRecordPo> txRecordPoList = stakingTxRecordMapper.selectByParams(txRecordExtPo);
        BusinessException.thorwExceptionIfFalse(CollUtil.isEmpty(txRecordPoList), ResponseErrorCodeEnum.LLEGAL_REQUEST);

        StakingTxRecordExtPo extPo = new StakingTxRecordExtPo();
        extPo.setOrderId(orderPO.getOrderId());
        extPo.setAddress(orderPO.getAddress());
        List<StakingTxRecordPo> recordPoList = stakingTxRecordMapper.selectByParams(extPo);
        //订单表改状态
        StakingOrderPO updateOrder = new StakingOrderPO();
        updateOrder.setId(orderPO.getId());
        updateOrder.setUnreceivedRevenue("0");
        updateOrder.setLastRevenue(orderPO.getUnreceivedRevenue());
        stakingOrderMapper.updateByPrimaryKeySelective(updateOrder);
        log.info("StakingOrder.update:{}", updateOrder);
        //流水表新增
        StakingTxRecordPo txRecordPo = new StakingTxRecordPo();
        txRecordPo.setUuid(UUID.randomUUID().toString().replace("-", ""));
        txRecordPo.setOrderId(orderPO.getOrderId());
        txRecordPo.setAddress(orderPO.getAddress());
        txRecordPo.setCoinCode(orderPO.getCoinCode());
        txRecordPo.setOperationType(StakingTxRecordDO.OperationTypeEnum.OUT.getCode());
        txRecordPo.setChangeBalance(orderPO.getUnreceivedRevenue());

        if (recordPoList.isEmpty()) {
            txRecordPo.setChangeBefore("0");
            txRecordPo.setChangeAfter(NumberValidationUtils.subtract(orderPO.getUnreceivedRevenue(), orderPO.getLastRevenue(), Constants.SYS_DECIMAL_NUMBER_7));
        }else {
            StakingTxRecordPo stakingTxRecordPo = recordPoList.get(0);
            txRecordPo.setChangeBefore(stakingTxRecordPo.getChangeAfter());
            txRecordPo.setChangeAfter(NumberValidationUtils.subtract(stakingTxRecordPo.getChangeAfter(), txRecordPo.getChangeBalance(), Constants.SYS_DECIMAL_NUMBER_7));
        }

        txRecordPo.setFlowType(StakingTxRecordDO.FlowTypeEnum.earnings_withdraw.getCode());
        txRecordPo.setStatus(StakingTxRecordDO.StatusEnum.pending.getCode());
        txRecordPo.setCreateTime(new Date());
        stakingTxRecordMapper.insertSelective(txRecordPo);
        log.info("StakingTxRecord.insert:{}", txRecordPo);
        return Constants.SUCCESS;
    }

    @Transactional(rollbackFor = Exception.class)
    public String withdrawFund(WithdrawFundReq req) {

        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_STAKING_WITHDRAW_FUND + req.getOrderId(),
                0,
                10)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }

        StakingOrderPO orderPO = stakingOrderMapper.selectByOrderId(req.getOrderId());
        BusinessException.thorwExceptionIfTrue(ObjectUtils.isEmpty(orderPO), ResponseErrorCodeEnum.ORDER_NOT_EXIST);
        BusinessException.thorwExceptionIfNotEquals(orderPO.getAddress(), req.getAddress(), ResponseErrorCodeEnum.OPERATION_FAILED);
        BusinessException.thorwExceptionIfNotEquals(orderPO.getStatus(), StakingOrderDO.OrderStatusEnum.wait_receive_send.getCode(), ResponseErrorCodeEnum.OPERATION_FAILED);
        //订单表改状态
        StakingOrderPO updateOrder = new StakingOrderPO();
        updateOrder.setId(orderPO.getId());
        updateOrder.setStatus(StakingOrderDO.OrderStatusEnum.wait_receive_confirm.getCode());
        updateOrder.setUnreceivedRevenue("0");
        updateOrder.setLastRevenue(orderPO.getUnreceivedRevenue());
        stakingOrderMapper.updateByPrimaryKeySelective(updateOrder);
        log.info("StakingOrder.update:{}", updateOrder);
        StakingTxRecordExtPo extPo = new StakingTxRecordExtPo();
        extPo.setOrderId(orderPO.getOrderId());
        extPo.setAddress(orderPO.getAddress());
        List<StakingTxRecordPo> recordPoList = stakingTxRecordMapper.selectByParams(extPo);
        StakingTxRecordPo txRecordPo = new StakingTxRecordPo();
        if (NumberUtil.compare(Double.parseDouble(orderPO.getUnreceivedRevenue()), 0) > 0) {
            //流水表新增收益
            txRecordPo.setUuid(UUID.randomUUID().toString().replace("-", ""));
            txRecordPo.setOrderId(orderPO.getOrderId());
            txRecordPo.setAddress(orderPO.getAddress());
            txRecordPo.setCoinCode(orderPO.getCoinCode());
            txRecordPo.setOperationType(StakingTxRecordDO.OperationTypeEnum.OUT.getCode());
            txRecordPo.setChangeBalance(orderPO.getUnreceivedRevenue());
            if (recordPoList.isEmpty()) {
                txRecordPo.setChangeBefore("0");
                txRecordPo.setChangeAfter(NumberValidationUtils.subtract(orderPO.getUnreceivedRevenue(), orderPO.getLastRevenue(), Constants.SYS_DECIMAL_NUMBER_7));
            }else {
                StakingTxRecordPo stakingTxRecordPo = recordPoList.get(0);
                txRecordPo.setChangeBefore(stakingTxRecordPo.getChangeAfter());
                txRecordPo.setChangeAfter(NumberValidationUtils.subtract(txRecordPo.getChangeBefore(), txRecordPo.getChangeBalance(), Constants.SYS_DECIMAL_NUMBER_7));
            }
            txRecordPo.setFlowType(StakingTxRecordDO.FlowTypeEnum.earnings_withdraw.getCode());
            txRecordPo.setStatus(StakingTxRecordDO.StatusEnum.pending.getCode());
            txRecordPo.setCreateTime(new Date());
            txRecordPo.setUpdateTime(new Date());
            stakingTxRecordMapper.insertSelective(txRecordPo);
            log.info("StakingTxRecord.insert:{}", txRecordPo);
        }
        //流水表新增本金提取
        StakingTxRecordPo txRecordPo2 = new StakingTxRecordPo();
        txRecordPo2.setUuid(UUID.randomUUID().toString().replace("-", ""));
        txRecordPo2.setOrderId(orderPO.getOrderId());
        txRecordPo2.setAddress(orderPO.getAddress());
        txRecordPo2.setCoinCode(orderPO.getCoinCode());
        txRecordPo2.setOperationType(StakingTxRecordDO.OperationTypeEnum.OUT.getCode());
        txRecordPo2.setChangeBalance(orderPO.getAmount());
        if (NumberUtil.compare(Double.parseDouble(orderPO.getUnreceivedRevenue()), 0) > 0 && !StringUtils.isEmpty(txRecordPo2.getChangeBefore())) {
            txRecordPo2.setChangeBefore(txRecordPo.getChangeAfter());
            txRecordPo2.setChangeAfter(NumberValidationUtils.subtract(txRecordPo2.getChangeBefore(), txRecordPo2.getChangeBalance(), Constants.SYS_DECIMAL_NUMBER_7));
        }else {
            StakingTxRecordPo stakingTxRecordPo = recordPoList.get(0);
            txRecordPo2.setChangeBefore(stakingTxRecordPo.getChangeAfter());
            txRecordPo2.setChangeAfter(NumberValidationUtils.subtract(txRecordPo2.getChangeBefore(), txRecordPo2.getChangeBalance(), Constants.SYS_DECIMAL_NUMBER_7));
        }
        txRecordPo2.setFlowType(StakingTxRecordDO.FlowTypeEnum.receive_send.getCode());
        txRecordPo2.setStatus(StakingTxRecordDO.StatusEnum.pending.getCode());
        txRecordPo2.setCreateTime(new Date());
        txRecordPo2.setUpdateTime(new Date());
        stakingTxRecordMapper.insertSelective(txRecordPo2);
        log.info("StakingTxRecord.insert:{}", txRecordPo2);
        return Constants.SUCCESS;
    }

    public ProjectListVos queryProjectList() {
        StakingConfigExtPo extPo = new StakingConfigExtPo();
        extPo.setIsOpen("Y");
        List<StakingConfigPo> stakingConfigPos = stakingConfigMapper.selectByParams(extPo);
        // 根据利率排序
        stakingConfigPos = stakingConfigPos.stream().sorted((o1, o2) -> NumberValidationUtils.compare(o2.getInterestRate(), o1.getInterestRate())).collect(Collectors.toList());
        List<ProjectListVo> vos = new ArrayList<>();
        ProjectListVos projectListVos = new ProjectListVos();
        String totalLockPosition = "0";
        String totalRevenue = "0";
        for (StakingConfigPo po : stakingConfigPos) {
            // 总锁仓数
            String totalAmt = stakingOrderMapper.totalDepositAmtByCoinCode(po.getCoinCode(), po.getRedemptionDays());
            totalAmt = StringUtils.isEmpty(totalAmt) ? "0": totalAmt;
            String usdAmt = CoinBalanceUtils.transferCoinBalance(po.getCoinCode(), "USDT", totalAmt);
            totalLockPosition = NumberValidationUtils.add(totalLockPosition, usdAmt, Constants.SYS_DECIMAL_NUMBER_2);

            // 总收益数
            String totalRevenueAmt = stakingOrderMapper.totalRevenueAmtByCoinCode(po.getCoinCode(), po.getRedemptionDays());
            totalRevenueAmt = StringUtils.isEmpty(totalRevenueAmt) ? "0": totalRevenueAmt;
            String totalRevenueUSDAmt = CoinBalanceUtils.transferCoinBalance(po.getCoinCode(), "USDT", totalRevenueAmt);
            totalRevenue = NumberValidationUtils.add(totalRevenue, totalRevenueUSDAmt, Constants.SYS_DECIMAL_NUMBER_2);

            ProjectListVo vo = new ProjectListVo();
            vo.setId(po.getId().toString());
            vo.setCoinCode(po.getCoinCode());
            vo.setLockPosition(po.getLockPosition());
            vo.setMinWithdrawAmt(po.getMinWithdrawAmt());
            vo.setMinDepositAmt(po.getMinDepositAmt());
            vo.setMaxDepositAmt(po.getMaxDepositAmt());
            vo.setInterestRate(po.getInterestRate());
            vo.setRedemptionDays(po.getRedemptionDays());
            vo.setTotalDepositAmt(totalAmt);
            vos.add(vo);
        }
        projectListVos.setTotalLockPosition(totalLockPosition);
        projectListVos.setTotalRevenue(totalRevenue);
        projectListVos.setProjectList(vos);
        return projectListVos;
    }

    public PositionListVos queryPositionList(PositionListReq req) {
        PositionListVos positionListVos = new PositionListVos();
        String totalLockPosition = "0";
        String totalUnreceivedRevenue = "0";
        List<PositionListVo> vos = new ArrayList<>();
        String address = req.getAddress();
        if (StringUtils.isEmpty(address)){
            positionListVos.setTotalLockPosition(totalLockPosition);
            positionListVos.setTotalUnreceivedRevenue(totalUnreceivedRevenue);
            positionListVos.setPositionListVos(vos);
            return positionListVos;
        }
        StakingOrderExtPO extPo = new StakingOrderExtPO();
        extPo.setAddress(address);
        extPo.setStatus("receive_complete");
        List<StakingOrderPO> stakingOrderPos = stakingOrderMapper.queryPositionList(extPo);

        for (StakingOrderPO po : stakingOrderPos) {

            if (!"receive_complete".equals(po.getStatus())) {
                // 个人总锁仓数
                String usdAmt = CoinBalanceUtils.transferCoinBalance(po.getCoinCode(), "USDT", po.getAmount());
                usdAmt = StringUtils.isEmpty(usdAmt) ? "0" : usdAmt;
                totalLockPosition = NumberValidationUtils.add(totalLockPosition, usdAmt, Constants.SYS_DECIMAL_NUMBER_2);

                //个人未提取收益数
                String totalUnreceivedRevenueUSDAmt = CoinBalanceUtils.transferCoinBalance(po.getCoinCode(), "USDT", po.getUnreceivedRevenue());
                totalUnreceivedRevenueUSDAmt = StringUtils.isEmpty(totalUnreceivedRevenueUSDAmt) ? "0" : totalUnreceivedRevenueUSDAmt;
                totalUnreceivedRevenue = NumberValidationUtils.add(totalUnreceivedRevenue, totalUnreceivedRevenueUSDAmt, Constants.SYS_DECIMAL_NUMBER_2);
            }
            Date nextDate = DateUtil.getNextDate(po.getDepositTime(), Integer.parseInt(po.getRedemptionDays()));

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(nextDate);
            if (calendar.get(Calendar.HOUR_OF_DAY) >= 12){
                calendar.add(Calendar.DATE, 1);
            }
            calendar.set(Calendar.HOUR_OF_DAY,12);
            calendar.set(Calendar.MINUTE,0);
            calendar.set(Calendar.SECOND,0);

            String ransomTime = DateUtil.getStringByPattern(calendar.getTime(), "yyyy-MM-dd HH:mm");

            String depositTime = DateUtil.getStringByPattern(po.getDepositTime(), "yyyy-MM-dd");

            StakingConfigExtPo configExtPo = new StakingConfigExtPo();
            configExtPo.setRedemptionDays(po.getRedemptionDays());
            configExtPo.setCoinCode(po.getCoinCode());
            List<StakingConfigPo> stakingConfigPos = stakingConfigMapper.selectByParams(configExtPo);

            PositionListVo vo = new PositionListVo();
            vo.setCoinCode(po.getCoinCode());
            vo.setRedemptionDays(po.getRedemptionDays());
            vo.setRansomTime(ransomTime);
            vo.setCreateTime(depositTime);
            vo.setStatus(po.getStatus());
            vo.setInterestRate(po.getInterestRate());
            vo.setAmount(po.getAmount());
            vo.setUnreceivedRevenue(po.getUnreceivedRevenue());
            vo.setTotalRevenue(po.getTotalRevenue());
            vo.setOrderId(po.getOrderId());
            vo.setMinWithdrawAmt(stakingConfigPos.get(0).getMinWithdrawAmt());
            vo.setConfigId(stakingConfigPos.get(0).getId().toString());
            Date nowDate = new Date();
            int stakingDay = DateUtil.getIntervalDays(nextDate, nowDate);
            if ("NULS".equals(po.getCoinCode())){
                if (stakingDay <= Integer.parseInt("1") || nowDate.compareTo(nextDate) > 0){
                    vo.setIsRenewal("N");
                } else {
                    vo.setIsRenewal("Y");
                }
            } else {
                if (stakingDay <= Integer.parseInt("15") || nowDate.compareTo(nextDate) > 0){
                    vo.setIsRenewal("N");
                } else {
                    vo.setIsRenewal("Y");
                }
            }
            if (StringUtils.isEmpty(po.getRenewalDays())){
                vo.setRenewalDays("0");
            } else {
                vo.setRenewalDays(po.getRenewalDays());
            }
            vos.add(vo);
        }
        positionListVos.setTotalLockPosition(totalLockPosition);
        positionListVos.setTotalUnreceivedRevenue(totalUnreceivedRevenue);
        positionListVos.setPositionListVos(vos);
        return positionListVos;
    }

    public List<RewardListVo> queryRewardList(RewardListReq req) {
        String address = req.getAddress();
        String orderId = req.getOrderId();
        StakingTxRecordExtPo extPO = new StakingTxRecordExtPo();
        extPO.setAddress(address);
        extPO.setOrderId(orderId);
        extPO.setFlowType("earnings_withdraw");
        List<StakingTxRecordPo> stakingRewardPos = stakingTxRecordMapper.selectByParams(extPO);
        List<RewardListVo> vos = new ArrayList<>();
        for (StakingTxRecordPo po : stakingRewardPos) {
            String createTime = DateUtil.getStringByPattern(po.getCreateTime(), "yyyy-MM-dd HH:mm");
            RewardListVo vo = new RewardListVo();
            vo.setAddress(po.getAddress());
            vo.setLockQuantity("");
            vo.setRate("");
            vo.setRevenue(po.getChangeBalance());
            vo.setOrderId(po.getOrderId());
            vo.setCreateTime(createTime);
            vo.setCoinCode(po.getCoinCode());
            vos.add(vo);
        }
        return vos;
    }

    public String renewal(RenewalReq req) {

        //分布式锁
        if(!RedissLockUtil.tryLockLog(
                REDIS_LOCK_STAKING_RENEWAL + req.getOrderId(),
                0,
                10)){

            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }


        String[] orderId = req.getOrderId().split(",");
        String[] renewalDays = req.getRenewalDays().split(",");
        String address = "";

        for (int i = 0; i < orderId.length; i++) {
            StakingOrderPO stakingOrderPO = stakingOrderMapper.selectByOrderId(orderId[i]);
            if (stakingOrderPO.getResourceCode().equals("0")) {
                // 带宽订单暂不支持续期
                continue;
            }
            if (StringUtils.isEmpty(address)) {
                address = stakingOrderPO.getAddress();
            }
            if (!address.equalsIgnoreCase(stakingOrderPO.getAddress())){
                throw new BusinessException(ResponseErrorCodeEnum.CODE1160);
            }
            if (!StringUtils.isEmpty(req.getUniqueKey())){
                Date nextDate = DateUtil.getNextDate(stakingOrderPO.getDepositTime(), Integer.parseInt(stakingOrderPO.getRedemptionDays()));
                int stakingDay = DateUtil.getIntervalDays(nextDate, new Date());
                BusinessException.thorwExceptionIfTrue(
                        stakingDay <= Integer.parseInt("1"),
                        ResponseErrorCodeEnum.CODE50024);
            } else {
                Date nextDate = DateUtil.getNextDate(stakingOrderPO.getDepositTime(), Integer.parseInt(stakingOrderPO.getRedemptionDays()));
                int stakingDay = DateUtil.getIntervalDays(nextDate, new Date());
                BusinessException.thorwExceptionIfTrue(
                        stakingDay <= Integer.parseInt("15"),
                        ResponseErrorCodeEnum.CODE50024);
            }

            if ("cancel".equals(req.getType())){
                BusinessException.thorwExceptionIfTrue(
                        StringUtils.isEmpty(renewalDays[i]) || !renewalDays[i].equals("0"),
                        ResponseErrorCodeEnum.CODE50025);

                stakingOrderPO.setRenewalDays("0");
                stakingOrderMapper.updateByPrimaryKeySelective(stakingOrderPO);
            }
            if ("add".equals(req.getType())){
                //查配置信息
                StakingConfigExtPo po = new StakingConfigExtPo();
                po.setRedemptionDays(renewalDays[i]);
                po.setCoinCode(stakingOrderPO.getCoinCode());
                List<StakingConfigPo> stakingConfigPo =  stakingConfigMapper.selectByParams(po);
                BusinessException.thorwExceptionIfTrue(stakingConfigPo.isEmpty(), ResponseErrorCodeEnum.LLEGAL_REQUEST);
                StakingConfigPo configPo = stakingConfigPo.get(0);
                BusinessException.thorwExceptionIfTrue(
                        StringUtils.isEmpty(renewalDays[i]) || renewalDays[i].equals("0"),
                        ResponseErrorCodeEnum.CODE50025);

                stakingOrderPO.setRenewalDays(configPo.getRedemptionDays());
                stakingOrderMapper.updateByPrimaryKeySelective(stakingOrderPO);
            }
            if ("modify".equals(req.getType())){
                //查配置信息
                StakingConfigExtPo po = new StakingConfigExtPo();
                po.setRedemptionDays(renewalDays[i]);
                po.setCoinCode(stakingOrderPO.getCoinCode());
                List<StakingConfigPo> stakingConfigPo =  stakingConfigMapper.selectByParams(po);
                BusinessException.thorwExceptionIfTrue(stakingConfigPo.isEmpty(), ResponseErrorCodeEnum.LLEGAL_REQUEST);
                StakingConfigPo configPo = stakingConfigPo.get(0);
                BusinessException.thorwExceptionIfFalse(
                        !StringUtils.isEmpty(renewalDays[i]) && NumberValidationUtils.compare(renewalDays[i], "0") > 0,
                        ResponseErrorCodeEnum.CODE50025);

                stakingOrderPO.setRenewalDays(configPo.getRedemptionDays());
                stakingOrderMapper.updateByPrimaryKeySelective(stakingOrderPO);
            }
        }
        return "修改成功";
    }

    public List<QueryUnfreezeVo> queryUnfreeze() {
        List<QueryUnfreezeVo> date = new ArrayList<>();
        StakingAddressExtPo po = new StakingAddressExtPo();
        po.setStakingType("defi");
        List<StakingAddressPo> stakingAddressPos = stakingAddressMapper.selectByParams(po);
        Date nowDate = new Date();
        for (StakingAddressPo stakingAddressPo : stakingAddressPos) {
            String energyCount = "0";
            String bandwidthCount = "0";
            StakingOrderExtPO orderExtPO = new StakingOrderExtPO();
            orderExtPO.setStakingAddress(stakingAddressPo.getAddress());
            orderExtPO.setStatus("management_proceed");
            orderExtPO.setCoinCode("TRX");
            List<StakingOrderPO> stakingOrderPOS = stakingOrderMapper.selectByParams(orderExtPO);
            for (StakingOrderPO orderEntity : stakingOrderPOS) {
                if (StringUtils.isEmpty(orderEntity.getRenewalDays()) || "0".equals(orderEntity.getRenewalDays())) {
                    // 判断是否今天解锁
                    Date unfreezeDate1 = DateUtils.addDays(orderEntity.getDepositTime(),
                            Integer.parseInt(orderEntity.getRedemptionDays()) - 15);
                    Date unfreezeDate2 = DateUtils.addDays(orderEntity.getDepositTime(),
                            Integer.parseInt(orderEntity.getRedemptionDays()) - 14);

                    Calendar calendar1 = Calendar.getInstance();
                    calendar1.setTime(unfreezeDate1);
                    calendar1.add(Calendar.HOUR, -1);
                    unfreezeDate1 = calendar1.getTime();

                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(unfreezeDate2);
                    calendar2.add(Calendar.HOUR, -1);
                    unfreezeDate2 = calendar2.getTime();
                    if (nowDate.after(unfreezeDate1) && nowDate.before(unfreezeDate2)) {
                        if ("1".equals(orderEntity.getResourceCode())){
                            energyCount = NumberValidationUtils.add(energyCount, orderEntity.getAmount(), Constants.SYS_DECIMAL_NUMBER_7);
                        } else if ("0".equals(orderEntity.getResourceCode())){
                            bandwidthCount = NumberValidationUtils.add(bandwidthCount, orderEntity.getAmount(), Constants.SYS_DECIMAL_NUMBER_7);
                        }
                    }
                }
            }

            QueryUnfreezeVo vo = new QueryUnfreezeVo();
            vo.setAddress(stakingAddressPo.getAddress());
            vo.setEnergyCount(energyCount);
            vo.setBandwidthCount(bandwidthCount);
            date.add(vo);
        }
        return date;
    }

    public String queryUserReward() {
        String reward = "0";
        StakingOrderExtPO orderExtPO = new StakingOrderExtPO();
        orderExtPO.setStatus("management_proceed");
        orderExtPO.setCoinCode("TRX");
        List<StakingOrderPO> list = stakingOrderMapper.selectByParams(orderExtPO);
        if (!CollectionUtils.isEmpty(list)) {
            LocalDate today = LocalDate.now();
            LocalDateTime noon = LocalDateTime.of(today, LocalTime.NOON);
            Date nowDate = Date.from(noon.atZone(ZoneId.systemDefault()).toInstant());
            for (StakingOrderPO orderEntity : list) {
                if (DateUtil.getIntervalDays(nowDate, orderEntity.getDepositTime()) <1) {
                    continue;
                }
                String earnings = NumberValidationUtils.multiply(orderEntity.getAmount(), orderEntity.getInterestRate(), Constants.SYS_DECIMAL_NUMBER_7);
                reward = NumberValidationUtils.add(reward, earnings, Constants.SYS_DECIMAL_NUMBER_7);
            }
        }
        String addReward = DataUtils.getConfig(Constants.STAKING_REWARD_ADD, managerUtils);
        reward = NumberValidationUtils.add(StringUtils.isEmpty(addReward)?"0":addReward, reward, 0);
        return reward;
    }
}
