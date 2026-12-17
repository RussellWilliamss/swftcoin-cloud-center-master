package com.swftcoin.infrastructure.blockchain;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * 提币基本户信息
 */
@Component
@Data
public class DrawAccount implements Serializable {
    // ########提币BTC账户########
    @Value("${draw.btc.account}")
    private String drawBtcAddress;
    //    @Value("${draw.btc.label}")
    private String drawBtcLabel;
    // ########提币BCH账户########
    @Value("${draw.bch.account}")
    private String drawBchAddress;
    private String drawBchLabel;
    // ########提币BSV账户########
    @Value("${draw.bsv.account}")
    private String drawBsvAddress;
    private String drawBsvLabel;
    // ########提币LTC账户########
    @Value("${draw.ltc.account}")
    private String drawLtcAddress;
    private String drawLtcLabel;
    // ########提币BTG账户########
    @Value("${draw.btg.account}")
    private String drawBtgAddress;
    private String drawBtgLabel;
    // ########提币BCD账户########
    @Value("${draw.bcd.account}")
    private String drawBcdAddress;
    private String drawBcdLabel;
    // ########提币LBTC账户########
    @Value("${draw.lbtc.account}")
    private String drawLbtcAddress;
    private String drawLbtcLabel;
    // ########提币DGB账户########
    @Value("${draw.dgb.account}")
    private String drawDgbAddress;
    private String drawDgbLabel;
    // ########提币CNET账户########
    @Value("${draw.cnet.account}")
    private String drawCnetAddress;
    private String drawCnetLabel;
    // ########提币CKUSD账户########
    @Value("${draw.ckusd.account}")
    private String drawCkusdAddress;
    private String drawCkusdLabel;
    // ########提币VIPS账户########
    @Value("${draw.vips.account}")
    private String drawVipsAddress;
    private String drawVipsLabel;
    // ########提币HNDC账户########
    @Value("${draw.hndc.account}")
    private String drawHndcAddress;
    private String drawHndcLabel;
    // ########提币FAB账户########
    @Value("${draw.fab.account}")
    private String drawFabAddress;
    private String drawFabLabel;
    // ########提币RPD账户########
    @Value("${draw.rpd.account}")
    private String drawRpdAddress;
    private String drawRpdLabel;
    // ########提币IMPL账户########
    @Value("${draw.impl.account}")
    private String drawImplAddress;
    private String drawImplLabel;
    // ########提币TMC账户########
    @Value("${draw.tmc.account}")
    private String drawTmcAddress;
    private String drawTmcLabel;
    // ########提币GOD账户########
    @Value("${draw.god.account}")
    private String drawGodAddress;
    private String drawGodLabel;
    // ########提币DOGE账户########
    @Value("${draw.doge.account}")
    private String drawDogeAddress;
    private String drawDogeLabel;
    // ########提币NPW账户########
    @Value("${draw.npw.account}")
    private String drawNpwAddress;
    private String drawNpwLabel;
    // ########提币DIVI账户########
    @Value("${draw.divi.account}")
    private String drawDiviAddress;
    private String drawDiviLabel;
    // ########提币COLX账户########
    @Value("${draw.colx.account}")
    private String drawColxAddress;
    private String drawColxLabel;
    // ########提币N8V账户########
    @Value("${draw.n8v.account}")
    private String drawN8vAddress;
    private String drawN8vLabel;
    // ########提币BFC账户########
    @Value("${draw.bfc.account}")
    private String drawBfcAddress;
    private String drawBfcLabel;
    // ########提币ZER账户########
    @Value("${draw.zer.account}")
    private String drawZerAddress;
    private String drawZerLabel;
    // ########提币SPROUTS账户########
    @Value("${draw.sprts.account}")
    private String drawSprtsAddress;
    private String drawSprtsLabel;
    // ########提币KPG账户########
    @Value("${draw.kpg.account}")
    private String drawKpgAddress;
    private String drawKpgLabel;
    // ########提币UNP账户########
    @Value("${draw.unp.account}")
    private String drawUnpAddress;
    private String drawUnpLabel;
    // ########提币ESN账户########
    @Value("${draw.esn.account}")
    private String drawEsnAddress;
    private String drawEsnLabel;
    // ########提币WHIVE账户########
    @Value("${draw.whive.account}")
    private String drawWhiveAddress;
    private String drawWhiveLabel;
    // ########提币MASS账户########
    @Value("${draw.mass.account}")
    private String drawMassAddress;
    private String drawMassLabel;
    // ########提币IFC账户########
    @Value("${draw.ifc.account}")
    private String drawIfcAddress;
    private String drawIfcLabel;
    // ########提币GRLC账户########
    @Value("${draw.grlc.account}")
    private String drawGrlcAddress;
    private String drawGrlcLabel;
    // NKN
    @Value("${draw.nkn.address}")
    private String drawNknAddress;
    @Value("${draw.nkn.label}")
    private String drawNknLabel;
    // ########提币ILC账户########
    @Value("${draw.ilc.account}")
    private String drawIlcAddress;
    private String drawIlcLabel;
    // ########提币USDT账户########
    @Value("${draw.usdt.address}")
    private String drawUsdtAddress;
    //    @Value("${draw.usdt.label}")
    private String drawUsdtLabel;
    // ########提币MOBI账户########
    @Value("${draw.mobi.address}")
    private String drawMobiAddress;
    @Value("${draw.mobi.label}")
    private String drawMobiLabel;
    // Xlm
    @Value("${draw.xlm.address}")
    private String drawXlmAddress;
    @Value("${draw.xlm.label}")
    private String drawXlmLabel;
    // Xlb
    @Value("${draw.xlb.address}")
    private String drawXlbAddress;
    @Value("${draw.xlb.label}")
    private String drawXlbLabel;
    // BRAVE
    @Value("${draw.brave.address}")
    private String drawBraveAddress;
    @Value("${draw.brave.label}")
    private String drawBraveLabel;
    // ########提币ONT账户########
    @Value("${draw.ont.address}")
    private String drawOntAddress;
    @Value("${draw.ont.label}")
    private String drawOntLabel;
    @Value("${draw.ong.address}")
    private String drawOngAddress;
    @Value("${draw.ong.label}")
    private String drawOngLabel;

    // ########提币GAT账户########
    @Value("${draw.gat.address}")
    private String drawGatAddress;
    @Value("${draw.gat.label}")
    private String drawGatLabel;

    // ########提币VET账户########
    @Value("${draw.vet.address}")
    private String drawVetAddress;
    @Value("${draw.vet.label}")
    private String drawVetLabel;

    //######提币ETC账户########
    @Value("${draw.etc.address}")
    private String drawEtcAddress;
    @Value("${draw.etc.label}")
    private String drawEtcLabel;
    //######提币ETH账户########
    @Value("${draw.eth.address}")
    private String drawEthAddress;
    @Value("${draw.eth.label}")
    private String drawEthLabel;
    @Value("${draw.eth.address}")
    private String drawPiAddress;
    @Value("${draw.eth.label}")
    private String drawPiLabel;
    // WAN
    @Value("${draw.wan.address}")
    private String drawWanAddress;
    @Value("${draw.wan.label}")
    private String drawWanLabel;
    @Value("${draw.wan.address}")
    private String drawMoacAddress;
    @Value("${draw.wan.label}")
    private String drawMoacLabel;
    // TRUE
    @Value("${draw.true.address}")
    private String drawTrueAddress;
    @Value("${draw.true.label}")
    private String drawTrueLabel;
    // BNB(BSC)
    @Value("${draw.bnbbsc.address}")
    private String drawBnbbscAddress;
    @Value("${draw.bnbbsc.label}")
    private String drawBnbbscLabel;
    // HT(HECO)
    @Value("${draw.htheco.address}")
    private String drawHthecoAddress;
    @Value("${draw.htheco.label}")
    private String drawHthecoLabel;
    // polygon
    @Value("${draw.polygon.address}")
    private String drawPolygonAddress;
    @Value("${draw.polygon.label}")
    private String drawPolygonLabel;
    // tt
    @Value("${draw.tt.address}")
    private String drawTtAddress;
    @Value("${draw.tt.label}")
    private String drawTtLabel;

    //######提币EOS账户########
    @Value("${draw.vaulta.address}")
    private String drawVaultaAddress;
    @Value("${draw.vaulta.label}")
    private String drawVaultaLabel;

    @Value("${draw.eos.address}")
    private String drawEosAddress;
    @Value("${draw.eos.label}")
    private String drawEosLabel;
    //######提币BTO账户########
    @Value("${draw.bto.address}")
    private String drawBtoAddress;
    @Value("${draw.bto.label}")
    private String drawBtoLabel;
    // OCT
    @Value("${draw.oct.address}")
    private String drawOctAddress;
    @Value("${draw.oct.label}")
    private String drawOctLabel;
    
    // Hlp
    @Value("${draw.hlp.address}")
    private String drawHlpAddress;
    @Value("${draw.hlp.label}")
    private String drawHlpLabel;
    // DDAM
    @Value("${draw.ddam.address}")
    private String drawDdamAddress;
    @Value("${draw.ddam.label}")
    private String drawDdamLabel;
    // IOTX
    @Value("${draw.iotx.address}")
    private String drawIotxAddress;
    @Value("${draw.iotx.label}")
    private String drawIotxLabel;
    // OKCHAIN
    @Value("${draw.okchain.address}")
    private String drawOkchainAddress;
    @Value("${draw.okchain.label}")
    private String drawOkchainLabel;

    // ARB
    @Value("${draw.arb.address}")
    private String drawArbAddress;
    @Value("${draw.arb.label}")
    private String drawArbLabel;

    // FTM
    @Value("${draw.ftm.address}")
    private String drawFtmAddress;
    @Value("${draw.ftm.label}")
    private String drawFtmLabel;

    // KLAY
    @Value("${draw.klay.address}")
    private String drawKlayAddress;
    @Value("${draw.klay.label}")
    private String drawKlayLabel;
    // AVAC(C-Chain)
    @Value("${draw.avaxcchain.address}")
    private String drawAvaxCChainAddress;
    @Value("${draw.avaxcchain.label}")
    private String drawAvaxCChainLabel;

    // XDC
    @Value("${draw.xdc.address}")
    private String drawXdcAddress;
    @Value("${draw.xdc.label}")
    private String drawXdcLabel;

    // SOL
    @Value("${draw.sol.address}")
    private String drawSolAddress;
    @Value("${draw.sol.label}")
    private String drawSolLabel;

    // XTZ
    @Value("${draw.xtz.address}")
    private String drawXtzAddress;
    @Value("${draw.xtz.label}")
    private String drawXtzLabel;

    // algo
    @Value("${draw.algo.address}")
    private String drawAlgoAddress;
    @Value("${draw.algo.label}")
    private String drawAlgoLabel;

    // HPB
    @Value("${draw.hpb.address}")
    private String drawHpbAddress;
    @Value("${draw.hpb.label}")
    private String drawHpbLabel;

    // ELA
    @Value("${draw.ela.address}")
    private String drawElaAddress;
    @Value("${draw.ela.label}")
    private String drawElaLabel;
    // ETP
    @Value("${draw.etp.address}")
    private String drawEtpAddress;
    //    @Value("${draw.etp.label}")
    private String drawEtpLabel;
    // NDA
    @Value("${draw.dna.address}")
    private String drawDnaAddress;
    private String drawDnaLabel;
    // NAS
    @Value("${draw.nas.address}")
    private String drawNasAddress;
    @Value("${draw.nas.label}")
    private String drawNasLabel;
    // NAX
    @Value("${draw.nax.address}")
    private String drawNaxAddress;
    @Value("${draw.nax.label}")
    private String drawNaxLabel;
    // Libra
    @Value("${draw.libra.address}")
    private String drawLibraAddress;
    @Value("${draw.libra.label}")
    private String drawLibraLabel;
    // NULS
    @Value("${draw.nuls.address}")
    private String drawNulsAddress;
    @Value("${draw.nuls.label}")
    private String drawNulsLabel;
    // NVT
    @Value("${draw.nvtnerve.address}")
    private String drawNvtnerveAddress;
    @Value("${draw.nvtnerve.label}")
    private String drawNvtnerveLabel;
    // NDAU
    @Value("${draw.ndau.address}")
    private String drawNdauAddress;
    @Value("${draw.ndau.label}")
    private String drawNdauLabel;
    // GPB
    @Value("${draw.gpb.address}")
    private String drawGpbAddress;
    @Value("${draw.gpb.label}")
    private String drawGpbLabel;
    // XQR
    @Value("${draw.xqr.address}")
    private String drawXqrAddress;
    @Value("${draw.xqr.label}")
    private String drawXqrLabel;
    // BNB
    @Value("${draw.bnb.address}")
    private String drawBnbAddress;
    @Value("${draw.bnb.label}")
    private String drawBnbLabel;
    // XMR
    @Value("${draw.xmr.address}")
    private String drawXmrAddress;
    @Value("${draw.xmr.label}")
    private String drawXmrLabel;
    // EVT
    @Value("${draw.evt.address}")
    private String drawEvtAddress;
    @Value("${draw.evt.label}")
    private String drawEvtLabel;
    // ACTN
    @Value("${draw.actn.address}")
    private String drawActnAddress;
    @Value("${draw.actn.label}")
    private String drawActnLabel;
    // VDS
    @Value("${draw.vds.address}")
    private String drawVdsAddress;
    @Value("${draw.vds.label}")
    private String drawVdsLabel;
    // KSSW
    @Value("${draw.kss_w.address}")
    private String drawKss_wAddress;
    @Value("${draw.kss_w.label}")
    private String drawKss_wLabel;
    // KOLIN
    @Value("${draw.kolin.address}")
    private String drawKolinAddress;
    @Value("${draw.kolin.label}")
    private String drawKolinLabel;
    // GM
    @Value("${draw.gm.address}")
    private String drawGmAddress;
    @Value("${draw.gm.label}")
    private String drawGmLabel;
    // TRX
    @Value("${draw.trx.address}")
    private String drawTrxAddress;
    @Value("${draw.trx.label}")
    private String drawTrxLabel;
    // BTT
    @Value("${draw.btt.address}")
    private String drawBttAddress;
    @Value("${draw.btt.label}")
    private String drawBttLabel;
    // USDT(TRON)
    @Value("${draw.usdtron.address}")
    private String drawUsdtronAddress;
    @Value("${draw.usdtron.label}")
    private String drawUsdtronLabel;
    // USDJ
    @Value("${draw.usdj.address}")
    private String drawUsdjAddress;
    @Value("${draw.usdj.label}")
    private String drawUsdjLabel;
    // SWED
    @Value("${draw.swed.address}")
    private String drawSwedAddress;
    @Value("${draw.swed.label}")
    private String drawSwedLabel;
    // JST
    @Value("${draw.jst.address}")
    private String drawJstAddress;
    @Value("${draw.jst.label}")
    private String drawJstLabel;
    // FRUIT
    @Value("${draw.fruit.address}")
    private String drawFruitAddress;
    @Value("${draw.fruit.label}")
    private String drawFruitLabel;
    // MEMO
    @Value("${draw.memo.address}")
    private String drawMemoAddress;
    @Value("${draw.memo.label}")
    private String drawMemoLabel;
    // PRIMO
    @Value("${draw.primo.address}")
    private String drawPrimoAddress;
    @Value("${draw.primo.label}")
    private String drawPrimoLabel;
    // ATG
    @Value("${draw.atg.address}")
    private String drawAtgAddress;
    @Value("${draw.atg.label}")
    private String drawAtgLabel;
    // USDD(TRON)
    @Value("${draw.usddtron.address}")
    private String drawUsddtronAddress;
    @Value("${draw.usddtron.label}")
    private String drawUsddtronLabel;
    // PLZ(TRON)
    @Value("${draw.plztron.address}")
    private String drawPlztronAddress;
    @Value("${draw.plztron.label}")
    private String drawPlztronLabel;
    // BUSD(TRON)
    @Value("${draw.busdtron.address}")
    private String drawBusdtronAddress;
    @Value("${draw.busdtron.label}")
    private String drawBusdtronLabel;
    // SNFUR
    @Value("${draw.snfur.address}")
    private String drawSnfurAddress;
    @Value("${draw.snfur.label}")
    private String drawSnfurLabel;
    // TCX
    @Value("${draw.tcx.address}")
    private String drawTcxAddress;
    @Value("${draw.tcx.label}")
    private String drawTcxLabel;
    // SUN
    @Value("${draw.sun.address}")
    private String drawSunAddress;
    @Value("${draw.sun.label}")
    private String drawSunLabel;
    // UCTT
    @Value("${draw.uctt.address}")
    private String drawUcttAddress;
    @Value("${draw.uctt.label}")
    private String drawUcttLabel;
    // YT
    @Value("${draw.yt.address}")
    private String drawYtAddress;
    @Value("${draw.yt.label}")
    private String drawYtLabel;
    // MIR
    @Value("${draw.mir.address}")
    private String drawMirAddress;
    @Value("${draw.mir.label}")
    private String drawMirLabel;
    // IOST
    @Value("${draw.iost.address}")
    private String drawIostAddress;
    @Value("${draw.iost.label}")
    private String drawIostLabel;
    // PLO
    @Value("${draw.plo.address}")
    private String drawPloAddress;
    @Value("${draw.plo.label}")
    private String drawPloLabel;
    // USDT(EOS)
    @Value("${draw.usdteos.address}")
    private String drawUsdteosAddress;
    @Value("${draw.usdteos.label}")
    private String drawUsdteosLabel;
    // IQ
    @Value("${draw.iq.address}")
    private String drawIqeosAddress;
    @Value("${draw.iq.label}")
    private String drawIqeosLabel;
    // TSC
    @Value("${draw.tsc.address}")
    private String drawTscAddress;
    @Value("${draw.tsc.label}")
    private String drawTscLabel;
    // GooCoin
    @Value("${draw.goocoin.address}")
    private String drawGoocoinAddress;
    @Value("${draw.goocoin.label}")
    private String drawGoocoinLabel;
    // DAPS
    @Value("${draw.daps.address}")
    private String drawDapsAddress;
    @Value("${draw.daps.label}")
    private String drawDapsLabel;
    // PRCY
    @Value("${draw.prcy.address}")
    private String drawPrcyAddress;
    @Value("${draw.prcy.label}")
    private String drawPrcyLabel;
    // XRP
    @Value("${draw.xrp.address}")
    private String drawXrpAddress;
    @Value("${draw.xrp.label}")
    private String drawXrpLabel;
    // PCX
    @Value("${draw.pcx.address}")
    private String drawPcxAddress;
    @Value("${draw.pcx.label}")
    private String drawPcxLabel;
    // CRU
    @Value("${draw.cru.address}")
    private String drawCruAddress;
    @Value("${draw.cru.label}")
    private String drawCruLabel;
    // DBC
    @Value("${draw.dbc.address}")
    private String drawDbcAddress;
    @Value("${draw.dbc.label}")
    private String drawDbcLabel;
    // BXR
    @Value("${draw.bxr.address}")
    private String drawBxrAddress;
    @Value("${draw.bxr.label}")
    private String drawBxrLabel;
    // HVH
    @Value("${draw.hvh.address}")
    private String drawHvhAddress;
    @Value("${draw.hvh.label}")
    private String drawHvhLabel;
    // BLOCX
    @Value("${draw.blocx.address}")
    private String drawBlocxAddress;
    @Value("${draw.blocx.label}")
    private String drawBlocxLabel;
    // TON
    @Value("${draw.ton.address}")
    private String drawTonAddress;
    @Value("${draw.ton.label}")
    private String drawTonLabel;
    // AELF
    @Value("${draw.aelf.address}")
    private String drawAelfAddress;
    @Value("${draw.aelf.label}")
    private String drawAelfLabel;
    // KASPA
    @Value("${draw.kaspa.address}")
    private String drawKaspaAddress;
    @Value("${draw.kaspa.label}")
    private String drawKaspaLabel;
    // APT
    @Value("${draw.apt.address}")
    private String drawAptAddress;
    @Value("${draw.apt.label}")
    private String drawAptLabel;
    // SAFEMONEY
    @Value("${draw.safemoney.address}")
    private String drawSafemoneyAddress;
    @Value("${draw.safemoney.label}")
    private String drawSafemoneyLabel;
    // BOS
    @Value("${draw.bos.address}")
    private String drawBosAddress;
    @Value("${draw.bos.label}")
    private String drawBosLabel;
    // VEX
    @Value("${draw.vex.address}")
    private String drawVexAddress;
    @Value("${draw.vex.label}")
    private String drawVexLabel;
    // YOYO
    @Value("${draw.yoyo.address}")
    private String drawYoyoAddress;
    @Value("${draw.yoyo.label}")
    private String drawYoyoLabel;
    // HODL
    @Value("${draw.hodl.address}")
    private String drawHodlAddress;
    @Value("${draw.hodl.label}")
    private String drawHodlLabel;
    // ONT(ORC)
    @Value("${draw.ontorc.address}")
    private String drawOntorcAddress;
    @Value("${draw.ontorc.label}")
    private String drawOntorcLabel;
    // SGB
    @Value("${draw.sgb.address}")
    private String drawSgbAddress;
    @Value("${draw.sgb.label}")
    private String drawSgbLabel;

    // HARMONY
    @Value("${draw.hrc20.address}")
    private String drawHrc20Address;
    @Value("${draw.hrc20.label}")
    private String drawHrc20Label;
    //  CRO
    @Value("${draw.cro.address}")
    private String drawCroAddress;
    @Value("${draw.cro.label}")
    private String drawCroLabel;
    // AME
    @Value("${draw.ame.address}")
    private String drawAmeAddress;
    @Value("${draw.ame.label}")
    private String drawAmeLabel;
    // ECH
    @Value("${draw.ech.address}")
    private String drawEchAddress;
    @Value("${draw.ech.label}")
    private String drawEchLabel;

    // CUBE
    @Value("${draw.cube.address}")
    private String drawCubeAddress;
    @Value("${draw.cube.label}")
    private String drawCubeLabel;

    // GNOSIS
    @Value("${draw.gnosis.address}")
    private String drawGnosisAddress;
    @Value("${draw.gnosis.label}")
    private String drawGnosisLabel;

    // BRISE
    @Value("${draw.brise.address}")
    private String drawBriseAddress;
    @Value("${draw.brise.label}")
    private String drawBriseLabel;

    // KCC
    @Value("${draw.kcc.address}")
    private String drawKccAddress;
    @Value("${draw.kcc.label}")
    private String drawKccLabel;
    // ETF
    @Value("${draw.etf.address}")
    private String drawEtfAddress;
    @Value("${draw.etf.label}")
    private String drawEtfLabel;
    // ETHW
    @Value("${draw.ethw.address}")
    private String drawEthwAddress;
    @Value("${draw.ethw.label}")
    private String drawEthwLabel;
    // ETHF
    @Value("${draw.ethf.address}")
    private String drawEthfAddress;
    @Value("${draw.ethf.label}")
    private String drawEthfLabel;
    // OPTIMISM
    @Value("${draw.optimism.address}")
    private String drawOptimismAddress;
    @Value("${draw.optimism.label}")
    private String drawOptimismLabel;

    // DRAC
    @Value("${draw.drac.address}")
    private String drawDracAddress;
    @Value("${draw.drac.label}")
    private String drawDracLabel;


    // DC
    @Value("${draw.dc.address}")
    private String drawDcAddress;
    @Value("${draw.dc.label}")
    private String drawDcLabel;

    // MTR
    @Value("${draw.mtr.address}")
    private String drawMtrAddress;
    @Value("${draw.mtr.label}")
    private String drawMtrLabel;

    // FON
    @Value("${draw.fon.address}")
    private String drawFonAddress;
    @Value("${draw.fon.label}")
    private String drawFonLabel;

    // FRZ
    @Value("${draw.frz.address}")
    private String drawFrzAddress;
    @Value("${draw.frz.label}")
    private String drawFrzLabel;
    // GPB(GRC30)
    @Value("${draw.grc.address}")
    private String drawGrcAddress;
    @Value("${draw.grc.label}")
    private String drawGrcLabel;
    // CORE
    @Value("${draw.core.address}")
    private String drawCoreAddress;
    @Value("${draw.core.label}")
    private String drawCoreLabel;

    //BTTC
    @Value("${draw.bttc.address}")
    private String drawBttcAddress;
    @Value("${draw.bttc.label}")
    private String drawBttcLabel;

    // ZkSync
    @Value("${draw.zkSync.address}")
    private String drawZkSyncAddress;
    @Value("${draw.zkSync.label}")
    private String drawZkSyncLabel;

    // FVM
    @Value("${draw.fvm.address}")
    private String drawFvmAddress;
    @Value("${draw.fvm.label}")
    private String drawFvmLabel;

    // CFX
    @Value("${draw.cfx.address}")
    private String drawCfxAddress;
    @Value("${draw.cfx.label}")
    private String drawCfxLabel;

    // BASE
    @Value("${draw.base.address}")
    private String drawBaseAddress;
    @Value("${draw.base.label}")
    private String drawBaseLabel;

    // LINEA
    @Value("${draw.linea.address}")
    private String drawLineaAddress;
    @Value("${draw.linea.label}")
    private String drawLineaLabel;

    // PEGO
    @Value("${draw.pego.address}")
    private String drawPegoAddress;
    @Value("${draw.pego.label}")
    private String drawPegoLabel;

    // OPBNB
    @Value("${draw.opbnb.address}")
    private String drawOpbnbAddress;
    @Value("${draw.opbnb.label}")
    private String drawOpbnbLabel;

    // MANTLE
    @Value("${draw.mantle.address}")
    private String drawMantleAddress;
    @Value("${draw.mantle.label}")
    private String drawMantleLabel;

    //AURORA
    @Value("${draw.aurora.address}")
    private String drawAuroraAddress;
    @Value("${draw.aurora.label}")
    private String drawAuroraLabel;

    //EOS(EVM)
    @Value("${draw.eosevm.address}")
    private String drawEos20Address;
    @Value("${draw.eosevm.label}")
    private String drawEos20Label;

    // OZONE
    @Value("${draw.ozone.address}")
    private String drawOzoneAddress;
    @Value("${draw.ozone.label}")
    private String drawOzoneLabel;

    // ETE
    @Value("${draw.ete.address}")
    private String drawEteAddress;
    @Value("${draw.ete.label}")
    private String drawEteLabel;

    // MEER
    @Value("${draw.meer.address}")
    private String drawMeerAddress;
    @Value("${draw.meer.label}")
    private String drawMeerLabel;

    // PATEX
    @Value("${draw.patex.address}")
    private String drawPatexAddress;
    @Value("${draw.patex.label}")
    private String drawPatexLabel;

    // zkEVM
    @Value("${draw.zkevm.address}")
    private String drawZKEVMAddress;
    @Value("${draw.zkevm.label}")
    private String drawZKEVMLabel;

    // SCROLL
    @Value("${draw.scroll.address}")
    private String drawSCROLLAddress;
    @Value("${draw.scroll.label}")
    private String drawSCROLLLabel;

}
