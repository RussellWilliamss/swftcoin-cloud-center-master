package com.swftcoin.swap.domain.repository;

import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListMapper;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.swap.api.vo.swap.QueryChainByCodeResp;
import com.swftcoin.swap.api.vo.swap.QueryChainByCodeVO;
import com.swftcoin.swap.domain.model.coin.CoinDO;
import com.swftcoin.swap.domain.model.coin.CoinListDO;
import com.swftcoin.swap.domain.translator.CoinListTranslator;
import com.swftcoin.swap.infrastructure.utils.DataUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class CoinListRepository {

    @Autowired
    private CoinListMapper coinListMapper;

    @Autowired
    private CoinListTranslator coinListTranslator ;


    /**
     * 根据币种模型查询符合的币种清单
     * @param coinDO
     * @param available true:固定搜索 available为 Y 的,false:supportType为空的时候默认搜索available为 Y 的
     * @param noSupport 是否查询不支持兑换币种列表
     * @return
     */
    public CoinListDO find(CoinDO coinDO, boolean available, Boolean noSupport) {

        CoinListExtPO coinListPO = coinListTranslator.translator2PO(coinDO, available, noSupport);

        List<CoinListPO> coinListPOList = coinListMapper.selectByParams(coinListPO);

        return coinListTranslator.translator2DO(coinListPOList);
    }

    /**
     * 根据币种模型查询符合的币种清单
     * @param coinDO
     * @return
     */
    public CoinListDO find(CoinDO coinDO) {
        return find(coinDO, false, false);
    }


    public List<QueryChainByCodeResp> queryChainByCode() {
        String coins = DataUtils.getConfig(Constants.SWAP_BRIDGERS_SUPPORT_COINS);
        List<String> list = Arrays.asList(coins.split(","));
        List respList = new ArrayList();
        for (String code : list) {
            QueryChainByCodeResp resp = new QueryChainByCodeResp();
            List resultList = new ArrayList();
            CoinListExtPO po = new CoinListExtPO();
            po.setIsSupportAdvanced(Constants.FLAG_Y);
            po.setCoinCode(code+"%");
            List<CoinListPO> coinList = coinListMapper.selectLikeCoinCode(po);
            for (CoinListPO coinListPO : coinList){
                if (coinListPO.getCoinCode().contains(".E") || coinListPO.getCoinCode().equals("ETHPLO")
                        || coinListPO.getCoinCode().equals("ETHW") || coinListPO.getCoinCode().equals("ETHF")
                        || coinListPO.getCoinCode().contains("SOL") || coinListPO.getCoinCode().contains("XTZ")
                        || coinListPO.getCoinCode().contains("ALGO") || coinListPO.getCoinCode().contains("XLM")){
                    continue;
                }
                QueryChainByCodeVO vo = new QueryChainByCodeVO();
                vo.setCoinCode(coinListPO.getCoinCode());
                vo.setCoinDecimal(coinListPO.getCoinDecimal());
                vo.setContact(coinListPO.getContact());
                vo.setMainNetwork(coinListPO.getMainNetwork());
                vo.setNetworkName(buildNetworkName(coinListPO.getMainNetwork()));
                resultList.add(vo);
            }
            resp.setCoin(code);
            resp.setChains(resultList);
            respList.add(resp);
        }
        return respList;
    }

    public String buildNetworkName(String mainNetwork){
        String name = mainNetwork;
        if (mainNetwork.equals("ARB")){
            name = "Arbitrum";
        }else if (mainNetwork.equals("BSC")){
            name = "BNB Chain";
        }else if (mainNetwork.equals("AVAXC")){
            name = "Avalanche C-Chain";
        }else if (mainNetwork.equals("ETH")){
            name = "Ethereum";
        }else if (mainNetwork.equals("ETHF")){
            name = "Ethereum Fair";
        }else if (mainNetwork.equals("FTM")){
            name = "Fantom";
        }else if (mainNetwork.equals("HECO")){
            name = "Huobi ECO Chain";
        }else if (mainNetwork.equals("POLYGON")){
            name = "Polygon";
        }else if (mainNetwork.equals("OKExChain")){
            name = "OKXChain";
        }else if (mainNetwork.equals("SOL")){
            name = "Solana";
        }else if (mainNetwork.equals("TRX")){
            name = "Tron";
        }else if (mainNetwork.equals("TT")){
            name = "ThunderCore";
        }


        return name;
    }

}
