package com.swftcoin.swap.domain.domainservice;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.api.request.swap.QueryBaseInfoReq;
import com.swftcoin.swap.api.request.swap.QuoteReq;
import com.swftcoin.swap.api.vo.swap.QueryCoinListByTypeVO;
import com.swftcoin.swap.api.vo.swap.QueryCoinListVO;
import com.swftcoin.swap.common.utils.NumberValidationUtils;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.domain.model.user.UserAssetsInfoDO;
import com.swftcoin.swap.domain.model.user.UserLoginDO;
import com.swftcoin.swap.domain.repository.CoinListRepository;
import com.swftcoin.swap.infrastructure.utils.CoinBalanceUtils;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.ManagerUtils;
import javafx.util.Pair;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class CoinDomainService {


    @Autowired
    private ManagerUtils managerUtils;

    @Autowired
    private CoinListRepository coinListRepository;


    public List<QueryCoinListByTypeVO> buildCoinList(CoinListDO coinListDO, Map<String, UserAssetsInfoDO> userAssetsInfoDOMap, String sourceFlag, UserLoginDO userDO) {
        List<QueryCoinListByTypeVO> resuList = new ArrayList<>();
        List<QueryCoinListByTypeVO> tmpZeroList = new ArrayList<>();
        List<QueryCoinListByTypeVO> tmpBalanceList = new ArrayList<>();
        List<String> testCode = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.TEST_COIN_CODES).split(",")));
        JSONObject object = JSONObject.parseObject(DataUtils.getConfig(Constants.HIDDEN_COIN_CODES));
        List<String> coinList = new ArrayList<>(Arrays.asList(object.getString("all").split(",")));
        List<String> hiddenList = new ArrayList<>();
        if (object.containsKey(sourceFlag)){
            String coins = object.getString(sourceFlag);
            hiddenList.addAll(Arrays.asList(coins.split(",")));
        }
        String origin = userDO.getRequest().getHeader("Origin");
        boolean flag = false;
        String memoFlag = DataUtils.getConfig(Constants.BTC_MEMO_FLAG);
        if (!StringUtils.isEmpty(memoFlag) && memoFlag.equals("Y")) {
            List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.BTC_SOURCE_FLAG).split(",")));
            for (String s : domainName) {
                if ((!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(sourceFlag) && s.equals(sourceFlag))) {
                    flag = true;
                    break;
                }
            }
        } else  {
            flag = true;
        }
        if (!flag) {
            coinList.add("BTC");
        }

        Optional.ofNullable(coinListDO)
                .ifPresent(coin -> coin.getCoinDOList().forEach(x -> {
                    if (!testCode.contains(x.getCoinCode()) || "coinTest".equals(sourceFlag)) {
                        if (!coinList.contains(x.getCoinCode()) || hiddenList.contains(x.getCoinCode())) {
                            QueryCoinListByTypeVO vo = new QueryCoinListByTypeVO();
                            vo.setCoinId(String.valueOf(x.getId()));
                            BeanUtil.copyProperties(x, vo);
                            vo.setIsAvailable(x.getIsAvailable());
                            vo.setCoinCodeShow(vo.getCoinCode());
                            if (!StringUtils.isEmpty(vo.getMainNetwork()) && !vo.getCoinCode().contains(vo.getMainNetwork())) {
                                if (vo.getMainNetwork().equals("ETH")) {
                                    if (!vo.getCoinCode().contains("(ERC20)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(ERC20)");
                                    }
                                } else if (vo.getMainNetwork().equals("TRX")) {
                                    if (!vo.getCoinCode().contains("(TRON)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(TRON)");
                                    }
                                } else if (vo.getMainNetwork().equals("POLYGON")) {
                                    if (!vo.getCoinCode().contains("(POL)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(POL)");
                                    }
                                } else if (vo.getMainNetwork().equals("AVAXC")) {
                                    if (!vo.getCoinCode().contains("(C-Chain)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(C-Chain)");
                                    }
                                } else if (vo.getMainNetwork().equals("Harmony")) {
                                    if (!vo.getCoinCode().contains("(HRC20)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(HRC20)");
                                    }
                                } else if (vo.getMainNetwork().equals("DRAC")) {
                                    if (!vo.getCoinCode().contains("(DRC20)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(DRC20)");
                                    }
                                } else if (vo.getMainNetwork().equals("ORC")) {
                                    if (!vo.getCoinCode().contains("(ORC)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(ORC)");
                                    }
                                } else if (vo.getMainNetwork().equals("CRONOS")) {
                                    if (!vo.getCoinCode().contains("(CRONOS)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(CRONOS)");
                                    }
                                } else if (vo.getMainNetwork().equals("EOS")) {
                                    if (!vo.getCoinCode().contains("(EOS)")) {
                                        vo.setCoinCodeShow(vo.getCoinCode() + "(EOS)");
                                    }
                                } else if (vo.getMainNetwork().equals("CMEMO")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getMainNetwork().equals("KASPA")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getMainNetwork().equals("Fraxtal")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getCoinCode().equals("BONDLY(BEP20)")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else {
                                    vo.setCoinCodeShow(vo.getCoinCode() + "(" + vo.getMainNetwork() + ")");
                                }
                            } else if (vo.getCoinCode().equals(vo.getMainNetwork())) {
                                if (vo.getCoinCode().contains("TRX")) {
                                    vo.setCoinCodeShow(vo.getCoinCode() + "(TRON)");
                                } else if (vo.getCoinCode().equals("IFC(1932)")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getCoinCode().equals("ETH")) {
                                    vo.setCoinCodeShow(vo.getCoinCode() + "(ERC20)");
                                } else {
                                    vo.setCoinCodeShow(vo.getCoinCode() + "(" + vo.getMainNetwork() + ")");
                                }

                            } else if (vo.getCoinCode().equals("WETH") || vo.getCoinCode().equals("ETHPLO")) {
                                vo.setCoinCodeShow(vo.getCoinCode() + "(ERC20)");

                            } else if (vo.getCoinCode().equals("XRPG") || vo.getCoinCode().equals("XRPAYNET")) {
                                vo.setCoinCodeShow(vo.getCoinCode() + "(XRP)");

                            } else {
                                vo.setCoinCodeShow(vo.getCoinCode());
                            }

                            if (userAssetsInfoDOMap.containsKey(x.getCoinCode())) {
                                vo.setBalance(userAssetsInfoDOMap.get(x.getCoinCode()).getAvailableAmount());
                                vo.setConvertUsdtBalance(CoinBalanceUtils.convertUsdcPrice(x.getTransferCoinCode(), vo.getBalance(), managerUtils));

                                if (x.getCoinCode().equals(Constants.COIN_CODE_BTC)) {
                                    resuList.add(vo);
                                } else {
                                    tmpBalanceList.add(vo);
                                }
                            } else {
                                tmpZeroList.add(vo);
                            }
                        }
                    }
                }));

        // 有余额的币排序
        tmpBalanceList.sort(new Comparator<QueryCoinListByTypeVO>() {
            @Override
            public int compare(QueryCoinListByTypeVO o1, QueryCoinListByTypeVO o2) {
                return NumberValidationUtils.compare(o2.getConvertUsdtBalance(), o1.getConvertUsdtBalance());
            }
        });

        // 加到结果集返回
        resuList.addAll(tmpBalanceList);
        resuList.addAll(tmpZeroList);
        return resuList;
    }

    public List<QueryCoinListVO> buildCoinList(CoinListDO coinListDO,String sourceFlag, UserLoginDO userDO) {
        List<QueryCoinListVO> resuList = new ArrayList<>();
        if(ObjectUtil.isEmpty(coinListDO) || CollectionUtils.isEmpty(coinListDO.getCoinDOList())){
            return  resuList;
        }

        List<String> testCode = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.TEST_COIN_CODES).split(",")));

        JSONObject object = JSONObject.parseObject(DataUtils.getConfig(Constants.HIDDEN_COIN_CODES));
        List<String> coinList = new ArrayList<>(Arrays.asList(object.getString("all").split(",")));
        List<String> hiddenList = new ArrayList<>();
        if (object.containsKey(sourceFlag)){
            String coins = object.getString(sourceFlag);
            hiddenList.addAll(Arrays.asList(coins.split(",")));
        }
        String origin = userDO.getRequest().getHeader("Origin");
        boolean flag;
        String memoFlag = DataUtils.getConfig(Constants.BTC_MEMO_FLAG);
        if (!StringUtils.isEmpty(memoFlag) && memoFlag.equals("Y")) {
            List<String> domainName = new ArrayList<>(Arrays.asList(DataUtils.getConfig(Constants.BTC_SOURCE_FLAG).split(",")));
            flag = domainName.stream().anyMatch(s -> (!StringUtils.isEmpty(origin) && origin.endsWith(s)) || (!StringUtils.isEmpty(sourceFlag) && s.equals(sourceFlag)));
        } else  {
            flag = true;
        }
        String notBeSource = DataUtils.getConfig(Constants.NOT_BE_SOURCE_COIN);
        List<String> notBeSourceList = Arrays.asList(notBeSource.split(","));
        coinListDO.getCoinDOList()
                .forEach(x -> {
                    if ("BURN(CORE)".equals(x.getCoinCode()) && !"burndex".equals(sourceFlag)) {
                        return;
                    }
                    if (!testCode.contains(x.getCoinCode()) || "coinTest".equals(sourceFlag)) {
                        if (!coinList.contains(x.getCoinCode()) || hiddenList.contains(x.getCoinCode())) {
                            QueryCoinListVO vo = new QueryCoinListVO();
                            BeanUtil.copyProperties(x, vo);
                            vo.setContact(x.getContact());
//                    if(!x.getNoSupportList().isEmpty()){
//                        List<String> collect = x.getNoSupportList().stream().map(CoinDO::getCoinCode).collect(Collectors.toList());
//                        String noSupportSql = StringUtils.collectionToDelimitedString(collect, ",", "", "");
//                        vo.setNoSupportCoin(noSupportSql);
//                    }

                            String NoSupportStr = x.getNoSupportStr();

                            if (!StringUtils.isEmpty(NoSupportStr)) {
                                vo.setNoSupportCoin(NoSupportStr);
                            }
                            if (notBeSourceList.contains(x.getCoinCode())) {
                                String noSupportStr = x.getNoSupportStr();
                                if (!StringUtils.isEmpty(noSupportStr)) {
                                    List<CoinDO> coinListDOList = coinListDO.getCoinDOList();
                                    for (CoinDO coinDO : coinListDOList) {
                                        if (!noSupportStr.contains(coinDO.getCoinCode())) {
                                            noSupportStr = noSupportStr + "," + coinDO.getCoinCode();
                                        }

                                    }
                                    vo.setNoSupportCoin(noSupportStr);
                                } else {
                                    vo.setNoSupportCoin("");
                                }
                            }
                            if (!flag && Constants.COIN_CODE_BTC.equals(x.getCoinCode())) {
                                Set<String> noSupportOriginalCoins = new HashSet<>(Arrays.asList(x.getNoSupportStr().split(",")));
                                Set<String> noSupportCoins = new HashSet<>(noSupportOriginalCoins);
                                List<CoinDO> coinListDOList = coinListDO.getCoinDOList();
                                for (CoinDO coinDO : coinListDOList) {
                                    noSupportCoins.add(coinDO.getCoinCode());
                                }
                                String noSupportStrBtc = StringUtils.collectionToDelimitedString(noSupportCoins, ",", "", "");
                                vo.setNoSupportCoin(noSupportStrBtc);
                            }
                            String coinCodeShow = x.getCoinCode();
                            if (!StringUtils.isEmpty(x.getMainNetwork()) && !x.getCoinCode().contains(x.getMainNetwork())) {

                                if (x.getMainNetwork().equals("ETH")) {
                                    if (!x.getCoinCode().contains("(ERC20)")) {
                                        coinCodeShow = x.getCoinCode() + "(ERC20)";
                                    }
                                } else if (x.getMainNetwork().equals("TRX")) {
                                    if (!x.getCoinCode().contains("(TRON)")) {
                                        coinCodeShow = x.getCoinCode() + "(TRON)";
                                    }
                                } else if (x.getMainNetwork().equals("POLYGON")) {
                                    if (!x.getCoinCode().contains("(POL)")) {
                                        coinCodeShow = x.getCoinCode() + "(POL)";
                                    }
                                } else if (x.getMainNetwork().equals("AVAXC")) {
                                    if (!x.getCoinCode().contains("(C-Chain)")) {
                                        coinCodeShow = x.getCoinCode() + "(C-Chain)";
                                    }
                                } else if (x.getMainNetwork().equals("Harmony")) {
                                    if (!x.getCoinCode().contains("(HRC20)")) {
                                        coinCodeShow = x.getCoinCode() + "(HRC20)";
                                    }
                                } else if (x.getMainNetwork().equals("DRAC")) {
                                    if (!x.getCoinCode().contains("(DRC20)")) {
                                        coinCodeShow = x.getCoinCode() + "(DRC20)";
                                    }
                                } else if (x.getMainNetwork().equals("ORC")) {
                                    if (!x.getCoinCode().contains("(ORC)")) {
                                        coinCodeShow = x.getCoinCode() + "(ORC)";
                                    }
                                } else if (x.getMainNetwork().equals("CRONOS")) {
                                    if (!x.getCoinCode().contains("(CRONOS)")) {
                                        coinCodeShow = x.getCoinCode() + "(CRONOS)";
                                    }
                                } else if (x.getMainNetwork().equals("EOS")) {
                                    if (!x.getCoinCode().contains("(EOS)")) {
                                        coinCodeShow = x.getCoinCode() + "(EOS)";
                                    }
                                } else if (x.getCoinCode().equals("BONDLY(BEP20)")) {
                                    coinCodeShow = x.getCoinCode();
                                } else if (vo.getMainNetwork().equals("CMEMO")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getMainNetwork().equals("KASPA")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else if (vo.getMainNetwork().equals("Fraxtal")) {
                                    vo.setCoinCodeShow(vo.getCoinCode());
                                } else {
                                    coinCodeShow = x.getCoinCode() + "(" + x.getMainNetwork() + ")";
                                }
                            } else if (x.getCoinCode().equals(x.getMainNetwork())) {
                                if (x.getCoinCode().contains("TRX")) {
                                    coinCodeShow = x.getCoinCode() + "(TRON)";
                                } else if (x.getCoinCode().equals("IFC(1932)")) {
                                    coinCodeShow = x.getCoinCode();
                                } else if (x.getCoinCode().equals("ETH")) {
                                    coinCodeShow = x.getCoinCode() + "(ERC20)";
                                } else {
                                    coinCodeShow = x.getCoinCode() + "(" + x.getMainNetwork() + ")";
                                }

                            } else if (x.getCoinCode().equals("WETH") || x.getCoinCode().equals("ETHPLO")) {
                                coinCodeShow = x.getCoinCode() + "(ERC20)";

                            } else if (x.getCoinCode().equals("XRPG") || x.getCoinCode().equals("XRPAYNET")) {
                                coinCodeShow = x.getCoinCode() + "(XRP)";

                            } else if (x.getCoinCode().equals("MIOTA")) {
                                coinCodeShow = x.getCoinCode() + "(XRP)";

                            } else {
                                coinCodeShow = x.getCoinCode();
                            }
                            vo.setCoinCodeShow(coinCodeShow);
                            resuList.add(vo);

                            if (vo.getMainNetwork().equals("POLYGON")) {
                                QueryCoinListVO vo2 = new QueryCoinListVO();
                                BeanUtil.copyProperties(vo, vo2);
                                if (vo2.getCoinCode().equals("POL(POL)")) {
                                    vo2.setCoinAllCode(vo2.getCoinAllCode().replace("POL", "MATIC"));
                                    vo2.setCoinCode(vo2.getCoinCode().replace("POL", "MATIC"));
                                    vo2.setCoinCodeShow(vo2.getCoinCodeShow().replace("POL", "MATIC"));
                                } else {
                                    vo2.setCoinAllCode(vo2.getCoinAllCode().replace("(POL)", "(MATIC)"));
                                    vo2.setCoinCode(vo2.getCoinCode().replace("(POL)", "(MATIC)"));
                                    vo2.setCoinCodeShow(vo2.getCoinCodeShow().replace("(POL)", "(MATIC)"));
                                }
                                resuList.add(vo2);
                            }
                        }
                    }
                });

        List<QueryCoinListVO> collect = new ArrayList<>();
        JSONObject sortedConfig = JSONObject.parseObject(DataUtils.getConfig(Constants.SOURCE_COIN_CODES_SORT));
        if (sortedConfig.containsKey(sourceFlag)) {
            JSONObject jsonObject = sortedConfig.getJSONObject(sourceFlag);
            collect = resuList.stream().sorted(Comparator.comparingInt(vo -> {
                String sortCode = "99";
                if (!StringUtils.isEmpty(jsonObject.getString(vo.getCoinCode()))) {
                    sortCode = jsonObject.getString(vo.getCoinCode());
                }
                return Integer.parseInt(sortCode);
            })).collect(Collectors.toList());
        }
        if (collect.isEmpty()) {
            return resuList;
        } else {
            return collect;
        }
    }


    public Pair<CoinDO, CoinDO> buildCoinDO(QueryBaseInfoReq req) {

        //币种模型
        CoinDO depositCoinCodeDO = new CoinDO(req.getDepositCoinCode())
                .convertUsdtOmni()
                .checkOnline(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST)
                .build();

        CoinDO receiveCoinCodeDO = new CoinDO(req.getReceiveCoinCode())
                .convertUsdtOmni()
                .checkOnline(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST)
                .build();

        //如果在配置中, 就允许相同币种兑换
        String config = DataUtils.getConfig(Constants.OMNI_SAME_CURRENCY_EXCHANGE);
        if(ObjectUtil.isEmpty(config) || !new ArrayList<>(Arrays.asList(config.split(","))).contains(depositCoinCodeDO.getCoinCode())){
            //存入和接收货币不能相同
            BusinessException.thorwExceptionIfTrue(
                    depositCoinCodeDO.isSelf(receiveCoinCodeDO), ResponseErrorCodeEnum.COIN_NOT_EQUALS
            );
        }


        return new Pair<>(depositCoinCodeDO, receiveCoinCodeDO);
    }

    /**
     * 查询可用币种列表
     * @return
     */
    public Map<String, CoinDO> findAvailableMap() {

        return findAvailable().stream().
                collect(Collectors.toMap(CoinDO::getCoinCode, Function.identity()));
    }

    /**
     * 查询可用币种列表
     * @return
     */
    public List<CoinDO> findAvailable() {
        CoinListDO coinListDO = coinListRepository.find(new CoinDO(), true, false);

        return coinListDO.getCoinDOList();
    }

    public Pair<CoinDO, CoinDO> buildCoinDO(QuoteReq req) {

        //币种模型
        CoinDO depositCoinCodeDO = new CoinDO(req.getDepositCoinCode())
                .convertUsdtOmni()
                .checkOnline(ResponseErrorCodeEnum.DEPOSIT_COIN_NOT_EXIST)
                .build();

        CoinDO receiveCoinCodeDO = new CoinDO(req.getReceiveCoinCode())
                .convertUsdtOmni()
                .checkOnline(ResponseErrorCodeEnum.RECEIVE_COIN_NOT_EXIST)
                .build();

        //存入和接收货币不能相同
        BusinessException.thorwExceptionIfTrue(
                depositCoinCodeDO.isSelf(receiveCoinCodeDO), ResponseErrorCodeEnum.COIN_NOT_EQUALS
        );

        return new Pair<>(depositCoinCodeDO, receiveCoinCodeDO);
    }
}
