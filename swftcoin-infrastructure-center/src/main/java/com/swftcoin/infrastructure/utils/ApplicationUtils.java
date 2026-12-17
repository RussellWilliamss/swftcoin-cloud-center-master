package com.swftcoin.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

@Component
@RefreshScope
@Data
public class ApplicationUtils {

    @Value(value = "${coin_list.memo_codes}")
    private String memoCodes = "";

    @Value(value = "${coin_list.not_push_code}")
    private String notPushCode = "";

    @Value(value = "${coin_list.eos_series_code}")
    private String eosSeriesCodes = "";

    @Value(value = "${coin_list.vaulta_series_code}")
    private String vaultaSeriesCodes = "";

    @Value(value = "${coin_list.ont_series_code}")
    private String ontSeriesCodes = "";

    @Value(value = "${coin_list.etp_series_code}")
    private String etpSeriesCodes = "";

    @Value(value = "${coin_list.trx_series_code}")
    private String trxSeriesCodes = "";

    @Value(value = "${coin_list.hlp_series_code}")
    private String hlpSeriesCodes = "";

    @Value(value = "${coin_list.ddam_series_code}")
    private String ddamSeriesCodes = "";


    @Value(value = "${coin_list.iotx_series_code}")
    private String iotxSeriesCodes = "";

    @Value(value = "${coin_list.stellar_series_code}")
    private String stellarSeriesCodes = "";

    @Value(value = "${coin_list.xem_series_code}")
    private String xemSeriesCodes = "";

    @Value(value = "${coin_list.nuls_series_code}")
    private String nulsSeriesCodes = "";

    @Value(value = "${coin_list.nvtNerve_series_code}")
    private String nvtNerveSeriesCodes = "";

    @Value(value = "${coin_list.gpb_series_code}")
    private String gpbSeriesCodes = "";

    @Value(value = "${coin_list.sol_series_code}")
    private String solSeriesCodes = "";

    @Value(value = "${coin_list.bto_series_code}")
    private String btoSeriesCodes = "";

    @Value(value = "${coin_list.xmr_series_code}")
    private String xmrSeriesCodes = "";

    @Value(value = "${coin_list.evt_series_code}")
    private String evtSeriesCodes = "";

    @Value(value = "${coin_list.xrp_series_code}")
    private String xrpSeriesCodes = "";

    @Value(value = "${coin_list.actn_series_code}")
    private String actnSeriesCodes = "";

    @Value(value = "${coin_list.xqr_series_code}")
    private String xqrSeriesCodes = "";

    @Value(value = "${coin_list.pcx_series_code}")
    private String pcxSeriesCodes = "";

    @Value(value = "${coin_list.bos_series_code}")
    private String bosSeriesCodes = "";

    @Value(value = "${coin_list.vex_series_code}")
    private String vexSeriesCodes = "";


    @Value(value = "${coin_list.vds_series_code}")
    private String vdsSeriesCodes = "";

    @Value(value = "${coin_list.bnb_series_code}")
    private String bnbSeriesCodes = "";

    @Value(value = "${coin_list.cru_series_code}")
    private String cruSeriesCodes = "";

    @Value(value = "${coin_list.dbc_series_code}")
    private String dbcSeriesCodes = "";

    @Value(value = "${coin_list.bxr_series_code}")
    private String bxrSeriesCodes = "";

    @Value(value = "${coin_list.hvh_series_code}")
    private String hvhSeriesCodes = "";

    @Value(value = "${coin_list.blocx_series_code}")
    private String blocxSeriesCodes = "";

    @Value(value = "${coin_list.ton_series_code}")
    private String tonSeriesCodes = "";

    @Value(value = "${coin_list.aelf_series_code}")
    private String aelfSeriesCodes = "";

    @Value(value = "${coin_list.nkn_series_code}")
    private String nknSeriesCodes = "";

    @Value(value = "${coin_list.kaspa_series_code}")
    private String kaspaSeriesCodes = "";

    @Value(value = "${coin_list.apt_series_code}")
    private String aptSeriesCodes = "";

    @Value(value = "${coin_list.ndau_series_code}")
    private String ndauSeriesCodes = "";

    @Value(value = "${coin_list.yoyo_series_code}")
    private String yoyoSeriesCodes = "";

    @Value(value = "${coin_list.daps_series_code}")
    private String dapsSeriesCodes = "";

    @Value(value = "${coin_list.hpb_series_code}")
    private String hpbSeriesCodes = "";

    @Value(value = "${coin_list.ela_series_code}")
    private String elaSeriesCodes = "";

    @Value(value = "${coin_list.btc_same_address_coin}")
    private String btcSameAddressCoin = "";


    @Value(value = "${coin_list.xtz_series_code}")
    private String xtzSeriesCodes = "";

    @Value(value = "${coin_list.libra_series_code}")
    private String libraSeriesCodes = "";

    @Value(value = "${coin_list.nas_series_code}")
    private String nasSeriesCodes = "";

    @Value(value = "${coin_list.algo_series_code}")
    private String algoSeriesCodes = "";

    @Value(value = "${coin_list.btc_series_code}")
    private String btcSeriesCodes = "";

    @Value(value = "${coin_list.not_exchange_codes}")
    private String notExchangeCodes = "";


    @Value(value = "${blockchain.channel_no}")
    private String chainChannelNo = "";

    @Value(value = "${blockchain.private_key}")
    private String chainPrivateKey = "";

    @Value(value = "${block.scan.code}")
    private String blockScanCode;

    @Value(value = "${allow.platform}")
    private String allowPlatform;

    @Value(value = "${filter.dbfile}")
    private String dbfile = "";

    @Value(value = "${filter.dbfile2}")
    private String dbfile2 = "";

    @Value(value = "${coin_list.offline_signature_code}")
    private String offlineSignatureCodes = "";

    @Value(value = "${coin_list.only_exchange_code}")
    private String onlyExchangeCode = "";

    @Value(value = "${market.kline_period}")
    private String marketKlinePeriod = "";

    @Value(value = "${filter.noFilterUri}")
    private String noFilterUri = "";


    @Value(value = "${noGas.mainnet}")
    private String noGasMainNet = "";

    @Value(value = "${noGas.increase}")
    private String noGasIncrease = "";

    @Value(value = "${noGas.multiple}")
    private String noGasMultiple = "";

    @Value(value = "${noGas.user_increase}")
    private String noGasUserIncrease = "";

    @Value(value = "${noGas.tron-url}")
    private String noGasTronNodeUrl = "";

    @Value(value = "${ipProxy.cf}")
    private String ipProxyCF = "";

    @Value(value = "${ipProxy.aliyun}")
    private String ipProxyALIYUN = "";


    public List<String> getIpProxyCF() {
        return new ArrayList<>(Arrays.asList(ipProxyCF.split(",")));
    }

    public List<String> getIpProxyALIYUN() {
        return new ArrayList<>(Arrays.asList(ipProxyALIYUN.split(",")));
    }

    public String getNknSeriesCodes() {
        return nknSeriesCodes;
    }

    public void setNknSeriesCodes(String nknSeriesCodes) {
        this.nknSeriesCodes = nknSeriesCodes;
    }

    public List<String> getKlinePeriodList() {
        return new ArrayList<>(Arrays.asList(marketKlinePeriod.split(",")));

    }
    public List<String> getAlgoSeriesCode() {
        return new ArrayList<>(Arrays.asList(algoSeriesCodes.split(",")));

    }


    public List<String> getGpbSeriesCode() {
        return new ArrayList<>(Arrays.asList(gpbSeriesCodes.split(",")));
    }

    public List<String> getNvtNerveSeriesCode() {
        return new ArrayList<>(Arrays.asList(nvtNerveSeriesCodes.split(",")));
    }

    public List<String> getStellarSeriesCode() {
        return new ArrayList<>(Arrays.asList(stellarSeriesCodes.split(",")));
    }

    public List<String> getIotxSeriesCode() {

        return new ArrayList<>(Arrays.asList(iotxSeriesCodes.split(",")));
    }

    public List<String> getDdamSeriesCode() {

        return new ArrayList<>(Arrays.asList(ddamSeriesCodes.split(",")));
    }

    public List<String> getHlpSeriesCode() {
        return new ArrayList<>(Arrays.asList(hlpSeriesCodes.split(",")));
    }

    public List<String> getTrxSeriesCode() {
        return new ArrayList<>(Arrays.asList(trxSeriesCodes.split(",")));
    }

    public List<String> getEtpSeriesCode() {
        return new ArrayList<>(Arrays.asList(etpSeriesCodes.split(",")));
    }

    public List<String> getOntSeriesCode() {
        return new ArrayList<>(Arrays.asList(ontSeriesCodes.split(",")));
    }

    /**
     * EOS系列
     *
     * @return
     */
    public List<String> getEosSeriesCode() {

        return new ArrayList<>(Arrays.asList(eosSeriesCodes.split(",")));

    }

    public List<String> getVaultaSeriesCode() {

        return new ArrayList<>(Arrays.asList(vaultaSeriesCodes.split(",")));

    }


    public List<String> getNotPushCodes() {
        return new ArrayList<>(Arrays.asList(notPushCode.split(",")));
    }


    public List<String> getBtoSeriesCode() {
        return new ArrayList<>(Arrays.asList(btoSeriesCodes.split(",")));
    }

    public List<String> getXmrSeriesCode() {
        return new ArrayList<>(Arrays.asList(xmrSeriesCodes.split(",")));
    }


    public List<String> getPcxSeriesCode() {
        return new ArrayList<>(Arrays.asList(pcxSeriesCodes.split(",")));
    }

    public List<String> getBosSeriesCode() {
        return new ArrayList<>(Arrays.asList(bosSeriesCodes.split(",")));
    }

    public List<String> getVexSeriesCode() {
        return new ArrayList<>(Arrays.asList(vexSeriesCodes.split(",")));
    }

    public List<String> getBnbSeriesCode() {
        return new ArrayList<>(Arrays.asList(bnbSeriesCodes.split(",")));
    }

    public List<String> getYoyoSeriesCode() {
        return new ArrayList<>(Arrays.asList(yoyoSeriesCodes.split(",")));
    }


    public List<String> getDapsSeriesCode() {
        return new ArrayList<>(Arrays.asList(dapsSeriesCodes.split(",")));
    }

    public Collection<Object> geBlockScanCodes() {
        return new ArrayList<>(Arrays.asList(blockScanCode.split(",")));
    }


    public List<String> getCruSeriesCode() {
        return new ArrayList<>(Arrays.asList(cruSeriesCodes.split(",")));
    }

    public List<String> getDbcSeriesCode() {
        return new ArrayList<>(Arrays.asList(dbcSeriesCodes.split(",")));
    }

    public List<String> getHpbSeriesCode() {
        return new ArrayList<>(Arrays.asList(hpbSeriesCodes.split(",")));
    }

    public List<String> getBtcSameAddressList() {
        if(ObjectUtil.isEmpty(btcSameAddressCoin)){
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(btcSameAddressCoin.split(",")));
    }

    public List<String> getNulsSeriesCode() {
        return new ArrayList<>(Arrays.asList(nulsSeriesCodes.split(",")));
    }

    public List<String> getSolSeriesCode() {
        return new ArrayList<>(Arrays.asList(solSeriesCodes.split(",")));
    }

    public List<String> getXtzSeriesCode() {
        return new ArrayList<>(Arrays.asList(xtzSeriesCodes.split(",")));
    }

    public List<String> getNasSeriesCode() {
        return new ArrayList<>(Arrays.asList(nasSeriesCodes.split(",")));
    }

    public List<String> getXemSeriesCode() {
        return new ArrayList<>(Arrays.asList(xemSeriesCodes.split(",")));
    }

    public List<String> getElaSeriesCode() {
        return new ArrayList<>(Arrays.asList(elaSeriesCodes.split(",")));
    }

    public List<String> getXqrSeriesCode() {
        return new ArrayList<>(Arrays.asList(xqrSeriesCodes.split(",")));

    }

    public List<String> getActnSeriesCode() {
        return new ArrayList<>(Arrays.asList(actnSeriesCodes.split(",")));
    }

    public List<String> getVdsSeriesCode() {
        return new ArrayList<>(Arrays.asList(vdsSeriesCodes.split(",")));
    }

    public List<String> getEvtSeriesCode() {
        return new ArrayList<>(Arrays.asList(evtSeriesCodes.split(",")));

    }

    public List<String> getLibraSeriesCode() {
        return new ArrayList<>(Arrays.asList(libraSeriesCodes.split(",")));
    }

    public List<String> getXrpSeriesCode() {
        return new ArrayList<>(Arrays.asList(xrpSeriesCodes.split(",")));

    }

    public String getOfflineSignatureCode() {
        return offlineSignatureCodes;

    }

    public List<String> getNknSeriesCode() {
        return new ArrayList<>(Arrays.asList(nknSeriesCodes.split(",")));
    }
    public List<String> getBxrSeriesCode() {
        return new ArrayList<>(Arrays.asList(bxrSeriesCodes.split(",")));
    }

    public List<String> getHvhSeriesCode() {
        return new ArrayList<>(Arrays.asList(hvhSeriesCodes.split(",")));
    }

    public List<String> getBlocxSeriesCode() {
        return new ArrayList<>(Arrays.asList(blocxSeriesCodes.split(",")));
    }
    public List<String> getTonSeriesCode() {
        return new ArrayList<>(Arrays.asList(tonSeriesCodes.split(",")));
    }
    public List<String> getAelfSeriesCode() {
        return new ArrayList<>(Arrays.asList(aelfSeriesCodes.split(",")));
    }

    public List<String> getKaspaSeriesCode() {
        return new ArrayList<>(Arrays.asList(kaspaSeriesCodes.split(",")));
    }
    public List<String> getAptSeriesCode() {
        return new ArrayList<>(Arrays.asList(aptSeriesCodes.split(",")));
    }
}
