package com.swftcoin.infrastructure.common;

public class RedisKeyContants {
    public static final String LOGIN_SUCCESS_PREFIX = "login-" ;
    public static final String LOGIN_IP = "ip" ;
    public static final String LOGIN_SESSION = "sessionId" ;
    public static final String LOGIN_SOURCE_TYPE = "sourceType" ;
    public static final String LOGIN_TIME = "lastLoginTime" ;

    public static final String FORGET_LIMIT = "forget_limit_" ;

    /**
     * 兑换时存币波动变化范围百分比
     */
    public static final String EX_DEPOSIT_RANGE = "EX_DEPOSIT_RANGE";
    public static final String BLACK_LIST = "black_list";
    /**
     * 用来决定首页兑换币种的汇率取哪个订单深度
     */
    public static final String DEAL_BATCH_NO = "deal_batch_no";

    /**
     * 行情API的类型，1使用mytoken，2使用自有行情接口
     */
    public static final String MARKET_API_TYPE = "MARKET_API_TYPE";

    /**
     * 行情API的url
     */
    public static final String MARKET_API_URL = "MARKET_API_URL";


//    public static final String BLACK_LIST = "black_list";

    /**
     * 邀请活动的常量
     */
    public static final String INVITE_AMT = "INVITE_AMT";

    /**
     * 邀请活动的常量
     */
    public static final String INVITE_REGIST_AMT = "INVITE_REGIST_AMT";
    /**
     * 邀请活动的常量
     */
    public static final String INVITE_COMPLETE_AMT = "INVITE_COMPLETE_AMT";

    /**
     * 允许的币种：包括充提、账户内转账
     */
    public static final String ALLOW_COINS = "ALLOW_COINS";

    /**
     * 可兑换的币种数量 最小和最大范围
     */
    public static final String COIN_RANGE = "coinRange";

    public static final String COIN_RANGE_MAX_LIMIT = "maxLimit";

    /**
     * 大币之间兑换的最大范围限制,兑换范围单位为BTC，field EOS value
     */
    public static final String MAIN_COIN_BTC_RANGE = "MAIN_COIN_BTC_RANGE";
    public static final String MAIN_COIN_USDT_RANGE = "MAIN_COIN_USDT_RANGE";
    public static final String NO_USE_MAIN_COIN_USDT_RANGE = "NO_USE_MAIN_COIN_USDT_RANGE";

    public static final String USER_ASSETTS_LOCK_FORMAT = "user_balance_%s_%s";

    /**
     * redis中用户可用金额
     */
    public static final String USER_ASSETTS_AVAIL_FORMAT = "%s_%s_AVAIL_AMT";//userno_SWFTC_AVAIL_AMT

    /**
     * redis中用户冻结金额
     */
    public static final String USER_ASSETTS_FREEZE_FORMAT = "%s_%s_FREEZE_AMT";//userno_SWFTC_FREEZE_AMT

    public static final String WARN_EMAIL_PRIFEX = "WARN_EMAIL_";

    /**
     * 红包相关
     */
    public static final String KEY_PACKET = "PACKET"; // 红包id前缀
    public static final String KEY_PACKET_TIMES = "PACKET_TIMES"; // 红包id访问次数前缀
    public static final String KEY_AVAIL = "AVAIL"; // 用户可用数量前缀
    public static final String KEY_RANDOM = "RANDOM";
    public static final String KEY_ERROR_PACKET = "ERROR_PACKET";

    /**
     * 区块浏览器
     */
    public static final String BLOCK_EXPLORER = "BLOCK_EXPLORER";
    /**
     *  兑换发币、兑换退币、提币拦截
     */
    public static final String INTERCEPT_IP = "INTERCEPT_IP"; // IP拦截
    public static final String INTERCEPT_EQUIPMENT = "INTERCEPT_EQUIPMENT"; // 设备号拦截
    /**
     * 短账号,hset
     */
    public static final String SHORT_ACCT = "SHORT_ACCT"; // 设备号拦截
    /**
     * 理财币种
     */
    public static final String TENDER_COINCODE = "TENDER_COINCODE"; // 理财币种
    public static final String TENDER_CUR_AMT = "TENDER_CUR_AMT"; // 理财当前已经投标数量,防并发
    public static final String TENDER_DISPLAY = "TENDER_DISPLAY"; // 理财图标显示
    public static final String INVITE_KEY_AUDIT = "inviteKeyAudit";

    public static final String TENDER_LINKURL = "TENDER_LINKURL"; // 理财跳转链接
    public static final String TENDER_DISPLAY_AUDIT = "TENDER_DISPLAY_AUDIT"; // IOS上谷歌商店专门使用

    public static final String IS_SERVICE_UPGRADE = "IS_SERVICE_UPGRADE"; // 服务是否正在维护升级中

    public static final String ORDER_ROUND_RATE_COUNT = "ORDER_ROUNT_RATE_COUNT"; // 交易记录显示兑回涨跌幅的数量
    // 加锁
    public static final String LOCK_PREX = "LOCK_"; // 交易记录显示兑回涨跌幅的数量

    public static final String LOSS_WARNING_PERCENT = "LOSS_WARNING_PERCENT"; // 兑换损失预警百分比，超过该阈值，停止兑换
    public static final String COINS_VOLUME = "COINS_VOLUME"; //币种24小时交易额
    public static final String CAPTCHA_PRE = "CAPTCHA_"; //币种24小时交易额
    public static final String NEED_HIGHER_CHECK = "NEED_HIGHER_CHECK_";//需要高级验证（当发红包或支付超额后）
    public static final String BLACK_EMAIL_LIST = "black_email_list";
    public static final String BLACK_EMAIL_DOMAIN_PREFIX = "black_email_";
    public static final String LAST_REDPACKET_PAY_CODE_INPUT = "LAST_REDPACKET_PAY_CODE_INPUT_";
    public static final String DENY_PACKET_USER = "DENY_PACKET_USER_";
    public static final String VISIT_PACKET = "VISIT_PACKET_";
    public static final String VISIT_PACKET_TIMES = "VISIT_PACKET_TIMES";
    public static final String DENY_PACKET_SECONDS = "DENY_PACKET_SECONDS";
    public static final String VISIT_PACKET_SECONDS = "VISIT_PACKET_SECONDS";
    public static final String MIST_TRACK_AML_COIN = "MIST_TRACK_AML_COIN";
    public static final String MIST_TRACK_AML_INTERCEPTION_SCORE = "MIST_TRACK_AML_INTERCEPTION_SCORE";
    /**
     * 用户每天支付限额
     */
    public static String USER_PAY_DAILY_AMT  = "USER_PAY_DAILY_AMT_";
    // 邮件订阅
    public static String EMAIL_WEBSITE_SUB  = "EMAIL_WEBSITE_SUB";
    // 邮件商务
    public static String EMAIL_WEBSITE_BUSINESS  = "EMAIL_WEBSITE_BUSINESS";

    // 处理交易所兑换失败的订单，当天已使用额度RMB
    public static final String  IGNORE_FAIL_DAILY_CURRENT_AMT = "IGNORE_FAIL_DAILY_CURRENT_AMT";
    /**
     * 转USDT所需矿工费
     */
    public static final String USDT_GAS_FEE = "USDT_GAS_FEE";
    public static final String USDT_LEFT_GAS_FEE = "USDT_LEFT_GAS_FEE";
    public static final String GAS_TX_PRE = "GAS_TX_";
    /**
     * ******************聚合交易Begin******************
     */
    public static final String MATCH_EX = "MATCH_EX";
    public static final String LATEST_TRADE_PAIR = "LATEST_TRADE_PAIR";  // ETH/BTC,
    public static final String LATEST_TRADE_PRICE = "LATEST_TRADE_PRICE";  // ETH/BTC,
    public static final String TRADE_CODE = "TRADE_CODE";  // BTC,ETH,USDT(ERC20)
    public static final String TRADE_CODE_BITREE = "TRADE_CODE_BITREE";  // Bitree交易区
    public static final String TRADE_AREA = "TRADE_AREA_";  // 交易区
//    public static final String TRADE_PAIR = "TRADE_PAIR_";  // ETH/BTC,EOS/BTC
    public static final String TRADE_ALL_COIN = "TRADE_ALL_COIN";  // 交易所有已上币
    public static final String DEPTH = "DEPTH";  // 1,2,3,4,5,6
    public static final String MARKET_SOURCE = "MARKET_SOURCE";  // huobi,okex,binance
    public static final String MARKET_SHOW_NUM = "MARKET_SHOW_NUM";  // 显示数量
    public static final String MARKET_ALL_NUM = "MARKET_ALL_NUM";  // 总共拉取数量
    public static final String PRICE_LIMIT_RATE = "PRICE_LIMIT_RATE";  // 价格限制
    // 交易对信息，精度数量等信息
    public static final String MATCH_PAIR = "MATCH_PAIR";
    // 交易系统交互
    public static final String market = "market_";
    // SWFT的市场 - 买单
    public static final String swft_bids_market = "swft_bids_market_";  // swft平台交易-买单
    // SWFT的市场 - 卖单
    public static final String swft_asks_market = "swft_asks_market_";  // swft平台交易-卖单
    // 聚合的市场
    public static final String collect_market = "collect_market_";  // 聚合交易
    // 锁定的交易
    public static final String trade_lock_order = "trade_lock_order";  // 交易锁定的订单
    // 交易失败的订单次数
    public static final String trade_fail_order = "trade_fail_order";  // 交易失败的订单次数
    // 真正锁定的交易
    public static final String trade_real_lock_order = "trade_real_lock_order";  // 真正锁定的交易
    // 交易允许成交比率
    public static final String market_allow_rate = "market_allow_rate";
    // 交易允许成交金额
    public static final String trade_allow_rmb = "trade_allow_rmb";
    /**
     * 团购
     */
    public static final String purchase_run = "purchase_run";
    // PLO主账户
    public static final String PLOUTOZ_API_SWFT_ACCOUNT = "PLOUTOZ_API_SWFT_ACCOUNT";
    /**
     * redis中用户可用金额
     */
    public static final String USER_ASSETTS_AVAIL = "AVAIL_AMT";
    /**
     * ******************聚合交易End******************
     */
    /**
     * ******************团购Begin******************
     */
    public static final String purchase_left_limit = "purchase_left_limit";  // 剩余额度
    /**
     * ******************团购End******************
     */
    public static final String  LIMIT_ORDER_PUSH_TOTAL_AMT_PRE = "LIMIT_ORDER_PUSH_TOTAL_AMT_PRE";
    public static final String LIMIT_ORDER_PUSH_LIMIT_RMB_AMT = "LIMIT_ORDER_PUSH_LIMIT_RMB_AMT";
    /**
     * 初始化密码前缀
     */
    public static final String INIT_PWD_PRE = "INIT_PWD_";

    /**
     * 同一账号接收不同币种收款或内部转账超过次数
     */
    public static final String SAME_ALLCOINDE_PAY_LIMIT = "SAME_ALLCOINDE_PAY_LIMIT";

    /**
     * 同一账号接收同一币种收款或内部转账超过次数
     */
    public static final String SAME_PAY_LIMIT = "SAME_PAY_LIMIT";

    public static final String SAME_REDPACKET_LIMIT = "SAME_REDPACKET_LIMIT";

    public static final String REGIEST_TIME = "REGIEST_TIME";
    /**
     * 渠道中心化兑换扣款频繁校验
     */
    public static final String DEDUCT_FREQUENT_PRE = "DEDUCT_FREQUENT_";

    //每日限制提币金额折合U
    public static final String KYC_DRAW_DAILY_LIMIT_USDT = "KYC_DRAW_DAILY_LIMIT_USDT";
    
    // 网站交易数据
    public static final String WEBSITE_TRADE_INFO = "WEBSITE_TRADE_INFO";
    
    // 网站最佳交易对
    public static final String WEBSITE_MOST_PAIR = "WEBSITE_MOST_PAIR";
    // 网站数据
    public static final String WEBSITE_DATA = "WEBSITE_DATA";
    // 线包强制显示
    public static final String WALLET_FORCE_SHOW = "WALLET_FORCE_SHOW";
    // 验证码的数量
    public static final String CAPTURE_COUNT = "CAPTURE_COUNT";
    /**
     *  行情的配置
     */
    public static final String MARKET_CONFIG = "MARKET_CONFIG";
    // k线返回给前端的数据
    public static final String KLINE_SIZE = "KLINE_SIZE";
    // 最新成交记录返回给前端的数据量
    public static final String TRADE_SIZE = "TRADE_SIZE";
    // 
    public static final String REDUCE_NUM = "REDUCE_NUM";
    /**
     *  k线数据
     */
    public static final String MARKET_HIS_KLINE = "MARKET_HIS_KLINE";
    // 最新成交
    public static final String MARKET_HIS_TRADE = "MARKET_HIS_TRADE";
    // 最近交易详情
    public static final String MARKET_HIS_DETAIL = "MARKET_HIS_DETAIL";
    /**
     * 币种介绍
     */
    public static final String MARKET_INTRODUCE_CN = "MARKET_INTRODUCE_CN"; // 中文
    public static final String MARKET_INTRODUCE_EN = "MARKET_INTRODUCE_EN"; // 英文

    // 红包黑名单
    public static final String REDPACKET_BLACK_LIST = "redpacket_black_list";
    public static final String REDPACKET_SEND_SECONDS = "REDPACKET_SEND_SECONDS";
    
    /**
     * OTC伙伴id
     */
    public static final String OTC_TOKENPANDA_ID = "OTC_TOKENPANDA_ID";
    public static final String OTC_TOKENPANDA_URL = "OTC_TOKENPANDA_URL";
    public static final String OTC_TOKENPANDA_USERNO = "OTC_TOKENPANDA_USERNO";
    public static final String OTC_TOKENPANDA_WHITEIP = "OTC_TOKENPANDA_WHITEIP";
    public static final String OTC_IS_SHOW = "OTC_IS_SHOW";
    public static final String OTC_IS_AUTH = "OTC_IS_AUTH";
    // 挖矿
    public static final String MINER_IS_SHOW = "MINER_IS_SHOW";
    // 质押
    public static final String COIN_STAKING_IS_SHOW = "COIN_STAKING_IS_SHOW";
    /**
     * 内部转账
     */
    public static final String INNER_TRANSFER_FEE_RATE = "INNER_TRANSFER_FEE_RATE";
    public static final String INNER_TRANSFER_WHITE_LIST_FROM = "INNER_TRANSFER_WHITE_LIST_FROM";
    public static final String INNER_TRANSFER_WHITE_LIST_TO = "INNER_TRANSFER_WHITE_LIST_TO";
    
    /**
     * 快捷买币
     */
//    public static final String OTC_QUICK_COINS_BUY = "OTC_QUICK_COINS_BUY";
//    public static final String OTC_QUICK_COINS_SELL = "OTC_QUICK_COINS_SELL";
    // 币种精度
//    public static final String OTC_QUICK_COINS_PRECISION = "OTC_QUICK_COINS_PRECISION";
    // 订单总时间
    public static final String OTC_QUICK_ORDER_SECONDS = "OTC_QUICK_ORDER_SECONDS";
    public static final String OTC_QUICK_CANCEL_TIMES = "OTC_QUICK_CANCEL_TIMES";
    public static final String OTC_QUICK_WHITE_LIST = "OTC_QUICK_WHITE_LIST";
    public static final String OTC_QUICK_TRADE_RATE = "OTC_QUICK_TRADE_RATE";
    /**
     * 币种列表
     */
    public static final String DB_COIN_LIST = "DB_COIN_LIST";
    
    /**
     * 兑换限制的币种
     */
    public static final String EX_LIMIT_AMT_COINS = "EX_LIMIT_AMT_COINS";
    // 提币限额的币种
    public static final String DRAW_LIMIT_AMT_COINS = "DRAW_LIMIT_AMT_COINS";

    // 兑换特殊手续费
    public static final String TRADE_USER_FEE_LIST = "TRADE_USER_FEE_LIST";
    // 用户OTC当天交易额度限制
    public static final String OTC_QUICK_USER_AMT_LIMIT = "OTC_QUICK_USER_AMT_LIMIT";
    // 承兑商OTC当天交易额度限制
    public static final String OTC_QUICK_PROMISE_AMT_LIMIT = "OTC_QUICK_PROMISE_AMT_LIMIT";
    // 币种更新版本
    public static final String COIN_UPDATE_VERSION = "coin_update_version";
    
    // 提币校验
    public static final String TIBI_USER_REGIST_SECONDS = "TIBI_USER_REGIST_SECONDS";
    public static final String TIBI_USER_REGIST_RMB = "TIBI_USER_REGIST_RMB";
    
    // 聚合交易单人当天额度上限
    public static final String MARKET_TRADE_PER_DAILY_AMT = "MARKET_TRADE_PER_DAILY_AMT";
    public static final String MARKET_TRADE_PER_SINGLE_AMT = "MARKET_TRADE_PER_SINGLE_AMT";
    public static final String MARKET_TRADE_WHITE_LIST = "MARKET_TRADE_WHITE_LIST"; // 聚合交易限额白名单
    public static final String MARKET_TRADE_ORDER_ENABLE = "MARKET_TRADE_ORDER_ENABLE";
    public static final String MARKET_TRADE_CANCEL_ENABLE = "MARKET_TRADE_CANCEL_ENABLE";
    public static final String MARKET_TRADE_USDT_TYPE = "MARKET_TRADE_USDT_TYPE";
    // 币种涨跌
    public static final String priceChangePercent = "priceChangePercent";
    /**
     * 发币链上拦截
     */
    public static final String CHAIN_SEND_INTERCEPT_ADDR = "CHAIN_SEND_INTERCEPT_ADDR";
    public static final String CHAIN_SEND_INTERCEPT_IP = "CHAIN_SEND_INTERCEPT_IP";
    public static final String CHAIN_SEND_INTERCEPT_EQUIP = "CHAIN_SEND_INTERCEPT_EQUIP";
    
    /**
     * OTC接入h5
     */
    public static final String OTC_MERCHANT_VERTIFY_SECONDS = "OTC_MERCHANT_VERTIFY_SECONDS";   // 认证有效秒数
    public static final String OTC_MERCHANT_ID = "OTC_MERCHANT_ID"; // 商户id
    
    /**
     * 禁止国家访问
     */
    public static final String DENY_COUNTRY_CODE = "DENY_COUNTRY_CODE";
    public static final String WHITE_COUNTRY_IP = "WHITE_COUNTRY_IP";
    public static final String WHITE_COUNTRY_USERS = "WHITE_COUNTRY_USERS";
    
    /**
     * 高级兑换、KYC实名状态是否开启
     */
    public static final String KYC_ADVANCE = "KYC_ADVANCE";
    public static final String KYC_WITHDRAW = "KYC_WITHDRAW";
    public static final String KYC_CHARGE = "KYC_CHARGE";

    /**
     * 充币禁止的国家
     */
    public static final String CB_DENY_COUNTRY_CODE = "CB_DENY_COUNTRY_CODE";
    
    /**
     * 临时通过KYC
     */
    public static final String TEMP_ACCESS_KYC = "TEMP_ACCESS_KYC";
    public static final String TEMP_KYC_SECONDS = "TEMP_KYC_SECONDS"; // 通过的时间
    /**
     * 临时通过KYC的账号列表
     */
    public static final String TEMP_ACCESS_KYC_LIST = "TEMP_ACCESS_KYC_LIST";
    /**
     * 跳转路径
     */
    public static final String GROUP_URL_JUMP = "GROUP_URL_JUMP";
    /**
     * 第三方查看订单
     */
    public static final String THIRD_PART_BIND_ORDER = "THIRD_PART_BIND_ORDER";
    
    /**
     * 兑换比较接受的数量
     */
    public static final String EX_COMPARE_RECE_AMT = "EX_COMPARE_RECE_AMT";
    public static final String EX_COMPARE_RECE_PERCENT = "EX_COMPARE_RECE_PERCENT";
    /**
     * 兑换重复
     */
    public static final String SWAP_REPEAT = "SWAP_REPEAT";
    /**
     * 简单兑换失败是否拦截
     */
    public static final String SIMPLE_FAIL_INTERCEPT = "SIMPLE_FAIL_INTERCEPT";
    /**
     * 第三方KYC的额度
     */
//    public static final String THIRD_KYC_AMT_BTC = "THIRD_KYC_AMT_BTC";
    public static final String THIRD_KYC_AMT_USDT = "THIRD_KYC_AMT_USDT";
    public static final String THIRD_KYC_URL = "THIRD_KYC_URL";
    public static final String THIRD_KYC_ENABLE = "THIRD_KYC_ENABLE";
    public static final String THIRD_KYC_RISK_IP = "THIRD_KYC_RISK_IP";
    public static final String THIRD_KYC_RISK_EQUIP_NO = "THIRD_KYC_RISK_EQUIP_NO";
    public static final String THIRD_KYC_AMT_USDT_Ellipal = "THIRD_KYC_AMT_USDT_Ellipal";
    public static final String THIRD_KYC_AMT_USDT_Ellipal2 = "THIRD_KYC_AMT_USDT_Ellipal2";

    /**
     * 汇率降低的百分比
     */
    public static final String REDUCE_INSTANT_RATE = "REDUCE_INSTANT_RATE";
    /**
     * 基本户过多自动转到交易所
     */
    public static final String COIN_LEFT_AMT = "COIN_LEFT_AMT_";
    public static final String COIN_LEFT_SEND_AMT = "COIN_LEFT_SEND_AMT_";
    
    /**
     * 复用地址走交易所的币种
     */
    public static final String PLATFORM_EX_COINS = "PLATFORM_EX_COINS";
    public static final String PLATFORM_EX_NAMES = "PLATFORM_EX_NAMES";   // 交易所模式
    public static final String PLATFORM_CONTRACT_ENABLE = "PLATFORM_CONTRACT_ENABLE"; //是否启用合约模式

    public static final String PLATFORM_MULTI_CONTRACT_ENABLE = "PLATFORM_MULTI_CONTRACT_ENABLE"; //是否启用多合约模式
    public static final String PLATFORM_SUB_CEX_ENABLE = "PLATFORM_SUB_CEX_ENABLE"; //是否启用子账户复用模式
    public static final String PLATFORM_SUB_CEX_COINS = "PLATFORM_SUB_CEX_COINS"; //账户复用模式支持的币种

    public static final String PLATFORM_EX_COINS_CONFIRM = "PLATFORM_EX_COINS_CONFIRM";
    public static final String PLATFORM_EX_ENABLE = "PLATFORM_EX_ENABLE";
    public static final String PLATFORM_CONTRACT_COINS = "PLATFORM_CONTRACT_COINS";

    public static final String PLATFORM_CONTRACT_CHAIN = "PLATFORM_CONTRACT_CHAIN";

    public static final String PLATFORM_PLAN3_SOURCE = "PLATFORM_PLAN3_SOURCE";   // 支持方案 3 的项目方
    public static final String PLATFORM_CONTRACT_NUM_CHAIN = "PLATFORM_CONTRACT_NUM_CHAIN";  // 数字渠道支持的链
    public static final String PLATFORM_CONTRACT_NOT_SOURCE = "PLATFORM_CONTRACT_NOT_SOURCE";  // 合约模式禁用的渠道
    public static final String PLATFORM_CONTRACT_NOT_MAINCOIN_SOURCE = "PLATFORM_CONTRACT_NOT_MAINCOIN_SOURCE";  // 合约模式禁用主币的渠道
    public static final String PLATFORM_CONTRACT_SOURCE = "PLATFORM_CONTRACT_SOURCE";  // 合约模式禁用主币的渠道
    public static final String PLATFORM_MULTI_CONTRACT_SOURCE = "PLATFORM_MULTI_CONTRACT_SOURCE";  // 合约模式禁用主币的渠道
    public static final String PLATFORM_MULTI_CONTRACT_CHAIN = "PLATFORM_MULTI_CONTRACT_CHAIN";  // 合约模式禁用主币的渠道
    public static final String PLATFORM_MULTI_CONTRACT_NOT_SOURCE = "PLATFORM_MULTI_CONTRACT_NOT_SOURCE";  // 合约模式禁用主币的渠道

    public static final String PLATFORM_MULTI_EX_NAMES = "PLATFORM_MULTI_EX_NAMES";   // 多交易所模式
    public static final String PLATFORM_MULTI_EX_COINS = "PLATFORM_MULTI_EX_COINS";   // 多交易所币种
    public static final String PLATFORM_NON_REUSE_EX_NAMES = "PLATFORM_NON_REUSE_EX_NAMES";   // 复用地址只使用一次的交易所

    public static final String PLATFORM_MULTI_DEX_NAMES = "PLATFORM_MULTI_DEX_NAMES";   // dex模式
    public static final String PLATFORM_MULTI_DEX_COINS = "PLATFORM_MULTI_DEX_COINS";   // dex模式币种


    // 监控状态
    public static final String EX_MONITOR_STATUS = "EX_MONITOR_STATUS";
    //  redis更新的币种
    public static final String REDIS_UPDATE_CODES = "REDIS_UPDATE_CODES";
    /**
     * ETH扫块次数
     */
    public static final String ETH_SCAN_FAIL_TIMES = "ETH_SCAN_FAIL_TIMES";
    public static final String BNBBSC_SCAN_FAIL_TIMES = "BNBBSC_SCAN_FAIL_TIMES";
    public static final String HTHECO_SCAN_FAIL_TIMES = "HTHECO_SCAN_FAIL_TIMES";
    public static final String POLYGON_SCAN_FAIL_TIMES = "POLYGON_SCAN_FAIL_TIMES";
    public static final String OKT_SCAN_FAIL_TIMES = "OKT_SCAN_FAIL_TIMES";
    public static final String TT_SCAN_FAIL_TIMES = "TT_SCAN_FAIL_TIMES";
    public static final String ARB_SCAN_FAIL_TIMES = "ARB_SCAN_FAIL_TIMES";
    public static final String AVAXC_SCAN_FAIL_TIMES = "AVAXC_SCAN_FAIL_TIMES";
    public static final String XDC_SCAN_FAIL_TIMES = "XDC_SCAN_FAIL_TIMES";
    public static final String FTM_SCAN_FAIL_TIMES = "FTM_SCAN_FAIL_TIMES";
    public static final String KLAY_SCAN_FAIL_TIMES = "KLAY_SCAN_FAIL_TIMES";

    /**
     * CMC映射ID
     */
    public static final String CMC_MAP_ID = "CMC_MAP_ID";
    
    public static final String MY_TRADE_EAMIL = "MY_TRADE_EAMIL";
    /**
     * 币种清单
     */
    public static final String COIN_CODES_LIST = "COIN_CODES_LIST";
    public static final String COIN_TOKEN_CONTRACT_LIST = "COIN_TOKEN_CONTRACT_LIST";
    public static final String ALL_CODE = "ALL_CODE";
    public static final String REDIS_CODE = "REDIS_CODE";
    public static final String ONLINE_CODE = "ONLINE_CODE";
    public static final String TOKEN_ = "TOKEN_";
    public static final String TOKEN_ALL_EVM = "TOKEN_ALL_EVM";
    public static final String ALLOW_CHARGE = "allow_charge";
    public static final String ALLOW_WITHDRAW = "allow_withdraw";
    public static final String ALLOW_TRANSFER = "allow_transfer";
    public static final String COIN_REVERT = "coin_revert";
    public static final String TOKEN_ALL_MEMO = "TOKEN_ALL_MEMO";
    // 统计计数
    public static final String ACCESS_COUNT_ = "ACCESS_COUNT_";
    // 挖矿
    public static final String MINER_ACCT_ = "MINER_ACCT_";
    
    // 区块延迟数
    public static final String DELAY_COUNT = "_DELAY_COUNT";
    // 扫描的地址
    public static final String PCX_SCAN_ACCOUNT = "PCX_SCAN_ACCOUNT";

    // 链上拦截地址
    public static final String INTERCEPT_ACCT = "INTERCEPT_ACCT";
    
    public static final String DEPOSIT_COIN_FEE_RATE_ = "DEPOSIT_COIN_FEE_RATE_";
    // 初始化配置
    public static final String INIT_CONFIG = "INIT_CONFIG";
    public static final String INIT_CONFIG_TIME = "INIT_CONFIG_TIME";
    
    public static final String EX_SAME_COIN_ = "EX_SAME_COIN_";
    
    // dex兑换币种
    public static final String arbitrage_support_coins = "arbitrage_support_coins";

    // uniswap 单独配置的币种
    public static final String arbitrage_support_coins_uniswap = "arbitrage_support_coins_uniswap";

    // 持仓
    public static final String FINANCE_HOLD_MIN_AMT_= "FINANCE_HOLD_MIN_AMT_";
    public static final String FINANCE_LOCK_MIN_AMT_ = "FINANCE_LOCK_MIN_AMT_";
    public static final String MINER_ACCT_WPYC = "MINER_ACCT_WPYC";
    // 利息解锁
    public static final String INTEREST_UNLOCK_STATUS = "INTEREST_UNLOCK_STATUS";

    //WPYC活动结束时间
    public static final String KYC_ACTIVITY_WPYC_END_DATE = "KYC_ACTIVITY_WPYC_END_DATE";
    //WPYC新用户奖励
    public static final String KYC_ACTIVITY_WPYC_SEND_AMT ="KYC_ACTIVITY_WPYC_SEND_AMT";
    
    // 提币
    public static final String TIBI_EX_NAMES = "TIBI_EX_NAMES";
    public static final String TIBI_EX_COINS = "TIBI_EX_COINS_";
    
    public static final String TIBI_EX_COINS_swft = "TIBI_EX_COINS_swft";
    // 理财
    public static final String SWFT_ACCOUNT_LICAI = "SWFT_ACCOUNT_LICAI";
    // 交易所充币币种
    public static final String CB_EX_COINS = "CB_EX_COINS";
    public static final String CB_EX_NAME = "CB_EX_NAME";
    // 扫描的地址
    public static final String SCAN_CHAIN_ADDR = "SCAN_CHAIN_ADDR";
    public static final String SSWAP_SCAN_CHAIN_ADDR = "SSWAP_SCAN_CHAIN_ADDR";
    public static final String AGGREGATOR_SCAN_CHAIN_ADDR = "AGGREGATOR_SCAN_CHAIN_ADDR";
    
    // 交易所地址充值扫描的时间
    public static final String EX_ADDRESS_CHARGE_TIME = "EX_ADDRESS_CHARGE_TIME";
    public static final String EX_ADDRESS_DEPOSIT_TIME = "EX_ADDRESS_DEPOSIT_TIME";

    public static final String CONFIRM_SECONDS_SWAP = "CONFIRM_SECONDS_SWAP";
    public static final String CONFIRM_SECONDS_DRAW = "CONFIRM_SECONDS_DRAW";
    
    // 燃烧币
    public static final String BURN_COIN_RATE = "BURN_COIN_RATE_";

    // 推送加redis-key校验
    public static final String WAIT_EXCHANGE_RETURN_FLAG = "wait_exchange_return_flag_";
    // 币种实时余额
    public static final String BALANCE ="Balance";
    // 币种实时余额
    public static final String WHITE_LIST_IP ="WHITE_LIST_IP";

    public static final String ALLOW_COINS_TRANSFER = "ALLOW_COINS_TRANSFER";

    public static final String STRATEGY_CONFIG_MORNING = "STRATEGY_CONFIG_MORNING";
    public static final String STRATEGY_CONFIG_EVENING = "STRATEGY_CONFIG_EVENING";

    // 分布式锁
    public static final String REDIS_LOCK_TRADE_CREATE = "lock:swftcoin_system_center_trade_create:";
    public static final String REDIS_LOCK_TRADE_CANCEL = "lock:swftcoin_system_center_trade_cancel:";

    public static final String REDIS_LOCK_TRONIFY_WITHDRAW = "lock:swftcoin_swap_center_tronify_withdraw:";
    public static final String REDIS_LOCK_TRONIFY_UPLOADHASH = "lock:swftcoin_swap_center_tronify_uploadHash:";

    public static final String REDIS_LOCK_TRONIFY_ADDTRONRENTRECORD = "lock:swftcoin_swap_center_tronify_addTronRentRecord:";

    public static final String REDIS_LOCK_FORGETPASS_USER = "lock-forgetPwd-user:";
    // 理财下单
    public static final String REDIS_LOCK_FINANCE_CREATE = "lock:swftcoin_system_center_finance_create:";

    //CUBE兑换额度
    public static final String EXCHANGE_LIMIT = "_EXCHANGE_LIMIT";

    //汇率定制渠道
    public static final String SPECIAL_INSTANT_RATE_SOURCE = "SPECIAL_INSTANT_RATE_SOURCE";
    //渠道汇率定制值
    public static final String SPECIAL_SOURCE_INSTANT_RATE = "SPECIAL_SOURCE_INSTANT_RATE";

    public static final String DEDUCT_ACCOUNT_COIN = "DEDUCT_ACCOUNT_COIN_";
    //binance 推送黑名单使用appid
    public static final String BINANCE_SYNC_APPID = "BINANCE_SYNC_APPID";
    public static final String BINANCE_SYNC_APPSECRET = "BINANCE_SYNC_APPSECRET";

    // 充币开关
    public static final String CB_CLOSE_WHITE_USERS = "CB_CLOSE_WHITE_USERS";
    public static final String CB_CLOSE_WHITE_COINS = "CB_CLOSE_WHITE_COINS";
    public static final String CB_BUTTON_SHOW = "CB_BUTTON_SHOW";

}
