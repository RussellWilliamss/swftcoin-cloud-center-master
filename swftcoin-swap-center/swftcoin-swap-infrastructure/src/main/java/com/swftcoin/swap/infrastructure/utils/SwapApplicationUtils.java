package com.swftcoin.swap.infrastructure.utils;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
@Data
public class SwapApplicationUtils {


    @Value(value = "${exchange.deposit.drawState.url}")
    private String exchangeDepositDrawStateUrl = "";

    @Value(value = "${exchange.host}")
    private String exchangeHost = "";

    @Value(value = "${exchange.host2}")
    private String exchangeHost2 = "";

    @Value(value = "${exchange.balance.key}")
    private String exchangeBalanceKey = "";

    @Value(value = "${exchange.address.url}")
    private String exchangeAddressUrl;

    @Value(value = "${exchange.accountInfo.url}")
    private String exchangeAccountInfoUrl;


    @Value(value = "${exchange.accountInfo.key}")
    private String exchangeAccountInfoKey;


    @Value(value = "${exchange.balance.url}")
    private String exchangeBalanceUrl;

    @Value(value = "${scatter.limit.amt}")
    private String scatterLimitAmt;

    @Value(value = "${scatter.limit.total.amt}")
    private String scatterLimitToalAmt;

    @Value(value = "${scatter.fee.rate}")
    private String scatterFeeRate;

    @Value(value = "${nft.fee.rate}")
    private String nftFeeRate;

    @Value(value = "${nft.chain.mainCoin}")
    private String nftChainMainCoin;

    @Value(value = "${nft.openInfo}")
    private String nftOpenInfo;

    @Value(value = "${xrp.payload.url.login}")
    private String xrpPayloaLogindUrl;

    @Value(value = "${xrp.payload.url.send}")
    private String xrpPayloaSenddUrl;

    @Value(value = "${xrp.wallet.address}")
    private String xrpWalletAddressUrl;

    @Value(value = "${path.quote}")
    private String pathQuoteUrl;

    @Value(value = "${path.getOwnedAssets}")
    private String pathGetOwnedAssetsUrl;

    @Value(value = "${path.queryNftCollectionsPage}")
    private String pathQueryNftCollectionsPageUrl;

    @Value(value = "${path.queryNftCollections}")
    private String pathQueryNftCollectionsUrl;

    @Value(value = "${path.queryNftPlatformPage}")
    private String pathQueryNftPlatformPageUrl;

    @Value(value = "${path.queryNftPlatform}")
    private String pathQueryNftPlatformUrl;

    @Value(value = "${path.queryNftItemPage}")
    private String pathQueryNftItemPageUrl;

    @Value(value = "${path.queryNftItem}")
    private String pathQueryNftItemUrl;

    @Value(value = "${path.multiQuote}")
    private String pathMultiQuoteUrl;

    @Value(value = "${path.commonSwap}")
    private String pathCommonSwapUrl;


    @Value(value = "${path.swap}")
    private String pathSwapUrl;

    @Value(value = "${path.host}")
    private String pathUrl;

    @Value(value = "${sswap.host}")
    private String sswapUrl = "";

    @Value(value = "${glue.host}")
    private String glueUrl = "";

    @Value(value = "${bridgers2.host}")
    private String bridgers2Url = "";

    @Value(value = "${bridgers3.host}")
    private String bridgers3Url = "";

    @Value(value = "${black.source}")
    private String blackSource = "";

    @Value(value = "${nft.coinDecimal}")
    private String nftCoinDecimal = "";

    @Value(value = "${exchange.rate.pair}")
    private String exchangeRatePair = "";

    @Value(value = "${server.name}")
    private String serverName;

    @Value(value = "${nft.slippage}")
    private String nftSlippage;

    @Value(value = "${bridgers3.support.chain}")
    private String supportChain = "";

    @Value(value = "${nft.openAggr}")
    private Boolean nftOpenAggr;

    @Value(value = "${tronRent.host}")
    private String tronRentrl = "";

    @Value(value = "${nuls.url}")
    private String nulsUrl = "";

    @Value(value = "${dex.common_url}")
    private String dexCommonUrl = "";

    @Value(value = "${xrp.blackList_url}")
    private String xrpBlackListUrl = "";

    @Value(value = "${xrp.api_key}")
    private String xrpApiKey = "";

    @Value(value = "${tronScanTransactionHost}")
    private String tronScanTransactionHost = "";

}
