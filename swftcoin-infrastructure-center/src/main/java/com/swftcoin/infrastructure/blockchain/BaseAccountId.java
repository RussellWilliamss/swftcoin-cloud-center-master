package com.swftcoin.infrastructure.blockchain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * # 基本户BTC、BCH、LTC、USDT BTG LBTC账户名称
 */
@Component
@RefreshScope
public class BaseAccountId {
    @Value("${chain.base.btc.account}")
    private String btcBaseAccountId;    //BTC 基本账户名称
    @Value("${chain.base.bcc.account}")
    private String bccBaseAccountId;    //BCC 基本账户名称
    @Value("${chain.base.ltc.account}")
    private String ltcBaseAccountId;    //LTC 基本账户名称
    @Value("${chain.base.usdt.account}")
    private String usdtBaseAccountId;   //USDT 基本账户名称
    @Value("${chain.base.btg.account}")
    private String btgBaseAccountId;    //BTG 基本账户名称
    @Value("${chain.base.lbtc.account}")
    private String lbtcBaseAccountId;   //LBTC 基本账户名称
    @Value("${chain.base.dgb.account}")
    private String dgbBaseAccountId;   //DGB 基本账户名称
    @Value("${chain.base.bcd.account}")
    private String bcdBaseAccountId;   //BCD 基本账户名称
    @Value("${chain.base.cnet.account}")
    private String cnetBaseAccountId;   //CNET 基本账户名称
    @Value("${chain.base.ckusd.account}")
    private String ckusdBaseAccountId;   //CKUSD 基本账户名称
    @Value("${chain.base.vips.account}")
    private String vipsBaseAccountId;   //VIPS 基本账户名称
    @Value("${chain.base.hndc.account}")
    private String hndcBaseAccountId;   //HNDC 基本账户名称
    @Value("${chain.base.fab.account}")
    private String fabBaseAccountId;   //FAB 基本账户名称
    @Value("${chain.base.rpd.account}")
    private String rpdBaseAccountId;   //RPD 基本账户名称
    @Value("${chain.base.impl.account}")
    private String implBaseAccountId;   //IMPL 基本账户名称
    @Value("${chain.base.tmc.account}")
    private String tmcBaseAccountId;   //TMC 基本账户名称
    @Value("${chain.base.god.account}")
    private String godBaseAccountId;   //GOD 基本账户名称
    @Value("${chain.base.doge.account}")
    private String dogeBaseAccountId;   //DOGE 基本账户名称
    @Value("${chain.base.etp.account}")
    private String etpBaseAccountId;   //ETP 基本账户名称
    @Value("${chain.base.dna.account}")
    private String dnaBaseAccountId;   //DNA 基本账户名称
    @Value("${chain.base.npw.account}")
    private String npwBaseAccountId;   //DOGE 基本账户名称
    @Value("${chain.base.ilc.account}")
    private String ilcBaseAccountId;   //ILC 基本账户名称
    @Value("${chain.base.divi.account}")
    private String diviBaseAccountId;   //DIVI 基本账户名称
    @Value("${chain.base.colx.account}")
    private String colxBaseAccountId;   //COLX 基本账户名称
    @Value("${chain.base.n8v.account}")
    private String n8vBaseAccountId;   //N8V 基本账户名称
    @Value("${chain.base.bfc.account}")
    private String bfcBaseAccountId;   //BFC 基本账户名称
    @Value("${chain.base.bch.account}")
    private String bchBaseAccountId;   //BCH 基本账户名称
    @Value("${chain.base.bsv.account}")
    private String bsvBaseAccountId;   //BSV 基本账户名称
    @Value("${chain.base.zer.account}")
    private String zerBaseAccountId;   //ZER 基本账户名称
    @Value("${chain.base.sprts.account}")
    private String sprtsBaseAccountId;   //SPROUTS 基本账户名称
    @Value("${chain.base.kpg.account}")
    private String kpgBaseAccountId;   //SPROUTS 基本账户名称
    @Value("${chain.base.unp.account}")
    private String unpBaseAccountId;   //SPROUTS 基本账户名称
    @Value("${chain.base.esn.account}")
    private String esnBaseAccountId;   //ESN 基本账户名称
    @Value("${chain.base.whive.account}")
    private String whiveBaseAccountId;   //WHIVE 基本账户名称
    @Value("${chain.base.mass.account}")
    private String massBaseAccountId;   //mass 基本账户名称
    @Value("${chain.base.ifc.account}")
    private String ifcBaseAccountId;   //IFC 基本账户名称
    @Value("${chain.base.grlc.account}")
    private String grlcBaseAccountId;   //GRLC 基本账户名称

    public String getGrlcBaseAccountId() {
        return grlcBaseAccountId;
    }

    public void setGrlcBaseAccountId(String grlcBaseAccountId) {
        this.grlcBaseAccountId = grlcBaseAccountId;
    }

    public String getIfcBaseAccountId() {
        return ifcBaseAccountId;
    }

    public void setIfcBaseAccountId(String ifcBaseAccountId) {
        this.ifcBaseAccountId = ifcBaseAccountId;
    }

    public String getMassBaseAccountId() {
        return massBaseAccountId;
    }

    public void setMassBaseAccountId(String massBaseAccountId) {
        this.massBaseAccountId = massBaseAccountId;
    }

    public String getEsnBaseAccountId() {
        return esnBaseAccountId;
    }

    public void setEsnBaseAccountId(String esnBaseAccountId) {
        this.esnBaseAccountId = esnBaseAccountId;
    }

    public String getWhiveBaseAccountId() {
        return whiveBaseAccountId;
    }

    public void setWhiveBaseAccountId(String whiveBaseAccountId) {
        this.whiveBaseAccountId = whiveBaseAccountId;
    }

    public String getDnaBaseAccountId() {
        return dnaBaseAccountId;
    }

    public void setDnaBaseAccountId(String dnaBaseAccountId) {
        this.dnaBaseAccountId = dnaBaseAccountId;
    }

    public String getVipsBaseAccountId() {
        return vipsBaseAccountId;
    }

    public void setVipsBaseAccountId(String vipsBaseAccountId) {
        this.vipsBaseAccountId = vipsBaseAccountId;
    }

    public String getCnetBaseAccountId() {
        return cnetBaseAccountId;
    }

    public void setCnetBaseAccountId(String cnetBaseAccountId) {
        this.cnetBaseAccountId = cnetBaseAccountId;
    }

    public String getCkusdBaseAccountId() {
        return ckusdBaseAccountId;
    }

    public void setCkusdBaseAccountId(String ckusdBaseAccountId) {
        this.ckusdBaseAccountId = ckusdBaseAccountId;
    }

    public String getBcdBaseAccountId() {
        return bcdBaseAccountId;
    }

    public void setBcdBaseAccountId(String bcdBaseAccountId) {
        this.bcdBaseAccountId = bcdBaseAccountId;
    }

    public String getBtcBaseAccountId() {
        return btcBaseAccountId;
    }

    public void setBtcBaseAccountId(String btcBaseAccountId) {
        this.btcBaseAccountId = btcBaseAccountId;
    }

    public String getBccBaseAccountId() {
        return bccBaseAccountId;
    }

    public void setBccBaseAccountId(String bccBaseAccountId) {
        this.bccBaseAccountId = bccBaseAccountId;
    }

    public String getLtcBaseAccountId() {
        return ltcBaseAccountId;
    }

    public void setLtcBaseAccountId(String ltcBaseAccountId) {
        this.ltcBaseAccountId = ltcBaseAccountId;
    }

    public String getUsdtBaseAccountId() {
        return usdtBaseAccountId;
    }

    public void setUsdtBaseAccountId(String usdtBaseAccountId) {
        this.usdtBaseAccountId = usdtBaseAccountId;
    }

    public String getBtgBaseAccountId() {
        return btgBaseAccountId;
    }

    public void setBtgBaseAccountId(String btgBaseAccountId) {
        this.btgBaseAccountId = btgBaseAccountId;
    }

    public String getLbtcBaseAccountId() {
        return lbtcBaseAccountId;
    }

    public void setLbtcBaseAccountId(String lbtcBaseAccountId) {
        this.lbtcBaseAccountId = lbtcBaseAccountId;
    }

    public String getDgbBaseAccountId() {
        return dgbBaseAccountId;
    }

    public void setDgbBaseAccountId(String dgbBaseAccountId) {
        this.dgbBaseAccountId = dgbBaseAccountId;
    }

    public String getHndcBaseAccountId() {
        return hndcBaseAccountId;
    }

    public void setHndcBaseAccountId(String hndcBaseAccountId) {
        this.hndcBaseAccountId = hndcBaseAccountId;
    }

    public String getFabBaseAccountId() {
        return fabBaseAccountId;
    }

    public void setFabBaseAccountId(String fabBaseAccountId) {
        this.fabBaseAccountId = fabBaseAccountId;
    }

    public String getRpdBaseAccountId() {
        return rpdBaseAccountId;
    }

    public void setRpdBaseAccountId(String rpdBaseAccountId) {
        this.rpdBaseAccountId = rpdBaseAccountId;
    }

    public String getImplBaseAccountId() {
        return implBaseAccountId;
    }

    public void setImplBaseAccountId(String implBaseAccountId) {
        this.implBaseAccountId = implBaseAccountId;
    }

    public String getTmcBaseAccountId() {
        return tmcBaseAccountId;
    }

    public void setTmcBaseAccountId(String tmcBaseAccountId) {
        this.tmcBaseAccountId = tmcBaseAccountId;
    }

    public String getGodBaseAccountId() {
        return godBaseAccountId;
    }

    public void setGodBaseAccountId(String godBaseAccountId) {
        this.godBaseAccountId = godBaseAccountId;
    }

    public String getDogeBaseAccountId() {
        return dogeBaseAccountId;
    }

    public void setDogeBaseAccountId(String dogeBaseAccountId) {
        this.dogeBaseAccountId = dogeBaseAccountId;
    }

    public String getEtpBaseAccountId() {
        return etpBaseAccountId;
    }

    public void setEtpBaseAccountId(String etpBaseAccountId) {
        this.etpBaseAccountId = etpBaseAccountId;
    }

    public String getNpwBaseAccountId() {
        return npwBaseAccountId;
    }

    public void setNpwBaseAccountId(String npwBaseAccountId) {
        this.npwBaseAccountId = npwBaseAccountId;
    }

    public String getIlcBaseAccountId() {
        return ilcBaseAccountId;
    }

    public void setIlcBaseAccountId(String ilcBaseAccountId) {
        this.ilcBaseAccountId = ilcBaseAccountId;
    }

    public String getDiviBaseAccountId() {
        return diviBaseAccountId;
    }

    public void setDiviBaseAccountId(String diviBaseAccountId) {
        this.diviBaseAccountId = diviBaseAccountId;
    }

    public String getColxBaseAccountId() {
        return colxBaseAccountId;
    }

    public void setColxBaseAccountId(String colxBaseAccountId) {
        this.colxBaseAccountId = colxBaseAccountId;
    }

    public String getN8vBaseAccountId() {
        return n8vBaseAccountId;
    }

    public void setN8vBaseAccountId(String n8vBaseAccountId) {
        this.n8vBaseAccountId = n8vBaseAccountId;
    }

    public String getBfcBaseAccountId() {
        return bfcBaseAccountId;
    }

    public void setBfcBaseAccountId(String bfcBaseAccountId) {
        this.bfcBaseAccountId = bfcBaseAccountId;
    }

    public String getBchBaseAccountId() {
        return bchBaseAccountId;
    }

    public void setBchBaseAccountId(String bchBaseAccountId) {
        this.bchBaseAccountId = bchBaseAccountId;
    }

    public String getBsvBaseAccountId() {
        return bsvBaseAccountId;
    }

    public void setBsvBaseAccountId(String bsvBaseAccountId) {
        this.bsvBaseAccountId = bsvBaseAccountId;
    }

    public String getZerBaseAccountId() {
        return zerBaseAccountId;
    }

    public void setZerBaseAccountId(String zerBaseAccountId) {
        this.zerBaseAccountId = zerBaseAccountId;
    }

    public String getSprtsBaseAccountId() {
        return sprtsBaseAccountId;
    }

    public void setSprtsBaseAccountId(String sprtsBaseAccountId) {
        this.sprtsBaseAccountId = sprtsBaseAccountId;
    }

    public String getKpgBaseAccountId() {
        return kpgBaseAccountId;
    }

    public void setKpgBaseAccountId(String kpgBaseAccountId) {
        this.kpgBaseAccountId = kpgBaseAccountId;
    }

    public String getUnpBaseAccountId() {
        return unpBaseAccountId;
    }

    public void setUnpBaseAccountId(String unpBaseAccountId) {
        this.unpBaseAccountId = unpBaseAccountId;
    }
}
