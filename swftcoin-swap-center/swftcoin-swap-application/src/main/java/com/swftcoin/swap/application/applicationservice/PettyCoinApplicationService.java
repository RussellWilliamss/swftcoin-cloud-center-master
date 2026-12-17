package com.swftcoin.swap.application.applicationservice;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.pettyBaseWallet.PettyBaseWalletMapper;
import com.swftcoin.db.dao.pettyBaseWallet.PettyBaseWalletPO;
import com.swftcoin.db.dao.pettyCoinList.PettyCoinListMapper;
import com.swftcoin.db.dao.pettyCoinList.PettyCoinListPO;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderMapper;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.petty.*;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.order.OrderDO;
import com.swftcoin.swap.infrastructure.utils.*;
import com.github.pagehelper.Page;
import com.github.pagehelper.page.PageMethod;
import com.swftcoin.db.dao.pettyCoinList.PettyCoinListExtPo;
import com.swftcoin.db.dao.pettyCoinOrder.PettyCoinOrderExtPo;
import com.swftcoin.swap.api.petty.PettyCoinListReq;
import com.swftcoin.swap.api.petty.PettyCoinOrderReq;
import com.swftcoin.swap.api.petty.PettyCoinRateReq;
import com.swftcoin.swap.api.vo.petty.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.tron.common.utils.ByteArray;
import org.tron.core.Wallet;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Uint256;

import javax.servlet.http.HttpServletRequest;
import java.math.BigInteger;
import java.util.*;

import org.springframework.util.ObjectUtils;

import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PettyCoinApplicationService {

    @Autowired
    private PettyCoinListMapper pettyCoinListMapper;

    @Autowired
    private PettyBaseWalletMapper pettyBaseWalletMapper;

    @Autowired
    private PettyCoinOrderMapper pettyCoinOrderMapper;

    @Autowired
    private ManagerUtils managerUtils;


    public List<PettyCoinListVos> getPettyCoinList(PettyCoinListReq req) {
        List<PettyCoinListPO> symbols = pettyCoinListMapper.groupBySymbol();
        PettyCoinListExtPo po = new PettyCoinListExtPo();
        po.setIsEnable("Y");
        List<PettyCoinListPO> pettyCoinListPOS = pettyCoinListMapper.selectByParams(po);

        List<String> chainList = new ArrayList<>();
        String config = DataUtils.getConfig(Constants.WIDGET_PATH_SWAP_SUBAREA_SORTORD);
        JSONArray objects = JSONArray.parseArray(config);
        for (int i = 0; i < objects.size(); i++) {
            String string = objects.getString(i);
            JSONObject object = JSONObject.parseObject(string);
            if (object.getString("chain").equals("TRON")) {
                chainList.add("TRX");
            } else {
                chainList.add(object.getString("chain"));
            }
        }

        List<PettyCoinListVos> respList = new ArrayList();
        for (PettyCoinListPO symbol : symbols) {
            List<PettyCoinListVo> voList = new ArrayList<>();
            PettyCoinListVos resp = new PettyCoinListVos();

            List<PettyCoinListPO> pettyCoinList =
                    pettyCoinListPOS.stream().filter(pettyCoinListPO -> pettyCoinListPO.getSymbol().equals(symbol.getSymbol())).collect(Collectors.toList());

            for (PettyCoinListPO pettyCoinListPO : pettyCoinList) {
                PettyCoinListVo vo = new PettyCoinListVo();
                vo.setSymbol(pettyCoinListPO.getSymbol());
                vo.setCoinCode(pettyCoinListPO.getCoinCode());
                vo.setCoinDecimal(pettyCoinListPO.getDecimals());
                vo.setContact(pettyCoinListPO.getContract());
                vo.setMainNetwork(pettyCoinListPO.getMainNetwork());
                voList.add(vo);
            }
            // 排序
            if (!voList.isEmpty()) {
                voList = voList.stream().sorted(Comparator.comparingInt(vo -> chainList.indexOf(vo.getMainNetwork()))).collect(Collectors.toList());
            }
            resp.setCoin(symbol.getSymbol());
            resp.setChains(voList);
            respList.add(resp);
        }
        return respList;
    }

    public PettyCoinRateVo getPettyCoinRate(PettyCoinRateReq req) {

        BusinessException.thorwExceptionIfTrue(
                StringUtils.isEmpty(req.getFromCoinContact()) || StringUtils.isEmpty(req.getToCoinContact()),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
        BusinessException.thorwExceptionIfTrue(
                StringUtils.isEmpty(req.getFromCoinNetwork()) || StringUtils.isEmpty(req.getToCoinNetwork()),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        PettyCoinListPO fromCoin = pettyCoinListMapper.selectByContact(req.getFromCoinContact(), req.getFromCoinNetwork());
        PettyCoinListPO toCoin = pettyCoinListMapper.selectByContact(req.getToCoinContact(), req.getToCoinNetwork());

        BusinessException.thorwExceptionIfTrue(
                ObjectUtils.isEmpty(fromCoin) || ObjectUtils.isEmpty(toCoin),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
        BusinessException.thorwExceptionIfTrue(
                !fromCoin.getIsEnable().equals("Y") || !toCoin.getIsEnable().equals("Y"),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);
        BusinessException.thorwExceptionIfTrue(
                !fromCoin.getSymbol().equals(toCoin.getSymbol()),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        // 查询合约地址
        PettyBaseWalletPO baseWalletPO = pettyBaseWalletMapper.selectByCoinCode(fromCoin.getCoinCode());
        BusinessException.thorwExceptionIfTrue(
                ObjectUtils.isEmpty(baseWalletPO),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        JSONObject object = JSONObject.parseObject(fromCoin.getExchangeRange());
        String min = object.getString("min");
        String max = object.getString("max");

        JSONObject toObject = JSONObject.parseObject(toCoin.getExchangeRange());
        String toMin = toObject.getString("min");
        String toMax = toObject.getString("max");

        if (NumberValidationUtils.compare(min,toMin)  < 0){
            min = toMin;
        }
        String feeMin = NumberValidationUtils.add(fromCoin.getBridgeFee(),toCoin.getChainFee(),Constants.SYS_DECIMAL_NUMBER_6);
        if (NumberValidationUtils.compare(feeMin,min) > 0){
            min = feeMin;
        }

        if (NumberValidationUtils.compare(max,toMax)  > 0){
            max = toMax;
        }

        PettyCoinRateVo vo = new PettyCoinRateVo();
        String raiseFeerateConfig = DataUtils.getConfig(Constants.SOURCE_COIN_RAISE_FEERATE);
        JSONObject raiseFeerateJson = JSONObject.parseObject(raiseFeerateConfig);
        String raiseFeerate = raiseFeerateJson.getString(fromCoin.getCoinCode());
        if (!StringUtils.isEmpty(raiseFeerate)){
            vo.setInstantRate(NumberValidationUtils.multiply("1", raiseFeerate, Constants.SYS_DECIMAL_NUMBER_18));
        } else {
            vo.setInstantRate("1");
        }

        String bridgeFee = fromCoin.getBridgeFee();
        String bridgeFeeRate = DataUtils.getConfig(Constants.PETTY_SWAP_BRIDGER_FEE_RATE,false);
        if (!StringUtils.isEmpty(bridgeFeeRate)){
            String bridgeFeeAmt = NumberValidationUtils.multiply(req.getDepositCoinAmt() ,bridgeFeeRate,Constants.SYS_DECIMAL_NUMBER_6);
            log.info("bridgeFeeAmt: " + bridgeFeeAmt  + " bridgeFee: "+ bridgeFee);
            if (NumberValidationUtils.compare(bridgeFeeAmt,bridgeFee) > 0) {
                bridgeFee = bridgeFeeAmt;
            }
        }

        String thirdAmountUsdt = DataUtils.getConfig(Constants.PETTY_DEPOSIT_COIN_FEE_AMOUNT + req.getSource(),false);
        if (!StringUtils.isEmpty(thirdAmountUsdt)){
            Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
            String thirdAmount = CoinBalanceUtils.transferCoinBalance(priceMap,Constants.COIN_CODE_USDT, fromCoin.getCoinCode(), thirdAmountUsdt);
            bridgeFee = NumberValidationUtils.add(bridgeFee ,thirdAmount ,Constants.SYS_DECIMAL_NUMBER_6);

        }

        if (NumberValidationUtils.compare(bridgeFee,min) > 0){
            min = bridgeFee;
        }


        vo.setDepositMin(min);
        vo.setDepositMax(max);
        vo.setBridgeFee(bridgeFee);
        vo.setChainFee(toCoin.getChainFee());
        vo.setArrivalTime("30");
        vo.setContractAddress(baseWalletPO.getAddress());
        return vo;
    }

    public PettyCoinOrderVos getPettyCoinOrder(PettyCoinOrderReq req, HttpServletRequest request) {

        BusinessException.thorwExceptionIfTrue(
                StringUtils.isEmpty(req.getFromAddress()),
                ResponseErrorCodeEnum.LLEGAL_REQUEST);

        PettyCoinOrderExtPo po = new PettyCoinOrderExtPo();
        po.setFromAddress(req.getFromAddress());
        po.setToAddress(req.getFromAddress());
        po.setRefundAddress(req.getFromAddress());

        String origin = request.getHeader("Origin");
        if (!StringUtils.isEmpty(origin)) {
            List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.DAPP_ORDER_LIMIT_DOMAIN_NAME).split(",")));
            for (String s : domainName) {
                if (origin.endsWith(s)) {
                    String config = DataUtils.getConfig(Constants.DAPP_ORDER_LIMIT_DAYS);
                    config = StringUtils.isEmpty(config) ? "3" : config;
                    String time = "INTERVAL " + config  + " DAY";
                    po.setQueryTime(time);
                    break;
                }
            }
        }

        PettyCoinOrderVos vos = new PettyCoinOrderVos();
        List<PettyCoinOrderVo> voList = new ArrayList<>();

        PageMethod.startPage(req.getPageNo(), req.getPageSize());
        Page<PettyCoinOrderPO> coinOrderPOs = pettyCoinOrderMapper.selectByAddress(po);
        List<PettyCoinOrderPO> result = coinOrderPOs.getResult();
        for (PettyCoinOrderPO pettyCoinOrderPO : result) {
            PettyCoinOrderVo vo = new PettyCoinOrderVo();
            BeanUtils.copyProperties(pettyCoinOrderPO, vo);
            vo.setCreateTime(DateUtil.getStringByPattern(pettyCoinOrderPO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));

            hideDetailState(pettyCoinOrderPO, vo);

            if (!StringUtils.isEmpty(pettyCoinOrderPO.getFromHash())) {
                vo.setDepositHashExplore(getExploreUrlHash(pettyCoinOrderPO.getFromCoinCode(), pettyCoinOrderPO.getFromHash()));
            } else {
                vo.setDepositHashExplore("");
            }
            if (!StringUtils.isEmpty(pettyCoinOrderPO.getToHash())) {
                vo.setReceiveHashExplore(getExploreUrlHash(pettyCoinOrderPO.getToCoinCode(), pettyCoinOrderPO.getToHash()));
            } else {
                vo.setReceiveHashExplore("");
            }
            if (!StringUtils.isEmpty(pettyCoinOrderPO.getRefundHash())) {
                vo.setRefundHashExplore(getExploreUrlHash(pettyCoinOrderPO.getFromCoinCode(), pettyCoinOrderPO.getRefundHash()));
            } else {
                vo.setRefundHashExplore("");
            }
            voList.add(vo);
        }

        vos.setPageContent(voList);
        vos.setTotalCount(String.valueOf(coinOrderPOs.getTotal()));

        return vos;
    }


    public PettySwapResp swap(PettySwapReq req, BindingResult result) {
        String fromCoinContact = req.getFromCoinContact();
        String fromNetwork = req.getFromCoinNetwork();
        String fromCoinAmt = req.getFromCoinAmt();
        String toCoinContact = req.getToCoinContact();
        String toNetwork = req.getToCoinNetwork();
        String toAddress = req.getToAddress();
        String fromAddress = req.getFromAddress();
        String toCoinAmt = req.getToCoinAmt();
        String model = req.getModel();
        String source = req.getSource();
        PettySwapResp pettySwapResp = new PettySwapResp();

        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
        String ip = request.getHeader("ip");
        if (StringUtils.isEmpty(ip)) {
            ip = DataUtils.getRemoteIp(request);
        }
        log.info("fromCoinContact: "+ fromCoinContact + " fromNetwork: "+ fromNetwork );
        PettyCoinListPO fromCoinPO = pettyCoinListMapper.selectByContact(fromCoinContact, fromNetwork);
        PettyCoinListPO toCoinPO = pettyCoinListMapper.selectByContact(toCoinContact, toNetwork);

        BusinessException.thorwExceptionIfTrue(fromCoinPO == null
                        || toCoinPO == null
                        || !fromCoinPO.getSymbol().equals(toCoinPO.getSymbol()),
                ResponseErrorCodeEnum.COIN_NOT_EXIST);

        String notSource = DataUtils.getConfig(Constants.NOT_BE_SOURCE_COIN);
        String notTarget = DataUtils.getConfig(Constants.NOT_BE_TARGET_COIN);
        List<String> notSourceList = Arrays.asList(notSource.split(","));
        List<String> notTargetList = Arrays.asList(notTarget.split(","));

        BusinessException.thorwExceptionIfTrue(notSourceList.contains(fromCoinPO.getCoinCode())
                        || notTargetList.contains(toCoinPO.getCoinCode()),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        BusinessException.thorwExceptionIfTrue(
                !fromCoinPO.getIsEnable().equals("Y") || !toCoinPO.getIsEnable().equals("Y"),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        String bridgeFee = fromCoinPO.getBridgeFee();
        String bridgeFeeRate = DataUtils.getConfig(Constants.PETTY_SWAP_BRIDGER_FEE_RATE,false);
        if (!StringUtils.isEmpty(bridgeFeeRate)){
            String bridgeFeeAmt = NumberValidationUtils.multiply(fromCoinAmt ,bridgeFeeRate,Constants.SYS_DECIMAL_NUMBER_6);
            log.info("bridgeFeeAmt: " + bridgeFeeAmt  + " bridgeFee: "+ bridgeFee);
            if (NumberValidationUtils.compare(bridgeFeeAmt,bridgeFee) > 0) {
                bridgeFee = bridgeFeeAmt;
            }
        }

        String thirdAmountUsdt = DataUtils.getConfig(Constants.PETTY_DEPOSIT_COIN_FEE_AMOUNT + req.getSource(),false);
        if (!StringUtils.isEmpty(thirdAmountUsdt)){
            Map<String,String> priceMap = CoinPriceUtils.hgetAllCoinPrice();
            String thirdAmount = CoinBalanceUtils.transferCoinBalance(priceMap,Constants.COIN_CODE_USDT, fromCoinPO.getCoinCode(), thirdAmountUsdt);
            bridgeFee = NumberValidationUtils.add(bridgeFee ,thirdAmount ,Constants.SYS_DECIMAL_NUMBER_6);

        }
        BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare(bridgeFee, fromCoinAmt) >= 0,
                ResponseErrorCodeEnum.DEPOSIT_AMT_INVALID);

        String subAmt = NumberValidationUtils.subtract(toCoinAmt, toCoinPO.getChainFee(), Constants.NUMBER_6);
        BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare("0", subAmt) >= 0,
                ResponseErrorCodeEnum.RECEIVE_AMT_INVALID);

        BusinessException.thorwExceptionIfTrue(!model.equals("0")
                        && !model.equals("1"),
                ResponseErrorCodeEnum.LLEGAL_REQUEST);
        try {
            Boolean toAddressflag = VerifyUtils.verifyAddressByCode(toAddress, toCoinPO.getCoinCode());
            BusinessException.thorwExceptionIfTrue(!toAddressflag,
                    ResponseErrorCodeEnum.ADDRESS_INVALID);

        } catch (Exception e) {
            BusinessException.thorwExceptionIfTrue(true,
                    ResponseErrorCodeEnum.ADDRESS_INVALID);
        }

        //校验黑名单,
        if (BlacklistUtils.checkAddr(toAddress, managerUtils)
                || BlacklistUtils.checkIp(ip, managerUtils)
        ) {

            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
        }


        String sourceConfig = DataUtils.getConfig(Constants.PETTY_SWAP_SOURCE + source, false);
        BusinessException.thorwExceptionIfTrue(StringUtils.isEmpty(sourceConfig),
                ResponseErrorCodeEnum.CODE1134);

        PettyBaseWalletPO pettyBaseWalletPO = pettyBaseWalletMapper.selectByCoinCode(fromCoinPO.getCoinCode());

        String fromDecimalNum = NumberValidationUtils.pow("10", Integer.valueOf(fromCoinPO.getDecimals()));
        String toDecimalNum = NumberValidationUtils.pow("10", Integer.valueOf(toCoinPO.getDecimals()));

        String fromValue = NumberValidationUtils.multiply(fromCoinAmt, fromDecimalNum, 0);
        String toValue = NumberValidationUtils.multiply(toCoinAmt, toDecimalNum, 0);
        String data = "";
        String value = "0";
        if ("0xeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee".equals(fromCoinPO.getContract())) {

            data = EthAbiCodecTool.getInputData(
                    "bridgeEth", // 要调用的方法名称
                    new Utf8String(toCoinPO.getContract()),
                    new Uint256(new BigInteger(toValue)),
                    new Utf8String(toCoinPO.getMainNetwork()),
                    new Utf8String(toAddress),
                    new Uint256(new BigInteger(model)),
                    new Uint256(new BigInteger(sourceConfig))
                    // 方法的参数，如果有多个，可以继续传入下一个参数
            ); // 要调用的方法的inputData
            BigInteger bigInteger = new BigInteger(fromValue);
            String hex = bigInteger.toString(16);
            value = "0x" + hex;

        } else if ("TR7NHqjeKQxGTCi8q8ZY4pL8otSzgjLj6t".equals(fromCoinPO.getContract()) ){
            Map dataObj = new HashMap();
            Map optionsObj = new HashMap();
            optionsObj.put("feeLimit",100000000);
            optionsObj.put("callValue","0x0");

            Map parameter1 = new HashMap();
            parameter1.put("type","address");
            parameter1.put("value",fromCoinPO.getContract());

            BigInteger fromBigInteger = new BigInteger(fromValue);
            String fromHex = fromBigInteger.toString(16);
            String fromAmt = "0x" + fromHex;
            Map parameter2 = new HashMap();
            parameter2.put("type","uint256");
            parameter2.put("value",fromAmt);

            Map parameter3 = new HashMap();
            parameter3.put("type","string");
            parameter3.put("value",toCoinContact);

            BigInteger toBigInteger = new BigInteger(toValue);
            String toHex = toBigInteger.toString(16);
            String toAmt = "0x" + toHex;
            Map parameter4 = new HashMap();
            parameter4.put("type","uint256");
            parameter4.put("value",toAmt);

            Map parameter5 = new HashMap();
            parameter5.put("type","string");
            parameter5.put("value",toCoinPO.getMainNetwork());

            Map parameter6 = new HashMap();
            parameter6.put("type","string");
            parameter6.put("value",toAddress);

            BigInteger modelBigInteger = new BigInteger(model);
            String modelHex = modelBigInteger.toString(16);
            String modelAmt = "0x" + modelHex;
            Map parameter7 = new HashMap();
            parameter7.put("type","uint256");
            parameter7.put("value",modelAmt);

            BigInteger sourceConfigBigInteger = new BigInteger(sourceConfig);
            String sourceConfigHex = sourceConfigBigInteger.toString(16);
            String sourceConfigAmt = "0x" + sourceConfigHex;
            Map parameter8 = new HashMap();
            parameter8.put("type","uint256");
            parameter8.put("value",sourceConfigAmt);


            JSONArray parameterArray = new JSONArray();
            parameterArray.add(parameter1);
            parameterArray.add(parameter2);
            parameterArray.add(parameter3);
            parameterArray.add(parameter4);
            parameterArray.add(parameter5);
            parameterArray.add(parameter6);
            parameterArray.add(parameter7);
            parameterArray.add(parameter8);

            String tronRouterAddreesHex =  ByteArray.toHexString(Wallet.decodeFromBase58Check(pettyBaseWalletPO.getAddress()));
            String fromAddressHex =  ByteArray.toHexString(Wallet.decodeFromBase58Check(fromAddress));

            dataObj.put("tronRouterAddrees", tronRouterAddreesHex);
            dataObj.put("functionName","bridge(address,uint256,string,uint256,string,string,uint256,uint256)");
            dataObj.put("options",optionsObj);
            dataObj.put("parameter",parameterArray.toArray());
            dataObj.put("fromAddress",fromAddressHex);
            dataObj.put("to",toAddress);

            data= JSONObject.toJSONString(dataObj);
            log.debug("dataString: "+ data);


        } else {
            data = EthAbiCodecTool.getInputData(
                    "bridge", // 要调用的方法名称
                    new Address(fromCoinPO.getContract()),
                    new Uint256(new BigInteger(fromValue)),
                    new Utf8String(toCoinPO.getContract()),
                    new Uint256(new BigInteger(toValue)),
                    new Utf8String(toCoinPO.getMainNetwork()),
                    new Utf8String(toAddress),
                    new Uint256(new BigInteger(model)),
                    new Uint256(new BigInteger(sourceConfig))
                    // 方法的参数，如果有多个，可以继续传入下一个参数
            ); // 要调用的方法的inputData
        }


        pettySwapResp.setContractAddress(pettyBaseWalletPO.getAddress()); // 需要添加如何获取合约地址的方式
        pettySwapResp.setData(data);
        pettySwapResp.setValue(value);
        BusinessException.thorwExceptionIfTrue(StringUtils.isEmpty(data),
                ResponseErrorCodeEnum.COIN_NOT_EXIST);


        return pettySwapResp;
    }

    public PettyModifyTxIdResp uploadTxId(PettyModifyTxIdReq req, BindingResult result) {
        String fromCoinContact = req.getFromCoinContact();
        String fromNetwork = req.getFromCoinNetwork();
        String fromAddress = req.getFromAddress();
        String fromCoinAmt = req.getFromCoinAmt();
        String toCoinContact = req.getToCoinContact();
        String toNetwork = req.getToCoinNetwork();
        String toAddress = req.getToAddress();
        String toCoinAmt = req.getToCoinAmt();
        String fromHash = req.getHash();
        String source = req.getSource();
        String model = req.getModel();

        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder
                .getRequestAttributes())).getRequest();
        String ip = request.getHeader("ip");
        String port = request.getHeader("port");
        if (StringUtils.isEmpty(ip)) {
            ip = DataUtils.getRemoteIp(request);
        }
        if (StringUtils.isEmpty(port)) {
            port = request.getRemotePort() + "";
        }

        String platformSource = "";
        if (StringUtils.isEmpty(platformSource)) {
            String host = "";
            platformSource  = request.getHeader("Origin");
            if (!StringUtils.isEmpty(platformSource)) {
                // https://defi.swftc.pro
                host = platformSource.substring(platformSource.indexOf("//") + 2).split(":")[0];
            }
            if(StringUtils.isEmpty(host)){
                platformSource = "api" + "_swft_" + source;
            }else {
                platformSource = host + "_swft_" + source;
            }

        }
        //校验黑名单,
        if (BlacklistUtils.checkAddr(toAddress, managerUtils)
                || BlacklistUtils.checkIp(ip, managerUtils)
        ) {

            throw new BusinessException(ResponseErrorCodeEnum.ADDRESS_RISK);
        }

        PettyCoinListPO fromCoinPO = pettyCoinListMapper.selectByContact(fromCoinContact, fromNetwork);
        PettyCoinListPO toCoinPO = pettyCoinListMapper.selectByContact(toCoinContact, toNetwork);

        BusinessException.thorwExceptionIfTrue(fromCoinPO == null
                        || toCoinPO == null
                        || !fromCoinPO.getSymbol().equals(toCoinPO.getSymbol()),
                ResponseErrorCodeEnum.COIN_NOT_EXIST);

        BusinessException.thorwExceptionIfTrue(
                !fromCoinPO.getIsEnable().equals("Y") || !toCoinPO.getIsEnable().equals("Y"),
                ResponseErrorCodeEnum.COIN_NOT_SUPPOT_SWAP);

        String subAmt = NumberValidationUtils.subtract(toCoinAmt, toCoinPO.getChainFee(), Constants.NUMBER_6);
        BusinessException.thorwExceptionIfTrue(NumberValidationUtils.compare("0", subAmt) >= 0,
                ResponseErrorCodeEnum.RECEIVE_AMT_INVALID);

        BusinessException.thorwExceptionIfTrue(!model.equals("0")
                        && !model.equals("1"),
                ResponseErrorCodeEnum.LLEGAL_REQUEST);
        try {
            Boolean fromAddressflag = VerifyUtils.verifyAddressByCode(fromAddress, fromCoinPO.getCoinCode());
            Boolean toAddressflag = VerifyUtils.verifyAddressByCode(toAddress, toCoinPO.getCoinCode());

            BusinessException.thorwExceptionIfTrue(!toAddressflag || !fromAddressflag,
                    ResponseErrorCodeEnum.ADDRESS_INVALID);
        } catch (Exception e) {
            BusinessException.thorwExceptionIfTrue(true,
                    ResponseErrorCodeEnum.ADDRESS_INVALID);
        }

        String sourceConfig = DataUtils.getConfig(Constants.PETTY_SWAP_SOURCE + source, false);
        BusinessException.thorwExceptionIfTrue(StringUtils.isEmpty(sourceConfig),
                ResponseErrorCodeEnum.CODE1134);

        String orderId = "";
        PettyCoinOrderPO coinOrderPO = pettyCoinOrderMapper.selectByFromHash(fromHash);
        if (null == coinOrderPO) {
            coinOrderPO = new PettyCoinOrderPO();
            orderId = UUID.randomUUID().toString();
            coinOrderPO.setOrderId(orderId);
            coinOrderPO.setFromCoinCode(fromCoinPO.getCoinCode());
            coinOrderPO.setFromAmount(NumberValidationUtils.wipeEndzero(fromCoinAmt));
            coinOrderPO.setFromAddress(fromAddress);
            coinOrderPO.setToCoinCode(toCoinPO.getCoinCode());
            coinOrderPO.setToAmount(toCoinAmt);
            coinOrderPO.setToAddress(toAddress);
            coinOrderPO.setSource(source);
            coinOrderPO.setStatus(Constants.DETAIL_STATE_wait_deposit_send);
            coinOrderPO.setFromHash(fromHash);
            coinOrderPO.setCreateTime(new Date());
            coinOrderPO.setUpdateTime(new Date());
            coinOrderPO.setRefundAddress(fromAddress);
            coinOrderPO.setExpectReceiveCoinAmt(toCoinAmt);
            coinOrderPO.setIpAddress(ip);
            coinOrderPO.setPort(port);
            coinOrderPO.setModel(model);
            coinOrderPO.setBridgeFee(fromCoinPO.getBridgeFee());
            coinOrderPO.setChainFee(toCoinPO.getChainFee());
            coinOrderPO.setPlatformSource(platformSource);
            coinOrderPO.setRegion(IpUtils.getCountryCode(ip));

            log.debug("coinOrderPO insert :" + JSONObject.toJSONString(coinOrderPO));
            pettyCoinOrderMapper.insert(coinOrderPO);

        } else {
            orderId = coinOrderPO.getOrderId();
            coinOrderPO.setIpAddress(ip);
            coinOrderPO.setPort(port);
            coinOrderPO.setPlatformSource(platformSource);
            coinOrderPO.setRegion(IpUtils.getCountryCode(ip));
            coinOrderPO.setUpdateTime(new Date());
            log.debug("coinOrderPO updateByPrimaryKey :" + JSONObject.toJSONString(coinOrderPO));
            pettyCoinOrderMapper.updateByPrimaryKey(coinOrderPO);

        }

        PettyModifyTxIdResp resp = new PettyModifyTxIdResp();
        resp.setResult(Constants.SUCCESS);
        resp.setOrderId(orderId);

        return resp;
    }

    public String getExploreUrlHash (String code, String hash){
        try {
            JSONObject exploreObj = JSON.parseObject(CopyData.getExplore(code));
            String url = exploreObj.getString("TRANS_URL");
            if (!"/".equals(String.valueOf(url.charAt(url.length() - 1)))) {
                url = url + "/";
            }
            return url + hash;
        } catch (Exception e){
            return "";
        }
    }

    public PettyCoinOrderVo getOrderState(PettyCoinOrderStateReq req) {
        String orderId = req.getOrderId();

        PettyCoinOrderExtPo po = new PettyCoinOrderExtPo();
        po.setOrderId(orderId);

        PettyCoinOrderPO pettyCoinOrderPO = pettyCoinOrderMapper.selectByOrderId(po);
        PettyCoinOrderVo vo = new PettyCoinOrderVo();
        if (!ObjectUtils.isEmpty(pettyCoinOrderPO)) {
            BeanUtils.copyProperties(pettyCoinOrderPO, vo);
            vo.setCreateTime(DateUtil.getStringByPattern(pettyCoinOrderPO.getCreateTime(), "yyyy-MM-dd HH:mm:ss"));
            hideDetailState(pettyCoinOrderPO, vo);
            if (!StringUtils.isEmpty(pettyCoinOrderPO.getFromHash())) {
                vo.setDepositHashExplore(getExploreUrlHash(pettyCoinOrderPO.getFromCoinCode(), pettyCoinOrderPO.getFromHash()));
            } else {
                vo.setDepositHashExplore("");
            }
            if (!StringUtils.isEmpty(pettyCoinOrderPO.getToHash())) {
                vo.setReceiveHashExplore(getExploreUrlHash(pettyCoinOrderPO.getToCoinCode(), pettyCoinOrderPO.getToHash()));
            } else {
                vo.setReceiveHashExplore("");
            }
            if (!StringUtils.isEmpty(pettyCoinOrderPO.getRefundHash())) {
                vo.setRefundHashExplore(getExploreUrlHash(pettyCoinOrderPO.getFromCoinCode(), pettyCoinOrderPO.getRefundHash()));
            } else {
                vo.setRefundHashExplore("");
            }
        }
        return vo;
    }




    public void hideDetailState(PettyCoinOrderPO po, PettyCoinOrderVo vo) {
        String status = po.getStatus();
        if(ObjectUtil.isEmpty(status)){
            return;
        }
        if (status.equals("wait_delay")
                || status.equalsIgnoreCase("ERROR")
                || status.equals("wait_for_information")) {

            vo.setStatus("exchangeIng");

        } else if(status.equals("wait_receive_confirm_error")) {
            vo.setStatus("wait_receive_confirm");
        } else if(status.equals("wait_refund_confirm_error")) {
            vo.setStatus("wait_refund_confirm");
        } else if(status.equals("wait_enough_send")) {
            vo.setStatus("wait_receive_send");
        }
    }

}
