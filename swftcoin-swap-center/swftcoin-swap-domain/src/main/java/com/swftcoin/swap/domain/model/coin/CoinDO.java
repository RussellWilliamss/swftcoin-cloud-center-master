package com.swftcoin.swap.domain.model.coin;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.swftcoin.db.dao.coinList.CoinListExtPO;
import com.swftcoin.db.dao.coinList.CoinListPO;
import com.swftcoin.infrastructure.common.Constants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.infrastructure.utils.SystemUtils;
import com.swftcoin.swap.infrastructure.utils.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Data
@Slf4j
public class CoinDO {

    private String coinCode;

    private Long id;

    private SupportType supportType;

    private String isSupportMemo;

    private String mainNetwork;

    private String transferCoinCode;

    private CoinTypeEnum coinType;

    private List<CoinDO> noSupportList;

    private String noSupportStr;

    private String coinAllCode;

    private String coinName;

    private String coinImageUrl;

    private String isOnline;

    private String isCharge;

    private String isWithdraw;

    private String isTransfer;

    private String isAvailable;

    private String isSupportAdvanced;

    private String isRevert;

    private String isStable;

    private String isDefi;

    private String isNft;

    private String isBsc;

    private String isHeco;

    private String isDot;

    private String isCoinbase;

    private String contact;

    private Integer coinDecimal;

    private Integer coinVersion;

    private Float score;

    private String drawTips;

    private String address;



    public CoinDO(String coinCode, String coinType, String supportType, String mainNetwork) {

        this.setCoinCode(coinCode);
        this.setCoinType(CoinTypeEnum.getEnumByType(coinType));
        this.setTransferCoinCode(transferCoinCode(coinCode));
        this.setNoSupportList();
        this.setMainNetwork(mainNetwork);
        this.setSupportType(SupportType.getEnumByMsg(supportType));

    }

    public CoinDO(String coinCode, String addr) {
        this.setCoinCode(coinCode);
        this.setAddress(addr);
        this.setTransferCoinCode(transferCoinCode(coinCode));
    }

    public CoinDO() {

    }

    public String getExploreUrl() {
        String explore = getExplore();
        if(!ObjectUtil.isEmpty(explore) && JSONUtil.isJson(explore)){
            JSONObject exploreObj = JSON.parseObject(explore);
            return exploreObj.getString("URL");
        }
        return null;
    }

    public String getExploreTransUrl() {
        String explore = getExplore();

        if(!ObjectUtil.isEmpty(explore) && JSONUtil.isJson(explore)){
            JSONObject exploreObj = JSON.parseObject(explore);
            return exploreObj.getString("TRANS_URL");
        }
        return null;
    }

    public CoinDO(String coinCode) {
        this.coinCode = coinCode;
        this.setTransferCoinCode(transferCoinCode(coinCode));
    }

    public CoinDO(int chainId,String tokenAddress) {
        CoinListExtPO coinListExtPO = new CoinListExtPO();
        coinListExtPO.setNftContact(tokenAddress);
        coinListExtPO.setChainId(chainId+"");
        CoinListPO po = ServiceUtilMS.getManagerUtils().getCoinListMapper().selectByContactAndChainId(coinListExtPO);
        if (po != null){
            this.coinCode = po.getCoinCode();
            this.setTransferCoinCode(transferCoinCode(coinCode));
        }else {
            throw  new BusinessException(ResponseErrorCodeEnum.COIN_NOT_EXIST);
        }

    }

    public String getExplore() {
        return CopyData.getExplore(coinCode);
    }

    public void setNoSupportList() {
        Optional.ofNullable(this.getTransferCoinCode())
                .ifPresent(transferCoin ->{
                    noSupportList = new ArrayList<>();
                    String noSupportCoin = ServiceUtilMS.getManagerUtils().getRedisUtil().get(transferCoin + Constants.NO_EX_COIN);
                    if (!StringUtils.isEmpty(noSupportCoin) ) {
                        List<String> noSupportCoinList = new ArrayList<>(Arrays.asList((noSupportCoin).split(",")));
                        //如果在配置中, 就允许相同币种兑换
                        String config = DataUtils.getConfig(Constants.OMNI_SAME_CURRENCY_EXCHANGE);
                        if(ObjectUtil.isEmpty(config) || !new ArrayList<>(Arrays.asList(config.split(","))).contains(coinCode)){
                            noSupportCoinList.add(coinCode);
                        }
                        noSupportCoinList.forEach(x -> noSupportList.add(new CoinDO(x)));
                    }
                });
    }

    public void setNoSupportStr() {
        Optional.ofNullable(this.getTransferCoinCode())
                .ifPresent(transferCoin ->{
                    noSupportStr = ServiceUtilMS.getManagerUtils().getRedisUtil().get(transferCoin + Constants.NO_EX_COIN);
                    String config = DataUtils.getConfig(Constants.OMNI_SAME_CURRENCY_EXCHANGE);

                    if (StringUtils.isEmpty(noSupportStr) ) {
                        if(ObjectUtil.isEmpty(config) || !new ArrayList<>(Arrays.asList(config.split(","))).contains(coinCode)){
                            noSupportStr = coinCode;
                        }

                    } else {
                        if(ObjectUtil.isEmpty(config) || !new ArrayList<>(Arrays.asList(config.split(","))).contains(coinCode)){
                            noSupportStr = noSupportStr + "," + coinCode;
                        }
                    }

                });
    }

    public CoinDO convertUsdtOmni() {
        if(!ObjectUtil.isEmpty(this.getCoinCode())){
            this.setCoinCode(coinCode.equals(Constants.COIN_CODE_USDT) ? Constants.COIN_CODE_USDT_OMNI : coinCode);
        }

        return this;
    }

    public CoinDO convertUsdt() {
        if(!ObjectUtil.isEmpty(this.getCoinCode())){
            this.setCoinCode(coinCode.equals(Constants.COIN_CODE_USDT_OMNI) ? Constants.COIN_CODE_USDT : coinCode);
        }

        return this;
    }

    public List<String> getExSameCoin() {
        List<String> coinList = new ArrayList<>();
        String configCode = Constants.EX_SAME_COIN_ + transferCoinCode;
        String configVal = DataUtils.getConfig(configCode);
        if (StringUtils.isEmpty(configVal)) {
            return coinList;
        }
        return new ArrayList<>(Arrays.asList(configVal.split(",")));
    }

    public enum CoinTypeEnum {

        defi("defi", "isDefi", "Y"),
        stable("stable", "isStable", "Y"),
        gamefi("gamefi", "isGamefi", "Y"),
        nft("nft", "isNft", "Y"),
        dot("dot", "isDot", "Y"),
        polygon("polygon", "mainNetwork", "POLYGON"),
        oec("oec", "mainNetwork", "OKExChain"),
        bsc("bsc", "mainNetwork", "BSC"),
        heco("heco", "mainNetwork", "HECO"),
        coinbase("coinbase", "isCoinbase", "Y"),
        tt("tt", "mainNetwork", "TT"),
        btc("btc", "mainNetwork", "BTC"),
        eth("eth", "mainNetwork", "ETH"),
        eos("eos", "mainNetwork", "EOS"),
        arbitrum("arbitrum", "mainNetwork", "ARB"),
        fantom("fantom", "mainNetwork", "FTM"),
        avaxc("avaxc", "mainNetwork", "AVAXC"),
        avalanche("avalanche", "mainNetwork", "AVAX"),
        solana("solana", "mainNetwork", "SOL"),
        terra("terra", "mainNetwork", "LUNA"),
        xdc("xdc", "mainNetwork", "XDC"),
        ksm("ksm", "mainNetwork", "KSM"),
        iost("iost", "mainNetwork", "IOST"),
        Tt("Tt", "mainNetwork", "TT"),
        tron("tron", "mainNetwork", "TRX"),
        bnb("bnb", "mainNetwork", "BNB"),
        klay("klay", "mainNetwork", "KLAY"),
        xrp("xrp", "mainNetwork", "XRP"),
        orc("orc", "mainNetwork", "ORC"),
        sgb("sgb", "mainNetwork", "SGB"),
        harmony("harmony", "mainNetwork", "Harmony"),
        hpb("hpb", "mainNetwork", "HPB"),
        cronos("cronos", "mainNetwork", "CRONOS"),
        ame("ame", "mainNetwork", "AME"),
        ech("ech", "mainNetwork", "ECH"),
        cube("cube", "mainNetwork", "CUBE"),
        gnosis("gnosis","mainNetwork","GNOSIS"),
        truechain("truechain", "mainNetwork", "TRUE"),
        etc("etc","mainNetwork","ETC"),
        brise("brise","mainNetwork","BRISE"),
        etf("etf","mainNetwork","ETF"),
        ethw("ethw","mainNetwork","ETHW"),
        ethf("ethf","mainNetwork","ETHF"),
        kcc("kcc","mainNetwork","KCC"),
        optimism("optimism","mainNetwork","Optimism"),
        drac("drac","mainNetwork","DRAC"),
        dc("dc","mainNetwork","DC"),
        mtr("mtr","mainNetwork","MTR"),
        fsc("fsc","mainNetwork","FSC"),
        grc30("grc30","mainNetwork","grc30"),
        core("core","mainNetwork","CORE"),
        bttc("bttc","mainNetwork","BTTC"),
        zkSync("zksync","mainNetwork","ZKSYNC"),
        near("near","mainNetwork","NEAR"),
        frz("frz","mainNetwork","FRZ"),
        apt("apt","mainNetwork","APT"),
        dbc("dbc","mainNetwork","DBC"),
        cru("cru","mainNetwork","CRU"),
        dogechain("dogechain","mainNetwork","DC"),
        ontologyevm("ontologyevm","mainNetwork","ORC"),
        fvm("fvm","mainNetwork","FVM"),
        cfx("cfx","mainNetwork","CFX"),
        aurora("aurora","mainNetwork","AURORA"),
        evm("evm","mainNetwork","EVM"),
        base("base","mainNetwork","BASE"),
        linea("linea","mainNetwork","LINEA"),
        pego("pego","mainNetwork","PEGO"),
        opbnb("opbnb","mainNetwork","opBNB"),
        mnt("mnt","mainNetwork","MNT"),
        ozo("ozo","mainNetwork","OZO"),
        etrc20("etrc20","mainNetwork","ETRC20"),
        qitmeer("qitmeer","mainNetwork","QITMEER"),
        patex("patex","mainNetwork","PATEX"),
        zkevm("zkevm","mainNetwork","zkEVM"),
        scroll("scroll","mainNetwork","SCROLL"),
        xvg("xvg","mainNetwork","XVG"),
        dis("dis","mainNetwork","DIS"),
        metis("metis","mainNetwork","Metis"),
        moonbeam("moonbeam","mainNetwork","Moonbeam"),
        moonriver("moonriver","mainNetwork","Moonriver"),
        manta("manta","mainNetwork","Manta"),
        aelf("aelf","mainNetwork","AELF"),
        cmemo("cmemo","mainNetwork","CMEMO"),
        strk("strk","mainNetwork","STRK"),
        blast("blast","mainNetwork","Blast"),
        pls("pls","mainNetwork","PLS"),
        area("area","mainNetwork","AREA"),
        merlin("merlin","mainNetwork","Merlin"),
        fraxtal("fraxtal","mainNetwork","Fraxtal"),
        xlayer("xlayer","mainNetwork","XLayer"),
        ton("ton","mainNetwork","TON"),
        onchain("onchain","mainNetwork","Onchain"),
        celo("celo","mainNetwork","CELO"),
        ape("ape","mainNetwork","APE"),
        laika("laika","mainNetwork","LAIKA"),
        vana("vana","mainNetwork","VANA"),
        sonic("sonic","mainNetwork","Sonic"),
        bera("bera","mainNetwork","BERA"),
        unichain("unichain","mainNetwork","Unichain"),
        hashkey("hashkey","mainNetwork","HashKey"),
        worldchain("worldchain","mainNetwork","WorldChain"),
        qubetics("qubetics","mainNetwork","Qubetics"),
        hyperevm("hyperevm","mainNetwork","HyperEVM")
        ;

        private String type;

        private String name;

        private String value;

        CoinTypeEnum(String type, String name, String value) {
            this.type = type;
            this.name = name;
            this.value = value;
        }

        public String getType() {
            return type;
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return "CoinTypeEnum{" +
                    "type='" + type + '\'' +
                    ", name='" + name + '\'' +
                    ", value='" + value + '\'' +
                    '}';
        }

        public static CoinDO.CoinTypeEnum getEnumByType(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (CoinDO.CoinTypeEnum value : values()) {
                if(value.getType().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }


    /**
     * 获取目前系统开放的币种
     *
     * @return
     */
    public static List<String> getOnlineCodesList(ManagerUtils managerUtils) {

        return CoinListUtils.getAllCodesList();
    }


    /**
     * 币种是否在链上
     * @param ex
     * @return
     */
    public CoinDO checkOnline(ResponseErrorCodeEnum ex) {

        BusinessException.thorwExceptionIfEmpty(this.getCoinCode());

        BusinessException.thorwExceptionIfFalse(
                getOnlineCodesList(ServiceUtilMS.getManagerUtils()).contains(this.getCoinCode()),
                ex

        );
        return this;
    }

    public CoinDO build() {

        return this;
    }

    /**
     * 币种转换
     */
    public static String transferCoinCode(String coinCode) {
        return ExchangeUtils.transferCoinCode(coinCode);
    }

    public enum SupportType {

        ADVANCED("advanced","Y"),
        SIMPLE("simple","Y");


        private final String type;


        private final String code;


        SupportType(String type,String code) {
            this.type = type;
            this.code = code;
        }

        public String getType() {
            return type;
        }

        public String getCode() {
            return code;
        }


        public static CoinDO.SupportType getEnumByMsg(String type){
            if(ObjectUtil.isEmpty(type)){
                return null;
            }

            for (CoinDO.SupportType value : values()) {
                if(value.getType().equalsIgnoreCase(type)){
                    return value;
                }
            }
            return null;
        }
    }

    public Boolean isSelf(CoinDO target) {

        return this.getCoinCode().equals(target.getCoinCode());
    }

}
