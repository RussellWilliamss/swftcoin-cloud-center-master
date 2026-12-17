package com.swftcoin.infrastructure.common;

import java.util.*;

public class Constants {

    /**
     * 请求类型
     */
    public static final String HTTP_TYPE_JSON = "application/json";
    /**
     * 邀请活动的常量
     */
    public static final String INVITE_AMT = "INVITE_AMT";
    public static final String FLAG_SAME = "SAME";
    // 广告点击率
    public static final String AD_CLICK_RATE = "AD_CLICK_RATE";

    public static final String GET = "GET";

    public static final String POST = "POST";
    /**
     * 详情状态
     */
    public static final String DETAIL_STATE_wait_deposit_send = "wait_deposit_send";
    // add by 郑明亮 2018年1月25日14:06:04 新增客户端(IOS)显示的订单状态
    public static final String TRADE_STATE_WAIT_DEPOSITS = "wait_deposits";// 待存币
    public static final String TRADE_STATE_WAIT_FEE = "wait_fee";// 待存手续费
    public static final String TRADE_STATE_WAIT_REFUND = "wait_refund";// 待退币
    public static final String TRADE_STATE_REFUND_COMPLETE = "refund_complete";// 退币完成
    public static final String WAIT_REPAYMENT = "wait_repayment";// 等待还款

    public static final String DETAIL_STATE_wait_channel_deduct = "wait_channel_deduct";


    /**
     * 邀请活动的常量
     */
    public static final String INVITE_REGIST_AMT = "INVITE_REGIST_AMT";
    public static final String SOURCE_FLAG_SWFTCOIN = "swftcoin";
    public static final String SOURCE_FLAG_SWFTAD = "swft-ad";

    public static final String verifyTime = "verifyTime"; // 用户流水校验时间
    public static final String GT_HOST_URL = "http://sdk.open.api.igexin.com/apiex.htm";
    /**
     * 您订单号{1}，支付金额为{2}的订单，收付款双方未达成一致，资金已冻结，请及时联系客服处理。
     */
    public static final int SMS_PAY_CONFLICT_TENCENT = 301931;
    public static final int SMS_REQUEST_CANCEL_TENCENT = 297092;
    public static final int SMS_REQUEST_PAY_TENCENT = 297084;
    // 已交换未发币
    public static final String ORDER_STATE_SEND = "wait_send";
    // 提币最大限额
    public static final String DRAW_LIMIT_MAX = "DRAW_LIMIT_MAX";
    public static final String COIN_CODE_DYNMT = "DYNMT";
    public static final String COIN_CODE_USDH = "USDH";
    public static final String DETAIL_STATE_wait_exchange_push = "wait_exchange_push";
    public static final String CLEAR_WAREHOURSE_FAIL = "clear_warehouse_fail";// 强制平仓失败
    public static final String CLEAR_WAREHOURSE_SUCCESS = "clear_warehouse_success";// 强制平仓成功

    public static final String CLEAR_WAREHOUSE_ING = "clear_warehouse_ing";// 平仓中


    /**
     * 您订单号{1}，付款金额为{2} 的订单，对方已撤销交易，您的资金将于{3}小时后退回至您的账户。
     */
    public static final int SMS_CONFIRM_CANCLE_TENCENT = 297087;
    public static final String SESSION_NAME = "userAccount";
    public static final String NEW_SYSTEM_SESSION_NAME = "newSystemUserAccount";
    public static final String FLAG_LOGIN_WITHOUT_PWD = "login_without_pwd";
    public static final String BD_AUTH = "BD_AUTH";
    public static final String CHECK_CODE_PREFIX = "CHECK_CODE_PREFIX";
    public static final String SHORT_ACCT = "SHORT_ACCT";
    public static final String FILE_PDF = "PDF";
    public static final String TRADE_STATE_TIMEOUT = "timeout"; // 超时
    // 超时
    public static final String DETAIL_STATE_timeout = "timeout";
    // 兑换等待
    public static final String DETAIL_STATE_wait_delay = "wait_delay";
    // 兑换等待
    public static final String DETAIL_STATE_ERROR = "ERROR";
    public static final String DETAIL_STATE_ERROR2 = "error";
    public static final String DETAIL_STATE_WAIT_KYC = "WAIT_KYC";
    public static final String DETAIL_STATE_wait_for_information = "wait_for_information";
    public static final String CHANNEL_ID_PRE = "CHANNEL_ID_";
    public static final String LimitOrderQuantity = "5";
    public static final String TRADE_DEDUCT_FEE_PRE = "TRADE_DEDUCT_FEE_";
    public static final String SPECIAL_COINCODE = "SPECIAL_COINCODE_";
    public static final String VERTIFY_KEY = "CODE";
    public static final String VERTIFY_VALUE = "MSG";
    public static final String REDPACKET_DETAIL_PAGE_SIZE = "REDPACKET_DETAIL_PAGE_SIZE";
    public static final String VERTIFY_TYPE_PAY = "CODE_PAY";// 账户内转账验证码
    // 延时提币，人工处理
    public static final String TRANSFER_DELAY = "TRANSFER_DELAY";

    public static final String APP_ID = "_APP_ID";
    public static final String APP_KEY = "_APP_KEY";
    public static final String MASTER_SECRET = "_MASTER_SECRET";
    public static final String DEMO = "DEMO";
    public static final String SWFTC = "SWFTC";
    public static final String SWFTC_IOS_STORE = "SWFTC_IOS";
    public static final String GOOC = "GOOC";
    public static final String ENABLE_NO_GAS = "ENABLE_NO_GAS";
    public static final String ENABLE_FRONT_CALL_DATA = "ENABLE_FRONT_CALL_DATA";
    // 通用验证码
    public static final String EMAIL_CN_VERTIFY_CODE_TITLE = "EMAIL_CN_VERTIFY_CODE_TITLE";
    public static final String EMAIL_CN_VERTIFY_CODE_CONTENT = "EMAIL_CN_VERTIFY_CODE_CONTENT";
    public static final String EMAIL_EN_VERTIFY_CODE_TITLE = "EMAIL_EN_VERTIFY_CODE_TITLE";
    public static final String EMAIL_EN_VERTIFY_CODE_CONTENT = "EMAIL_EN_VERTIFY_CODE_CONTENT";
    //转账发送验证码
    public static final String EMAIL_EN_TRANSFER_TITLE = "EMAIL_EN_TRANSFER_TITLE";
    public static final String EMAIL_EN_TRANSFER_CONTENT = "EMAIL_EN_TRANSFER_CONTENT";
    public static final String EMAIL_CN_TRANSFER_TITLE = "EMAIL_CN_TRANSFER_TITLE";
    public static final String EMAIL_CN_TRANSFER_CONTENT = "EMAIL_CN_TRANSFER_CONTENT";
    // 验证码类型
    public static final String VERTIFY_TYPE_REGISTER = "REGISTER";// 注册
    public static final String VERTIFY_TYPE_LOGININ = "CODE_LOGININ";// 验证码登录 (额外验证)
    public static final String VERTIFY_TYPE_ADDITIONAL_VERIFICATION = "ADDITIONAL_VERIFICATION"; //忘记密码
    public static final String VERTIFY_TYPE_GOOGLE_AUTH = "GOOGLE_AUTH";// 谷歌验证码
    public static final String VERTIFY_TYPE_GOOGLE_UPDATE = "GOOGLE_UPDATE";// 谷歌修改发送验证码
    public static final String VERTIFY_TYPE_FINGER = "FINGER_ENABLE";// 谷歌验证码
    public static final String VERTIFY_TYPE_INTER_TRANS = "INTER_TRANS";// 账户内转账验证码
    public static final String VERTIFY_TYPE_RED_PACKET_SEND = "RED_PACKET_SEND";// 发红包验证码
    public static final String VERTIFY_TYPE_RED_PACKET_RECEIVE = "RED_PACKET_RECEIVE";// 接收验证码
    public static final String VERTIFY_TYPE_WECHAT_AUTHORIZED_LOGIN = "WECHAT_AUTHORIZED_LOGIN";// 微信授权登录验证码
    public static final String VERTIFY_TYPE_LOAN = "LOAN";// 借款验证码
    public static final String VERTIFY_TYPE_OTC_PROMISOR = "OTC_PROMISOR";// OTC承兑商相关验证码类型
    public static final String VERTIFY_TYPE_OTC_RELEASE = "OTC_RELEASE";// OTC放行时验证码类型
    public static final String VERTIFY_TYPE_OTC_PAYMETHOD = "OTC_PAYMETHOD";//支付方式相关验证码

    //红包验证码
    public static final String EMAIL_CN_RED_PACKET_CODE_TITLE = "EMAIL_CN_RED_PACKET_CODE_TITLE";//红包验证码中文标题
    public static final String EMAIL_CN_RED_PACKET_CODE = "EMAIL_CN_RED_PACKET_CODE";//红包验证码中文内容
    public static final String EMAIL_EN_RED_PACKET_CODE_TITLE = "EMAIL_EN_RED_PACKET_CODE_TITLE";//红包验证码英文标题
    public static final String EMAIL_EN_RED_PACKET_CODE = "EMAIL_EN_RED_PACKET_CODE";//红包验证码英文内容

    //验证码支付
    public static final String EMAIL_EN_VERTIFY_CODE_PAY_TITLE = "EMAIL_EN_VERTIFY_CODE_PAY_TITLE";//验证码登录标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_PAY = "EMAIL_EN_VERTIFY_CODE_PAY";//验证码登录内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_PAY_TITLE = "EMAIL_CN_VERTIFY_CODE_PAY_TITLE";//验证码登录标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_PAY = "EMAIL_CN_VERTIFY_CODE_PAY";//验证码登录内容中文
    //验证码登录
    public static final String EMAIL_EN_VERTIFY_CODE_LOGININ_TITLE = "EMAIL_EN_VERTIFY_CODE_LOGININ_TITLE";//验证码登录标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_LOGININ = "EMAIL_EN_VERTIFY_CODE_LOGININ";//验证码登录内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_LOGININ_TITLE = "EMAIL_CN_VERTIFY_CODE_LOGININ_TITLE";//验证码登录标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_LOGININ = "EMAIL_CN_VERTIFY_CODE_LOGININ";//验证码登录内容中文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_LOGININ_TITLE = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_LOGININ_TITLE";//验证码登录标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_LOGININ = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_LOGININ";//验证码登录内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_LOGININ_TITLE = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_LOGININ_TITLE";//验证码登录标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_LOGININ = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_LOGININ";//验证码登录内容中文
    //验证码注册
    public static final String EMAIL_EN_VERTIFY_CODE_REGISTER_TITLE = "EMAIL_EN_VERTIFY_CODE_REGISTER_TITLE";//验证码注册标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_REGISTER = "EMAIL_EN_VERTIFY_CODE_REGISTER";//验证码注册内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_REGISTER_TITLE = "EMAIL_CN_VERTIFY_CODE_REGISTER_TITLE";//验证码注册标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_REGISTER = "EMAIL_CN_VERTIFY_CODE_REGISTER";//验证码注册内容中文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_REGISTER_TITLE = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_REGISTER_TITLE";//验证码注册标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_REGISTER = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_REGISTER";//验证码注册内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_REGISTER_TITLE = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_REGISTER_TITLE";//验证码注册标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_REGISTER = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_REGISTER";//验证码注册内容中文
    //验证码找回密码验证
    public static final String EMAIL_EN_VERTIFY_CODE_FORGET_TITLE = "EMAIL_EN_VERTIFY_CODE_FORGET_TITLE";//验证码找回密码标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_FORGET = "EMAIL_EN_VERTIFY_CODE_FORGET";//验证码找回密码内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_FORGET_TITLE = "EMAIL_CN_VERTIFY_CODE_FORGET_TITLE";//验证码找回密码标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_FORGET = "EMAIL_CN_VERTIFY_CODE_FORGET";//验证码找回密码内容中文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_FORGET_TITLE = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_FORGET_TITLE";//验证码找回密码标题英文
    public static final String EMAIL_EN_VERTIFY_CODE_OMNISWAP_FORGET = "EMAIL_EN_VERTIFY_CODE_OMNISWAP_FORGET";//验证码找回密码内容英文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_FORGET_TITLE = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_FORGET_TITLE";//验证码找回密码标题中文
    public static final String EMAIL_CN_VERTIFY_CODE_OMNISWAP_FORGET = "EMAIL_CN_VERTIFY_CODE_OMNISWAP_FORGET";//验证码找回密码内容中文
    //绑定谷歌
    public static final String EMAIL_EN_BINDGOOLE_CODE_TITLE = "EMAIL_EN_BINDGOOLE_CODE_TITLE";//绑定谷歌标题英文
    public static final String EMAIL_EN_BINDGOOLE_CODE = "EMAIL_EN_BINDGOOLE_CODE";//绑定谷歌内容英文
    public static final String EMAIL_CN_BINDGOOLE_CODE_TITLE = "EMAIL_CN_BINDGOOLE_CODE_TITLE";//绑定谷歌标题中文
    public static final String EMAIL_CN_BINDGOOLE_CODE = "EMAIL_CN_BINDGOOLE_CODE";//绑定谷歌标题中文
    //修改谷歌
    public static final String EMAIL_CN_UPDATEGOOLE_CODE_TITLE = "EMAIL_CN_UPDATEGOOLE_CODE_TITLE";//修改谷歌标题中文
    public static final String EMAIL_CN_UPDATEGOOLE_CODE = "EMAIL_CN_UPDATEGOOLE_CODE";//修改谷歌内容中文
    public static final String EMAIL_EN_UPDATEGOOLE_CODE_TITLE = "EMAIL_EN_UPDATEGOOLE_CODE_TITLE";//修改谷歌标题英文
    public static final String EMAIL_EN_UPDATEGOOLE_CODE = "EMAIL_EN_UPDATEGOOLE_CODE";//修改谷歌标题英文
    public static final String ORDER_STATE_COMPLETE = "complete";

    public static final String MANAGE_SEND_PHONE_CODE = "MANAGE_SEND_PHONE_CODE";
    public static final String MANAGE_SEND_EMAIL_CODE = "MANAGE_SEND_EMAIL_CODE";
    public static final String PLATFORM_SCAN_CONFIRM = "PLATFORM_SCAN_CONFIRM";
    // 登录时间
    public static final long LOGIN_EXPIRE_TIME = 30 * 24 * 60 * 60;
    public static final String ETHF_LOGIN_PREFIX = "ETHF_LOGIN_PREFIX_";
    public static final String WAIT_USER_CONFIRM = "wait_user_confirm";// 等待用户确认

    public static Map<String, String> GT_APP_CONF = new HashMap<>();
    static {
        GT_APP_CONF.put(DEMO + APP_ID, "BwFFLi3Hhn7fZ5cXXNpkb5");
        GT_APP_CONF.put(DEMO + APP_KEY, "Z5hXU0fbl07P9NahJFn8k6");
        GT_APP_CONF.put(DEMO + MASTER_SECRET, "LhLAUhdck8Ay2364kDDa2");

        GT_APP_CONF.put(SWFTC + APP_ID, "ClPkVWLLyo7la6gPsWwho6");
        GT_APP_CONF.put(SWFTC + APP_KEY, "ZPEawCZ3Zp56fWiVQo66WA");
        GT_APP_CONF.put(SWFTC + MASTER_SECRET, "tzbZG6VW6V8uuNwPdJkwh6");

        GT_APP_CONF.put(SWFTC_IOS_STORE + APP_ID, "4ZJ0X3hyMA7FplKdhoXhY5");
        GT_APP_CONF.put(SWFTC_IOS_STORE + APP_KEY, "jUqucubWFF9kthyqPuEl58");
        GT_APP_CONF.put(SWFTC_IOS_STORE + MASTER_SECRET, "AXifwQXGdw5rERZxLCtxu1");

    }

    // 邀请奖励类型
    public static final String REWARD_hold_reward = "hold_reward";
    public static final String REWARD_invite_reward = "invite_reward";
    /**
     * 收款
     */
    public static final String TRANS_TYPE_PAY_IN = "PAY_IN";
    /**
     * 用户请求/撤销放款的标识
     */
    /**
     * 请求放款
     */
    public static final String ORDER_FLAG_REQUEST_PAY = "request_pay";
    /**
     * 取消交易
     */
    public static final String ORDER_FLAG_CONFIRM_CANCEL = "confirm_cancel";
    /**
     * 确认放款
     */
    public static final String ORDER_FLAG_CONFIRM_PAY = "confirm_pay";
    /**
     * 申请取消交易
     */
    public static final String ORDER_FLAG_REQUEST_CANCEL = "request_cancel";


    /**
     * 付款
     */
    public static final String TRANS_TYPE_PAY_OUT = "PAY_OUT";
    public static String GE_TUI_RESULT = "result";
    public static String GE_TUI_USERCOUNT = "user_count";
    public static String GE_TUI_CONTENTID = "contentId";
    public static String GE_TUI_TAGS = "tags";
    public static String GE_TUI_TASKID = "taskId";

    public static final String LIMIT_INTERVAL = "LIMIT_INTERVAL";
    public static final String FLAG_C = "C";
    public static final String INVITE_KEY = "inviteKey";
    public static final String INVITE_ADVANCED_EXCHANGE_KEY = "advancedExchangeKey";
    public static final String REDPACKET_KEY = "redPacketKey"; // 显示红包详情页面
    public static final String SEND_REDPACKET_KEY = "sendRedPacketKey";//显示发红包
    public static final String SCAN_CODE_KEY = "scanCodeKey"; //显示扫一扫
    public static final String RECEIVE_CODE_KEY = "receiveCodeKey"; //显示收币
    public static final String SEND_CODE_KEY = "sendCodeKey"; // 显示发币
    public static final String COIN_ACCOUNT_KEY = "coinAccountKey"; // 显示币多多账户
    public static final String LOOSE_COIN_KEY = "looseCoinKey"; //显示碎币兑换
    public static final String LOOSE_COIN_WALLET_KEY = "looseCoinWalletKey"; //显示碎币兑换钱包
    public static final String COMMISSION_KEY = "commissionKey";// 显示邀请返佣
    public static final String COIN_TRADE_KEY = "coinTradeKey";// 显示右上角聚合交易
    public static final String LENDING_KEY = "lendingKey";// 借贷
    public static final String INVITE_KEY_AUDIT = "inviteKeyAudit";
    public static final String REDPACKET_AND_PAY_CODE_INVALID_TIME = "REDPACKET_AND_PAY_CODE_INVALID_TIME";
    public static final String PACKET_OPEN_receive = "receive"; // 显示抢红包页面
    public static final String PACKET_OPEN_draw = "draw"; // 显示领红包页面
    public static final String PACKET_OPEN_detail = "detail"; // 显示红包详情页面
    // 接口使用，不存数据库
    public static final String PACKET_STATUS_wait = "wait"; // 等待（先抢占，后领取）
    public static final String PACKET_STATUS_bound = "bound"; // 已绑定第三方账户
    public static final String PACKET_STATUS_unbound = "unbound"; // 未绑定第三方账户
    /**
     * 红包/支付状态表
     */
    public static final String PACKET_STATUS_valid = "valid"; // 有效
    public static final String PAY_STATUS_WAIT_PAY = "wait_pay"; // 延迟支付，等待到账的中间过程状态

    public static final String REDPACKET_DEFAULT_REMARK_CN = "恭喜发财！"; // 红包默认中文备注
    public static final String REDPACKET_DEFAULT_REMARK_EN = "Good luck!"; // 红包默认英文备注
    public static final String PACKET_STATUS_complete = "complete"; // 领完
    public static final String PACKET_STATUS_invalid = "invalid"; // 超时

    public static final int seconds_24h = 24 * 60 * 60;
    public static final String DRAW_STRATEGY_PER_DAILY_TIMES = "DRAW_STRATEGY_PER_DAILY_TIMES";
    // 同一个人提币两次时间差在B分钟
    public static final String DRAW_STRATEGY_TIMES_INTERVAL = "DRAW_STRATEGY_TIMES_INTERVAL";
    // 同一个人一天提币超过C万
    public static final String DRAW_STRATEGY_PER_DAILY_AMT = "DRAW_STRATEGY_PER_DAILY_AMT";
    // 同一天所有用户提所有币种金额超过D万
    public static final String DRAW_STRATEGY_ALL_DAILY_AMT = "DRAW_STRATEGY_ALL_DAILY_AMT";
    // 同一个人一天红包和支付上限金额
    public static final String REDPACKET_AND_PAY_PER_DAILY_AMT = "REDPACKET_AND_PAY_PER_DAILY_AMT";
    // 同一天所有用户红包和支付上限金额
    public static final String REDPACKET_AND_PAY_ALL_DAILY_AMT = "REDPACKET_AND_PAY_ALL_DAILY_AMT";
    // 同一天单个币种提币限额(RMB)
    public static final String DRAW_STRATEGY_COIN_DAILY_AMT = "DRAW_STRATEGY_COIN_DAILY_AMT";
    // 去中心化发红包免额度
    public static final String REDPACKET_decentralized_daily_amt = "REDPACKET_decentralized_daily_amt";
    /**
     * 红包工具类
     */
    public static final String RED_PACKET_lucky = "lucky";
    public static final String RED_PACKET_common = "common";
    public static final String RED_PACKET_centralized = "centralized";
    public static final String RED_PACKET_decentralized = "decentralized";


    public static final String INVITE_SUCCESS = "y";
    public static final String CONFIG_SWFT_COIN_ADVERTISING = "SWFT_COIN_ADVERTISING";
    public static final String COIN_CODE_DKYC = "DKYC";
    public static final String ShareHtmlPath = "https://www.swftc.info//swft-v3/swft-v3-m/shareEx.html";
    public static final String SHARE_HTML_PATH = "SHARE_HTML_PATH";


    // 内部转账SWFTC至少的数量
    public static final String TRANSFER_SWFTC_NUM = "TRANSFER_SWFTC_NUM";
    public static final String TRANSFER_DKYC_NUM = "TRANSFER_DKYC_NUM";

    public static final String REGEXP_MOBILE = "^[0-9]{6,11}$";
    // 邮箱
    public static final String REGEXP_EMAIL =
            "^([a-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)|(([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{2,8}|[0-9]{1,3})(\\]?)$";

    public static final String REGEXP_MOBILE_CHINA = "^[1][3,4,5,6,7,8,9][0-9]{9}$";
//    public static final String CAPTCHA_PRE = "CAPTCHA_";
    public static final String BIND_ACCOUNT_CHECK_CODE_PREFIX = "BIND_ACCOUNT_CHECK_CODE_PREFIX";
    public static final String DAILY_LIMIT_CHECK_CODE_PREFIX = "DAILY_LIMIT_CHECK_CODE_PREFIX";
    public static final String EMAIL_CONTRACT_USERS = "EMAIL_CONTRACT_USERS";
    public static final String COMPLETElIST = "completeOrders";
    public static final String ACTIVELIST = "activeOrders";
    public static final String ORDER_STATE_PENDING = "pending";
    public static final String DETAIL_STATE_wait_account_deduct = "wait_account_deduct";
    public static final String WAIT_DETECT = "wait_detect";
    public static final String WAIT_ACTIVATION = "wait_activation";

    /**
     * 限价兑换接收币种数量的上浮百分比
     */
    public static final String LimitAmtRaiseRate = "0.01";
    public static final String LIMIT_AMT_RAISE_RATE = "LIMIT_AMT_RAISE_RATE";

    /**
     * 订阅类型
     */
    public static final String OFFICIAL_WEBSITE = "OFFICIAL_WEBSITE";  // 官网订阅
    public static final String RECRUIT = "RECRUIT"; // 招聘订阅
    /**
     * 客服链接
     */
    public static final String CONTACT_LINK = "CONTACT_LINK";
    public static final String TB_WAIT_SEND = "TB_WAIT_SEND";

    public static final String GOOC_TRANSER = "gooc_transfer";

    public static final String GOOC_TO_SWFT = "GOOC_TO_SWFT";

    public static final String SWFT_TO_GOOC = "SWFT_TO_GOOC";

    public static final String CHOISE_FEE_TYPE_3 = "3";
    // 账户系统扣除账户余额时,的手续费方式
    public static final String CHOISE_FEE_TYPE_4 = "4";
    // 使用rpd其他币种作为手续费
    public static final String CHOISE_FEE_TYPE_5 = "5";
    /**
     * 语言
     */
    public static final String LANG_CN = "cn";
    public static final String LANG_EN = "en";
    public static final String TX_system = "system";

    /**
     * 团购
     */
    public static final String GROUP_URL_H5 = "GROUP_URL_H5";
    public static final String GROUP_URL_ANDROID = "GROUP_URL_ANDROID";
    public static final String GROUP_URL_IOS = "GROUP_URL_IOS";
    public static final String GROUP_IS_SHOW = "GROUP_IS_SHOW";
    public static final String GROUP_COIN_RANK = "GROUP_COIN_RANK";
    public static final String GROUP_ACCOUNT = "GROUP_ACCOUNT";

    /**
     * ETH系列、ETC自动转冷备的阈值
     */
    public static final String ETH_TO_COLD_THRESHOLD = "ETH_TO_COLD_THRESHOLD";
    public static final String HECO_TO_COLD_THRESHOLD = "HECO_TO_COLD_THRESHOLD";
    public static final String TB_ING = "TB_ING";
    public static final String TB_FAIL = "TB_FAIL";
    public static final String TB_REFUND_SUCCESS = "TB_REFUND_SUCCESS";

    public static final String TB_SUCCESS = "TB_SUCCESS";
    // 奖励
    public static final String TRANS_TYPE_reward = "reward";
    // 奖励到用户
    public static final String TRANS_TYPE_reward2user = "reward2user";
    public static final String HOLD_ADDRESS_NUM_SWFTC ="HOLD_ADDRESS_NUM_SWFTC";
    public static final String HOLD_ADDRESS_SOURCE_FLAG ="HOLD_ADDRESS_SOURCE_FLAG";
    public static final String SERVICE_UPGRADE_NOTICE = "SERVICE_UPGRADE_NOTICE";
    public static final String GOOGLE_PLAY_VERSION = "GOOGLE_PLAY_VERSION";
    // android版本
    public static final String ANDROID_UPDATE_VERSION = "ANDROID_UPDATE_VERSION";
    // IOS版本
    public static final String IOS_UPDATE_VERSION = "IOS_UPDATE_VERSION";
    /**
     * 注册奖励金额
     */
    public static final String REGIST_AMOUNT = "registAmount";
    /**
     * 注册奖励开关
     */
    public static final String REGIST_KEY = "registKey";

    public static final String NO_EX_COIN = "noExchangeCoin";
    // 邀请功能 标识
    public static final String UNINVITEFlAG = "0";
    // 邀请功能 标识 1代表被邀请人已经完成了一笔订单
    public static final String INVITEFlAG = "1";
    public static final String MINER_INVITE_VAC_FLAG = "2";
    // 所有用户的memo
    public static final String USER_MEMO_PRE = "USER_MEMO_";

    public static final String GOOC_FIRST_LANDED = "gooc_first_landed";

    public static final String PLATFORM_SOURCE_SWFT = "swftcoin";


    // 用户
    public static final String OTC_STATUS_wait_user_pay = "wait_user_pay"; // 等待用户付款
    public static final String OTC_STATUS_wait_promise_release = "wait_promise_release"; // 等待承兑商放行
    public static final String OTC_STATUS_wait_promise_send = "wait_promise_send"; // 等待承兑商发币
    public static final String OTC_STATUS_promise_complain = "promise_complain"; // 承兑商申诉
    public static final String OTC_STATUS_complete = "complete"; // 已完成
    public static final String OTC_STATUS_user_pay_timeout = "user_pay_timeout"; // 超时
    //    public static final String OTC_STATUS_promise_release_timeout = "promise_release_timeout"; // 超时，7天自动入账
    public static final String OTC_STATUS_wait_cancel = "wait_cancel"; // 等待用户取消
    public static final String OTC_STATUS_user_cancel = "user_cancel"; // 用户取消完成
    // 承兑商
    public static final String OTC_STATUS_check_wait_promise_pay = "check_wait_promise_pay"; // 承兑商付款前校验
    public static final String OTC_STATUS_wait_promise_pay = "wait_promise_pay"; // 等待承兑商付款
    public static final String OTC_STATUS_wait_user_release = "wait_user_release"; // 等待用户放行
    public static final String OTC_STATUS_wait_user_send = "wait_user_send"; // 等待用户发币
    public static final String OTC_STATUS_user_complain = "user_complain"; // 用户申诉
    public static final String OTC_STATUS_promise_pay_timeout = "promise_pay_timeout"; // 超时
//    public static final String OTC_STATUS_user_release_timeout = "user_release_timeout"; // 超时，7天自动入账

    public static final String OTC_STATUS_error = "error"; // 异常,处理中
    public static final String OTC_STATUS_timeout = "timeout"; // 超时
    public static final String OTC_STATUS_user_pay_timeout_refund = "user_pay_timeout_refund"; // 用户付款超时退币
    public static final String OTC_STATUS_promise_pay_timeout_refund = "promise_pay_timeout_refund"; // 承兑商付款超时退币
    public static final String OTC_STATUS_user_complain_refund = "user_complain_refund"; // 用户申诉退币
    public static final String OTC_STATUS_promise_complain_refund = "promise_complain_refund"; // 承兑商申诉退币

    /**
     * redis 中存储key 允许提币的币种
     */
    public static final String ALLOW_WITHDRAW_CODE = "ALLOW_WITHDRAW_CODE";

    /**
     * redis中存储的key 允许充币的币种
     */
    public static final String ALLOW_CHARGE_CODE = "ALLOW_CHARGE_CODE";

    // 承兑商查询订单特殊区分
    public static final String OTC_STATUS_wait_exchange_push_buy = "wait_exchange_push_buy"; // 买-推送
    public static final String OTC_STATUS_wait_exchange_return_buy = "wait_exchange_return_buy"; // 买-返回
    public static final String OTC_STATUS_wait_exchange_push_sell = "wait_exchange_push_sell"; // 卖-推送
    public static final String OTC_STATUS_wait_exchange_return_sell = "wait_exchange_return_sell"; // 卖-返回


    // OTC订单处理类型 1、cancel:取消订单。2、markpay: 标记已支付。3、release。4、申诉。
    public static final String OTC_DEAL_TYPE_cancel = "cancel"; // 取消
    public static final String OTC_DEAL_TYPE_markpay = "markpay"; // 标记已支付
    public static final String OTC_DEAL_TYPE_release = "release"; // 释放
    public static final String OTC_DEAL_TYPE_complain = "complain"; // 申诉

    // 承兑商配置
    public static final String OTC_PROMISOR_SELL_LIMIT_MIN_RMB = "OTC_PROMISOR_SELL_LIMIT_MIN_RMB";
    public static final String OTC_PROMISOR_BUY_LIMIT_MIN_RMB = "OTC_PROMISOR_BUY_LIMIT_MIN_RMB";
    public static final String OTC_PROMISOR_NOTICE_RMB = "OTC_PROMISOR_NOTICE_RMB";

    public static final String PLATFORM_SOURCE_GOOC = "goocoin";

    public static final String COIN_CODE_BTC = "BTC";
    public static final String COIN_CODE_MERC = "MERC";
    public static final String COIN_CODE_LIBRA = "LIBRA";
    public static final String COIN_CODE_GOOCOIN = "GooCoin";
    public static final String COIN_CODE_BOS = "BOS";
    public static final String COIN_CODE_VEX = "VEX";
    public static final String COIN_CODE_YOYO = "YOYO";
    public static final String COIN_CODE_USDC = "USDC";

    public static final String COIN_CODE_BCH = "BCH";
    public static final String COIN_CODE_BSV = "BSV";
    public static final String COIN_CODE_XRP = "XRP";
    public static final String COIN_CODE_UNP = "UNP";
    public static final Integer SYS_DECIMAL_NUMBER_18 = 18;
    public static final Integer SYS_DECIMAL_NUMBER_2 = 2;
    public static final Integer SYS_DECIMAL_NUMBER_3 = 3;
    public static final Integer SYS_DECIMAL_NUMBER_4 = 4;
    public static final Integer SYS_DECIMAL_NUMBER_6 = 6;
    public static final Integer SYS_DECIMAL_NUMBER_7 = 7;
    public static final String noGasMinAndMaxRange = "1.2";

    public static final Integer SYS_DECIMAL_NUMBER_10 = 10;
    public static final String COMMON_ADDRESS_SYMBOL = "#";
    public static final String SUPPORT_COIN_FEE = "SUPPORT_COIN_FEE_";
    /**
     * 交易方式
     */
    /** 充币 */
    public static final String TRANS_TYPE_CHONGBI = "CB";
    /** 提币 */
    public static final String TRANS_TYPE_TIBI = "TB";
    /** 兑换 */
    public static final String TRANS_TYPE_DUIHUAN = "DH";
    /**
     * 兑换退币
     */
    public static final String TRANS_TYPE_DH_REFUND = "DH_REFUND";
    /** 手续费 */
    public static final String TRANS_TYPE_FEE = "FEE";
    // 冷备
    public static final String TRANS_TYPE_COLD = "COLD";
    // 链到基本户
    public static final String TRANS_TYPE_chain2base = "chain2base";
    // 冷备到基本账户
    public static final String TRANS_TYPE_cold2base = "cold2base";
    // 财务到基本户
    public static final String TRANS_TYPE_financial2base = "financial2base";
    // 基本户到链
    public static final String TRANS_TYPE_costFee2chain = "costFee2chain";

    /**
     * 授权方式：密码授权
     */
    public static final String AUTH_TYPE_PASSWORD = "passwd";
    /**
     * 授权方式：指纹授权
     */
    public static final String AUTH_TYPE_FINGER = "finger";
    /**
     * 授权方式：短信验证、密码、谷歌验证码
     */
    public static final String AUTH_TYPE_HIGHER_CHECK = "higher_check";

    /**
     * FLAG_IN、FLAG_OUT
     */
    public static final String FLAG_IN = "IN";
    public static final String FLAG_OUT = "OUT";


    public static final String DEPLOY_WITHDRAW = "withdraw"; // 提币
    public static final String DEPLOY_INTERNAL = "internal"; // 转账
    public static final String DEPLOY_RED_PACKET = "red_packet"; //
    public static final String DEPLOY_PAY = "pay"; // 支付
    public static final String REDIS_ADDR_PRE = "_ADDR_";

    /**
     * 不能注册的邮箱
     */
    public static final String NO_REGIST_EMAIL = "NO_REGIST_EMAIL";

    public static final String KYC_ADVANCE = "KYC_ADVANCE";
    public static final String KYC_WITHDRAW = "KYC_WITHDRAW";
    public static final Integer NUMBER_6 = 6;
    public static final Integer NUMBER_0 = 0;
    public static final Integer NUMBER_2 = 2;

    public static final String STATUS_wait_exchange_push = "wait_exchange_push"; // 卖-推送
    public static final String STATUS_wait_exchange_return = "wait_exchange_return"; // 卖-推送

    /**
     * 个推设置
     */
    public static final String DEMO_CHANEL_ID = "$8ty8fCl1F%7Hg5pvpjo%jBECuYbs6tKfd!s8$ID";

    public static final String SWFTC_CHANEL_ID = "4knxayVxX3ioZUYTlkV5MDUupngO81Nel1n7";

    public static final String GOOC_CHANEL_ID = "qrptX7mWmF1BBKuW2Vp8TaCtr9KEb8AtSnjIx";

    public static final String REGEXP_EOS_ADDR = "^[a-zA-Z1-5\\.]{4,12}$";

    public static final Integer SYS_DECIMAL_NUMBER_8 = 8;
    public static final Integer SYS_DECIMAL_NUMBER_12 = 12;

//    public static final String COIN_PRICE = "coinPrice";
    public static final String COIN_PRICE_V2 = "coinPriceV2";
    public static final String COIN_TOKEN_CONTRACT_LIST = "COIN_TOKEN_CONTRACT_LIST";

    public static final String COIN_RANGE_MAX_LIMIT = "maxLimit";

    public static final String COIN_CODE_USDT = "USDT";

    public static final String COIN_CODE_USDT_OMNI = "USDT(OMNI)";

    public static final String COIN_CODE_USDCTRON = "USDC(TRON)";

    public static final String COIN_CODE_TUSDTRON = "TUSD(TRON)";

    public static final String COIN_CODE_WINTRON = "WIN(TRON)";

    public static final String AMOUNT_0E = "0E";

    // 交换中
    public static final String TRADE_STATE_EXCHANGE = "exchange";

    public static final String LIMIT_ORDER_QUANTITY = "LIMIT_ORDER_QUANTITY";

    public static final String COIN_CODE_SWFTC = "SWFTC";

    public static final String CONFIG_FEE_AMT_MIN = "FEE_AMT_MIN_";

    public static final String CONFIG_CODE = "configCode";
    public static final String CONFIG_CODE_CALL_DATA_COIN_AGGR = "call_dex_coin_aggr";
    public static final String CONFIG_CODE_CALL_DATA_ENABLE = "call_dex_enable";
    public static final String ORDER_MODEL_PLATFORM = "platform";

    public static final String ORDER_MODEL_NORMAL = "normal";

    public static final String ORDER_MODEL_CALL_DATA = "call_data";
    public static final String OPEN_CALCULATE_DEPTH_SOURCE = "OPEN_CALCULATE_DEPTH_SOURCE";
    public static final String ENABLE_OPEN_CALCULATE_DEPTH = "ENABLE_OPEN_CALCULATE_DEPTH";
    public static final String OPEN_CALCULATE_DEPTH_COIN = "OPEN_CALCULATE_DEPTH_COIN";

    public static final String CHANNEL_ID = "CHANNEL_ID";

    public static final String COIN_CODE_PGIRL_BSC = "PGIRL(BSC)";
    public static final String COIN_CODE_FWC_BSC = "FWC(BSC)";
    public static final String COIN_CODE_QUACK_BSC = "QUACK(BSC)";

    public static final String COIN_CODES_LIST = "COIN_CODES_LIST";
    public static final String COIN_CODE_BTC_HBTC = "BTC(HBTC)";
    public static final String COIN_CODE_BTC_HECO = "BTC(HECO)";
    // WPYC
    public static final String COIN_CODE_WPYC = "WPYC";
    // SAFEGALAXY(BSC)
    public static final String COIN_CODE_SAFEGALAXY_BSC = "SAFEGALAXY(BSC)";
    public static final String COIN_CODE_BABYBNB_BSC = "BABYBNB(BSC)";
    public static final String COIN_CODE_TGDY_BSC = "TGDY(BSC)";
    public static final String COIN_CODE_TADP_BSC = "TADP(BSC)";
    public static final String COIN_CODE_SAFEMARS_BSC = "SAFEMARS(BSC)";
    public static final String COIN_CODE_PIG_BSC = "PIG(BSC)";
    public static final String COIN_CODE_SAFEEARTH = "SAFEEARTH";
    public static final String COIN_CODE_SAFEBTC_BSC = "SAFEBTC(BSC)";
    public static final String COIN_CODE_PAPEL_BSC = "PAPEL(BSC)";
    public static final String COIN_CODE_MTT_BSC = "MTT(BSC)";
    //IFC(1932)
    public static final String COIN_CODE_IFC_1932 = "IFC(1932)";
    // CUE(BSC)
    public static final String COIN_CODE_CUE_BSC = "CUE(BSC)";
    public static final String COIN_CODE_SAVE_BSC = "SAVE(BSC)";
    public static final String COIN_CODE_TXS_BSC = "TXS(BSC)";
    public static final String COIN_CODE_KREME_KRC20 = "KREME(KRC20)";

    public static final String COIN_CODE_SALV_BSC = "SALV(BSC)";
    public static final String COIN_CODE_WSPP_BSC = "WSPP(BSC)";
    // MATIC主网
    public static final String COIN_CODE_MATIC_MATIC = "POL(POL)";
    public static final String COIN_CODE_POLYBABYDOGE_MATIC = "POLYBABYDOGE(POL)";

    // ARB主网
    public static final String COIN_CODE_ETH_ARB = "ETH(ARB)";
    // ZkSync主网
    public static final String COIN_CODE_ETH_ZKSYNC = "ETH(ZKSYNC)";
    //AURORA主网
    public static final String COIN_CODE_ETH_AURORA = "ETH(AURORA)";

    //EOS(EVM)
    public static final String COIN_CODE_EOS_EVM = "EOS(EVM)";

    public static final String COIN_CODE_FIL_FVM = "FIL(FVM)";
    public static final String COIN_CODE_CFX_CFX = "CFX(CFX)";
    public static final String COIN_CODE_ETH_BASE = "ETH(BASE)";
    public static final String COIN_CODE_ETH_LINEA = "ETH(LINEA)";
    public static final String COIN_CODE_PG_PEGO = "PG(PEGO)";
    public static final String COIN_CODE_BNB_OPBNB = "BNB(opBNB)";
    public static final String COIN_CODE_MNT_MANTLE = "MNT(MNT)";
    public static final String COIN_CODE_OZO_OZONE="OZO(OZO)";
    public static final String COIN_CODE_ETE_ETRC20="ETE(ETRC20)";
    public static final String COIN_CODE_MEER_QITMEER="MEER(QITMEER)";
    public static final String COIN_CODE_ETH_PATEX="ETH(PATEX)";
    public static final String COIN_CODE_ETH_ZKEVM="ETH(zkEVM)";
    public static final String COIN_CODE_ETH_SCROLL="ETH(SCROLL)";
    public static final String COIN_CODE_USDT_DOT="USDT(DOT)";
    public static final String COIN_CODE_MANTA="MANTA(Manta)";
    public static final String COIN_CODE_PLS_PLS="PLS(PLS)";
    public static final String COIN_CODE_ETH_MANTA="ETH(Manta)";
    public static final String COIN_CODE_ETH_BLAST="ETH(Blast)";
    public static final String COIN_CODE_AREA_AREA="AREA(AREA)";
    public static final String COIN_CODE_CMEMO="CMEMO(MEMO)";
    public static final String COIN_CODE_BTC_MERLIN="BTC(Merlin)";
    public static final String COIN_CODE_ETH_FRAXTAL="ETH(FRAX)";
    public static final String COIN_CODE_OKB_XLAYER="OKB(XLayer)";
    public static final String COIN_CODE_VANA="VANA(VANA)";
    public static final String COIN_CODE_SONIC="S(Sonic)";
    public static final String COIN_CODE_BERA="BERA(BERA)";
    public static final String COIN_CODE_ETH_ONCHAIN="ETH(Onchain)";
    public static final String COIN_CODE_ETH_UNICHAIN="ETH(Unichain)";
    public static final String COIN_CODE_CELO="CELO";
    public static final String COIN_CODE_TON="TON";
    public static final String COIN_CODE_A_VAULTA="A(Vaulta)";
    public static final String COIN_CODE_APE_APE="APE(APE)";
    public static final String COIN_CODE_DOGE_LAIKA="DOGE(LAIKA)";
    public static final String COIN_CODE_HSK_HASHKEY="HSK(HashKey)";
    public static final String COIN_CODE_ETH_WORLDCHAIN="ETH(WorldChain)";
    public static final String COIN_CODE_TICS_QUBETICS="TICS(Qubetics)";
    public static final String COIN_CODE_HYPE_HYPEREVM="HYPE(HyperEVM)";

    public static final String COIN_CODE_METIS="METIS(Metis)";
    public static final String COIN_CODE_MOONRIVER="MOVR(Moonriver)";
    public static final String COIN_CODE_MOONBEAM="GLMR(Moonbeam)";

    public static final String ALL_CODE = "ALL_CODE";
    public static final String REDIS_CODE = "REDIS_CODE";
    public static final String ONLINE_CODE = "ONLINE_CODE";
    public static final String TOKEN_ = "TOKEN_";
    public static final String ALLOW_CHARGE = "allow_charge";
    public static final String ALLOW_WITHDRAW = "allow_withdraw";
    public static final String ALLOW_TRANSFER = "allow_transfer";
    public static final String COIN_REVERT = "coin_revert";
    public static final String STELLAR_ADDRESS_SYMBOL = "#";


    public static final String DEAL_BATCH_NO = "deal_batch_no";

    public static final String COIN_RANGE = "coinRange";

    public static final String depositMinSimple = "depositMinSimple";
    public static final String depositMaxSimple = "depositMaxSimple";
    public static final String depositMinSimpleUSDT = "depositMinSimpleUSDT";
    public static final String depositMaxSimpleUSDT = "depositMaxSimpleUSDT";
    public static final String depositMin = "depositMin";
    public static final String depositMax = "depositMax";
    public static final String depositMinUSDT = "depositMinUSDT";
    public static final String depositMaxUSDT = "depositMaxUSDT";

    public static final String MAIN_COIN_BTC_RANGE = "MAIN_COIN_BTC_RANGE";
    public static final String MAIN_COIN_USDT_RANGE = "MAIN_COIN_USDT_RANGE";
    public static final String FROM_COIN_USDT_RANGE_MAX = "FROM_COIN_USDT_RANGE_MAX";
    public static final String FROM_COIN_USDT_RANGE = "FROM_COIN_USDT_RANGE";

    // 一键兑换原币手续费率
    public static final String SIMPLE_DEPOSIT_COIN_FEE_RATE = "SIMPLE_DEPOSIT_COIN_FEE_RATE";
    // 限价兑换原币手续费率
    public static final String LIMIT_DEPOSIT_COIN_FEE_RATE = "LIMIT_DEPOSIT_COIN_FEE_RATE";
    // 一键兑换-swftc作为手续费率
    public static final String SWFT_COIN_FEE_RATE = "SWFT_COIN_FEE_RATE";
    // 限价兑换-swftc作为手续费率
    public static final String SWFT_COIN_LIMIT_FEE_RATE = "SWFT_COIN_LIMIT_FEE_RATE";
    // 原币默认手续费
    public static final String RateDepositCoinFee = "0.003";
    // 任何兑换-swftc默认手续费
    public static final String RateSwftcFeeRate = "0.001";

    public static final String TRADE_USER_FEE_LIST = "TRADE_USER_FEE_LIST";

    public static final String REDUCE_INSTANT_RATE = "REDUCE_INSTANT_RATE";

    public static final String BURN_COIN_RATE = "BURN_COIN_RATE_";
    // 高级兑换-原币手续费率
    public static final String DEPOSIT_COIN_FEE_RATE = "DEPOSIT_COIN_FEE_RATE";
    public static final String SPECIAL_COIN_FEE_RATE = "SPECIAL_COIN_FEE_RATE";
    public static final String DETAILED_COIN_FEE_RATE = "DETAILED_COIN_FEE_RATE";

    public static final String Bridgers_DEPOSIT_COIN_FEE_RATE = "Bridgers_DEPOSIT_COIN_FEE_RATE";

    public static final String SPLIT_EN_FALG = "######";

    public static final String REDIS_BLACK_LIST_REFRESH_FLAG = "REDIS_BLACK_LIST_REFRESH_FLAG";
    public static final String REDIS_ADDITIONAL_VERIFICATION = "REDIS_ADDITIONAL_VERIFICATION";
    public static final String REDIS_VERIFY_THE_SWITCH = "REDIS_VERIFY_THE_SWITCH";

    public static final String EMAIL_REPLACE_EMAIL = "RESET_PASS_EMAIL";
    public static final String EMAIL_REPLACE_STR = "RESET_PASS_URL"; // 模板中需要替换的字符串
    public static final String EMALI_EXPIRE_TIME = "EMALI_EXPIRE_TIME"; // 邮件失效时间
    public static final String EMAIL_GOOGLE_PROTOCOL = "EMAIL_GOOGLE_PROTOCOL";
    public static final String EMAIL_GOOGLE_HOST = "EMAIL_GOOGLE_HOST";
    public static final String EMAIL_GOOGLE_PORT = "EMAIL_GOOGLE_PORT";
    public static final String EMAIL_GOOGLE_SSL = "EMAIL_GOOGLE_SSL";
    public static final String EMAIL_GOOGLE_ACCOUNT = "EMAIL_GOOGLE_ACCOUNT";
    public static final String EMAIL_GOOGLE_PASS = "EMAIL_GOOGLE_PASS";
    public static final String EMAIL_WARN_PROTOCOL = "EMAIL_WARN_PROTOCOL";
    public static final String EMAIL_WARN_HOST = "EMAIL_WARN_HOST";
    public static final String EMAIL_WARN_PORT = "EMAIL_WARN_PORT";
    public static final String EMAIL_WARN_SSL = "EMAIL_WARN_SSL";
    public static final String EMAIL_WARN_ACCOUNT = "EMAIL_WARN_ACCOUNT";
    public static final String EMAIL_WARN_PASS = "EMAIL_WARN_PASS";


    // 是
    public static final String FLAG_Y = "Y";
    // 否
    public static final String FLAG_N = "N";

    public static final String BLACK_LIST = "black_list";

    public static final String THIRD_EXCHANGE_UPPER_LIMIT = "THIRD_EXCHANGE_UPPER_LIMIT";

    public static final String THIRD_KYC_AMT_USDT = "THIRD_KYC_AMT_USDT";
    public static final String THIRD_KYC_URL = "THIRD_KYC_URL";
    public static final String THIRD_KYC_ENABLE = "THIRD_KYC_ENABLE";
    public static final String THIRD_KYC_RISK_IP = "THIRD_KYC_RISK_IP";
    public static final String THIRD_KYC_RISK_EQUIP_NO = "THIRD_KYC_RISK_EQUIP_NO";
    public static final String THIRD_KYC_AMT_USDT_Ellipal = "THIRD_KYC_AMT_USDT_Ellipal";
    public static final String THIRD_KYC_AMT_USDT_Ellipal2 = "THIRD_KYC_AMT_USDT_Ellipal2";
    public static final String SOURCE_FLAG_swftcoin = "swftcoin";
    //   大客户地址
    public static final String BIG_CUSTOMER_ADDRESS = "BIG_CUSTOMER_ADDRESS";
    public static final String BIG_CUSTOMER_widgetVip = "widgetVip";
    //   大客户额度
    public static final String BIG_CUSTOMER_QUOTA_USDT = "BIG_CUSTOMER_QUOTA_USDT";

    public static final String BIG_CUSTOMER_QUOTA_COIN_CODE = "BIG_CUSTOMER_QUOTA_COIN_CODE";

    // 展示聚合交易的用户
    public static final String EXHIBITION_POLYMERIZATION_USERNO= "EXHIBITION_POLYMERIZATION_USERNO";

    public static final String SUCCESS = "SUCCESS";
    public static final String FAIL = "FAIL";
    // 订单查看权限
    public static final String ORDER_PERMISSION = "ORDER_PERMISSION";

    public static final String THIRD_PART_BIND_ORDER = "THIRD_PART_BIND_ORDER";

    // 等待
    public static final String FLAG_W = "W";
    // 错误
    public static final String FLAG_E = "E";
    // false
    public static final String FLAG_F = "F";
    // 已发币待确认
    public static final String FLAG_S = "S";

    //区块浏览器
    public static final String BLOCK_EXPLORER = "BLOCK_EXPLORER";

    public static final String COIN_CODE_ETH = "ETH";

    public static final String COIN_CODE_BNB_BSC = "BNB(BSC)";

    public static final String COIN_CODE_HT_HECO = "HT(HECO)";
    // SGB
    public static final String COIN_CODE_SGB = "SGB";
    // HPB
    public static final String COIN_CODE_HPB = "HPB";
    // HARMONY
    public static final String COIN_CODE_ONE_HRC20 = "ONE(HRC20)";

    // ONG(ORC20)
    public static final String COIN_CODE_WONG= "WONG";

    // CRO
    public static final String COIN_CODE_CRO = "CRO";

    // AME
    public static final String COIN_CODE_AME = "AME";

    // ECH
    public static final String COIN_CODE_ECH = "ECH";

    // CUBE
    public static final String COIN_CODE_CUBE = "CUBE";

    // GNOSIS
    public static final String COIN_CODE_XDAI = "XDAI";

    //BRISE
    public static final String COIN_CODE_BRISE = "BRISE(BRISE)";

    //KCS
    public static final String COIN_CODE_KCS_KCC = "KCS(KCC)";
    //ETF
    public static final String COIN_CODE_ETF = "ETF";
    //ETHW
    public static final String COIN_CODE_ETHW = "ETHW";
    //ETHF
    public static final String COIN_CODE_ETHF = "ETHF";
    //OPTIMISM
    public static final String COIN_CODE_ETH_OPTIMISM = "ETH(Optimism)";
    //MTR
    public static final String COIN_CODE_MTR_MTR="MTR(MTR)";
    //FON
    public static final String COIN_CODE_FON_FSC="FON(FSC)";
    //FRZ
    public static final String COIN_CODE_FRZSS_FRZ="FRZSS(FRZ)";
    //GPB(GRC30)
    public static final String COIN_CODE_GPB_GRC30="GPB(GRC30)";
    //CORE
    public static final String COIN_CODE_CORE="CORE";
    //DRAC主网
    public static final String COIN_CODE_DRAC = "DRAC";

    //DC主网
    public static final String COIN_CODE_DOGE_DC = "DOGE(DC)";

    // FTM主网
    public static final String COIN_CODE_FTM = "FTM";

    // SOLANA主网
    public static final String COIN_CODE_SOL = "SOL";

    public static final String COIN_CODE_ALGO = "ALGO";
    public static final String COIN_CODE_CRU = "CRU";
    // DBC
    public static final String COIN_CODE_DBC = "DBC";
    // BXR
    public static final String COIN_CODE_BXR = "BXR";
    // HVH
    public static final String COIN_CODE_HVH = "HVH(HVH)";
    // BLOCX
    public static final String COIN_CODE_BLOCX = "BLOCX";
    public static final String COIN_CODE_STRK = "STRK";
    public static final String COIN_CODE_ELF_AELF = "ELF(AELF)";
    public static final String COIN_CODE_USDT_AELF = "USDT(AELF)";
    public static final String COIN_CODE_KAS = "KAS";
    public static final String COIN_CODE_DIS = "DIS(DIS)";
    public static final String COIN_CODE_APT = "APT";

    public static final String COIN_CODE_ELF = "ELF(AELF)";
    // 1000SATS
    public static final String COIN_CODE_1000SATS = "1000SATS";
    // SUI
    public static final String COIN_CODE_SUI = "SUI";

    // BTC(LIGHTNING)
    public static final String COIN_CODE_BTC_LIGHTNING = "BTC(LIGHTNING)";

    // AVAX(C链)
    public static final String COIN_CODE_AVAX_C_CHAIN = "AVAX(C-Chain)";

    public static final String COIN_CODE_KLAY = "KAIA(KLAY)";
    public static final String COIN_CODE_NDAU = "NDAU";

    public static final String COIN_CODE_XTZ = "XTZ";

    // XDC主网
    public static final String COIN_CODE_XDC = "XDC";

    public static final String COIN_CODE_TT = "TT";

    public static final String COIN_CODE_EOS = "EOS";

    public static final String COIN_CODE_ONT = "ONT";

    public static final String COIN_CODE_ETP = "ETP";

    public static final String COIN_CODE_GPB = "GPB";
    //NKN
    public static final String COIN_CODE_NKN = "NKN";

    public static final String COIN_CODE_SSWP_SUI = "SSWP(SUI)";

    public static final String COIN_CODE_SEI = "SEI";

    // 发送邮件
    public static final String EMAIL_CN_REPWD_TITLE = "EMAIL_CN_REPWD_TITLE"; // 中文标题
    public static final String EMAIL_CN_REPWD_CONTENT = "EMAIL_CN_REPWD_CONTENT"; // 中文内容
    public static final String EMAIL_EN_REPWD_TITLE = "EMAIL_EN_REPWD_TITLE"; // 英文标题
    public static final String EMAIL_EN_REPWD_CONTENT = "EMAIL_EN_REPWD_CONTENT"; // 英文内容
    public static final String EMAIL_CN_REPWD_PAGE_PATH_BITREE = "EMAIL_CN_REPWD_PAGE_PATH_BITREE"; // Bitree重置密码页面路径中文
    public static final String EMAIL_EN_REPWD_PAGE_PATH_BITREE = "EMAIL_EN_REPWD_PAGE_PATH_BITREE"; // Bitree重置密码页面路径英文
    public static final String EMAIL_CN_REPWD_TITLE_BITREE = "EMAIL_CN_REPWD_TITLE_BITREE"; // Bitree中文标题
    public static final String EMAIL_EN_REPWD_TITLE_BITREE = "EMAIL_EN_REPWD_TITLE_BITREE"; // Bitree英文标题

    public static final String EMAIL_CN_WITHDRAW_TITLE = "EMAIL_CN_WITHDRAW_TITLE"; // 中文标题
    public static final String EMAIL_CN_WITHDRAW_CONTENT = "EMAIL_CN_WITHDRAW_CONTENT"; // 中文内容
    public static final String EMAIL_EN_WITHDRAW_TITLE = "EMAIL_EN_WITHDRAW_TITLE"; // 英文标题
    public static final String EMAIL_EN_WITHDRAW_CONTENT = "EMAIL_EN_WITHDRAW_CONTENT"; // 英文内容
    public static final String EMAIL_CN_WITHDRAW_CONTENT_NEW = "EMAIL_CN_WITHDRAW_CONTENT_NEW"; // 新中文内容
    public static final String EMAIL_EN_WITHDRAW_CONTENT_NEW = "EMAIL_EN_WITHDRAW_CONTENT_NEW"; // 新英文内容
    public static final String IS_APP_USE_NEW_MODEL = "IS_APP_USE_NEW_MODEL"; // app是否使用发短信新模板
    public static final String COMPATIBLE_IOS_GOOGLE_UPDATE_SWITCH = "COMPATIBLE_IOS_GOOGLE_UPDATE_SWITCH"; // 兼容ios谷歌更新开关
    public static final String PHONE_USER_RESETS_PASSWORD = "PHONE_USER_RESETS_PASSWORD"; // 手机用户（未绑定邮箱）重置密码短信


    public static final String EMAIL_CN_BIND_ACCOUNT_TITLE = "EMAIL_CN_BIND_ACCOUNT_TITLE"; // 绑定手机号或者邮箱 中文标题
    public static final String EMAIL_CN_BIND_ACCOUNT_CONTENT = "EMAIL_CN_BIND_ACCOUNT_CONTENT"; // 绑定手机号或者邮箱 中文内容
    public static final String EMAIL_EN_BIND_ACCOUNT_TITLE = "EMAIL_EN_BIND_ACCOUNT_TITLE"; // 绑定手机号或者邮箱 英文标题
    public static final String EMAIL_EN_BIND_ACCOUNT_CONTENT = "EMAIL_EN_BIND_ACCOUNT_CONTENT"; // 绑定手机号或者邮箱 英文内容
    public static final String NO_GAS = "no_gas";

    // HLP
    public static final String COIN_CODE_HLP = "HLP";
    // DDAM
    public static final String COIN_CODE_DDAM = "DDAM";
    // IOTX
    public static final String COIN_CODE_IOTX = "IOTX";
    // OKT
    public static final String COIN_CODE_OKT = "OKT";
    // TRX
    public static final String COIN_CODE_TRX = "TRX";
    // TSC
    public static final String COIN_CODE_TSC = "TSC";
    // KOLIN
    public static final String COIN_CODE_KOLIN = "KOLIN";
    // KOLIN
    public static final String COIN_CODE_TYPE = "TYPE";
    // WAN
    public static final String COIN_CODE_WAN = "WAN";
    // BTT
    public static final String COIN_CODE_BTT = "BTT";
    // BTTC
    public static final String COIN_CODE_BTTC = "BTT(BTTC)";

    public static final String COIN_CODE_MOBI = "MOBI";

    public static final String COIN_CODE_NULS = "NULS";

    public static final String COIN_CODE_NVTNERVE = "NVT(NERVE)";

    public static final String COIN_CODE_KPG = "KPG";

    public static final String EX_SAME_COIN_ = "EX_SAME_COIN_";


    // MCO
    public static final String COIN_CODE_MCO = "MCO";
    // DNT
    public static final String COIN_CODE_DNT = "DNT";
    // MTL
    public static final String COIN_CODE_MTL = "MTL";
    // BNT
    public static final String COIN_CODE_BNT = "BNT";
    // STORJ
    public static final String COIN_CODE_STORJ = "STORJ";
    // SNGLS
    public static final String COIN_CODE_SNGLS = "SNGLS";
    // AST
    public static final String COIN_CODE_AST = "AST";
    // 1ST
    public static final String COIN_CODE_1ST = "1ST";
    // WTC
    public static final String COIN_CODE_WTC = "WTC";
    // TCT
    public static final String COIN_CODE_TCT = "TCT";
    // AIDOC
    public static final String COIN_CODE_AIDOC = "AIDOC";
    // XLM
    public static final String COIN_CODE_XLM = "XLM";
    public static final String COIN_CODE_USDTRON = "USDT(TRON)";
    // SHE
    public static final String COIN_CODE_SHE = "SHE";
    // BTG
    public static final String COIN_CODE_BTG = "BTG";
    // LBTC
    public static final String COIN_CODE_LBTC = "LBTC";
    // DGB
    public static final String COIN_CODE_DGB = "DGB";
    // BCD
    public static final String COIN_CODE_BCD = "BCD";
    public static final String COIN_CODE_IFC = "IFC(1932)";

    // CTXC
    public static final String COIN_CODE_CTXC = "CTXC";
    // HT
    public static final String COIN_CODE_HT = "HT";
    public static final String COIN_CODE_BUSD = "BUSD";
    // VEN
    public static final String COIN_CODE_VEN = "VEN";
    // ICX
    public static final String COIN_CODE_ICX = "ICX";
    // VET
    public static final String COIN_CODE_VET = "VET";
    public static final String COIN_CODE_ETC = "ETC";

    // GAT
    public static final String COIN_CODE_GAT = "GAT";
    // CNET
    public static final String COIN_CODE_CNET = "CNET";
    // CKUSD
    public static final String COIN_CODE_CK_USD = "CK.USD";

    public static final String COIN_CODE_DOGE = "DOGE";
    public static final String COIN_CODE_LTC = "LTC";
    public static final String COIN_CODE_LCT = "LCT(BSC)";
    public static final String COIN_CODE_GRLC = "GRLC";

    public static final String COIN_CODE_NPW = "NPW";
    public static final String COIN_CODE_IMPL = "IMPL";
    public static final String COIN_CODE_TMC = "TMC";
    public static final String COIN_CODE_EURS = "EURS";
    public static final String COIN_CODE_XEM = "XEM";
    public static final String COIN_CODE_PAI_ERC20 = "PI(ERC20)";
    public static final String COIN_CODE_PAI_ODEM = "ODEM";
    public static final String COIN_CODE_USDT_ERC20 = "USDT(ERC20)";

    public static final String COIN_CODE_USDT_BSC = "USDT(BSC)";

    public static final String COIN_CODE_USDT_MATIC = "USDT(POL)";
    public static final String COIN_CODE_MOAC = "MOAC";
    public static final String COIN_CODE_XQR = "XQR";
    public static final String COIN_CODE_OTO = "OTO";
    public static final String COIN_CODE_ACTN = "ACTN";
    public static final String COIN_CODE_USDT_TRON = "USDT(TRON)";
    public static final String COIN_CODE_USDT_EOS = "USDT(EOS)";
    public static final String COIN_CODE_USDC_XLM = "USDC(XLM)";
    public static final String COIN_CODE_IQ_EOS = "IQ(EOS)";
    public static final String COIN_CODE_ELA = "ELA";
    public static final String COIN_CODE_DNA = "DNA";
    public static final String COIN_CODE_BNB = "BNB";
    public static final String COIN_CODE_VDS = "VDS";
    public static final String COIN_CODE_VOLLAR = "VOLLAR";
    public static final String COIN_CODE_EVT = "EVT";
    public static final String COIN_CODE_DIVI = "DIVI";
    public static final String COIN_CODE_NAS = "NAS";
    public static final String COIN_CODE_EVX = "EVX ";
    public static final String COIN_CODE_STX = "STX ";

    public static final String COIN_CODE_COLX = "COLX ";
    public static final String COIN_CODE_808TA = "808TA";
    public static final String COIN_CODE_N8V = "N8V";
    public static final String COIN_CODE_0XD = "0XD";
    public static final String COIN_CODE_BFC = "BFC";
    public static final String COIN_CODE_USDTERC = "USDT(ERC)";
    public static final String COIN_CODE_999 = "999";
    public static final String COIN_CODE_KSS_E = "KSS(ERC20)";
    public static final String COIN_CODE_KSS_W = "KSS(WAVES)";

    // 兑换存币Key
    public static final String DEPOSIT_KEY = "DEPOSIT_";
    // 发币的交易类型
    public static final String TRADE_TYPE_0 = "0"; // 兑换发币
    public static final String TRADE_TYPE_1 = "1"; // 提币

    /**
     * 区块链系统-返回信息
     */
    public static final String RESCODE = "resCode";
    public static final String RESMSG = "resMsg";
    public static final String RESDATA = "data";

    public static final String RESMSG_REPEAT = "重复提交";

    public static final String RESCODE_SUCCESS = "888";
    public static final String RESP_CODE800 = "800";

    /**
     * 复用地址走交易所的币种
     */
    public static final String PLATFORM_EX_COINS = "PLATFORM_EX_COINS";
    public static final String PLATFORM_EX_NAMES = "PLATFORM_EX_NAMES";   // 交易所模式
    public static final String PLATFORM_EX_ENABLE = "PLATFORM_EX_ENABLE";
    public static final String PLATFORM_EX_COINS_CONFIRM = "PLATFORM_EX_COINS_CONFIRM";
    public static final String PLATFORM_MULTI_EX_NAMES = "PLATFORM_MULTI_EX_NAMES";   // 多交易所模式
    public static final String PLATFORM_NON_REUSE_EX_NAMES = "PLATFORM_NON_REUSE_EX_NAMES";   // 复用地址只使用一次的交易所
    /**
     * 平台地址是否正在用的标示,Y-正在用,N-不再用
     */
    public static final String PLATFORM_ADDR_FLAG = "PLATFORM_ADDR_FLAG_";
    public static final String PLATFORM_EX_ADDR_FLAG = "PLATFORM_EX_ADDR_FLAG_";

    /**
     * 高级兑换区块确认延迟
     */
    public static final String ORDER_ADDR = "ORDER_ADDR_";
    // 高级兑换，扫描时间
    public static final String PLATFORM_SCAN_SECONDS = "PLATFORM_SCAN_SECONDS";

    public static final String STATE_WAIT_SEND = "wait_send";

    public static final String ORDER_STATE_DEPOSITS = "wait_deposits";

    public static final String STATE_WAIT_SEND_GAS = "wait_send_gas";
    public static final String STATE_WAIT_SEND_TRANSACTION = "wait_send_transaction";
    public static final String STATE_HACKER = "hacker";

    public static final String STATE_WAIT_SEND_GAS_ERROR = "wait_send_gas_error";


    //币种解析前缀
    public static final String COINCODE_ANALYSIS = "COINCODE_ANALYSIS";


    // memo_type 类型
    public static final String STELLAR_MEMO_TYPE_id = "id";
    public static final String STELLAR_MEMO_TYPE_none = "none";
    public static final String STELLAR_MEMO_TYPE_text = "text";
    public static final String STELLAR_MEMO_TYPE_hash = "hash";
    public static final String STELLAR_MEMO_TYPE_return = "return";
    public static final String DETAIL_STATE_receive_complete = "receive_complete";
    public static final String TRADE_STATE_COMPLETE = "complete"; // 完成

    public static final String DETAIL_STATE_partial_complete = "partial_complete";
    public static final String DETAIL_STATE_refund_complete = "refund_complete";
    public static final String DETAIL_STATE_wait_refund_swft_confirm = "wait_refund_swft_confirm";
    public static final String ORDER_STATE_TIMEOUT = "timeout";
    public static final String DETAIL_STATE_wait_receive_send = "wait_receive_send";
    public static final String DETAIL_STATE_wait_receive_confirm = "wait_receive_confirm";
    public static final String DETAIL_STATE_wait_receive_confirm_error = "wait_receive_confirm_error";
    public static final String DETAIL_STATE_wait_refund_confirm_error = "wait_refund_confirm_error";
    public static final String DETAIL_STATE_wait_refund_confirm = "wait_refund_confirm";
    public static final String DETAIL_STATE_wait_exchange_return = "wait_exchange_return";
    public static final String DETAIL_STATE_wait_deposit_send_fail = "wait_deposit_send_fail";

    // 二级值班
    public static final String EMAIL_USERS_ON_DUTY_SECOND_LEVEL = "EMAIL_USERS_ON_DUTY_SECOND_LEVEL";

    // 交易对符号
    public static final String PAIR_SYMBOL = "/";

    // 三方批量查询订单最大数
    public static final String BATCH_QUERY_ORDER_MAX_COUNT = "BATCH_QUERY_ORDER_MAX_COUNT";

    /**
     * 聚合交易
     */
    public static final String asks = "asks"; // 卖
    public static final String bids = "bids"; // 买
    public static final String sell = "sell"; // 卖
    public static final String buy = "buy"; // 买
    public static final String sum_asks = "sum_asks"; // 卖
    public static final String sum_bids = "sum_bids"; // 买

    public static final String STATUS_hangup = "hangup"; // 挂单
    public static final String STATUS_filled = "filled"; // 已成交
    public static final String STATUS_canceling = "canceling"; // 撤单中
    public static final String STATUS_canceled = "canceled"; // 撤销
    public static final String STATUS_filling = "filling"; // 交易中
    public static final String STATUS_partial_hangup = "partial_hangup"; // 部分成交挂单
    public static final String STATUS_partial_canceled = "partial_canceled"; // 部分成交撤销

    // 服务条款
    public static final String terms_trade = "terms_trade"; // 交易服务条款
    public static final String terms_otc_quick = "terms_otc_quick"; // 快速买币-服务条款

    public static final String USER_SHOW_PAIR = "USER_SHOW_PAIR_"; // 用户展示的交易对

    /**
     * 换币方式
     */
    // 快速换币(弃用)
    public static final String CHANGE_TYPE_QUICK = "quick";
    // 精准换币(弃用)
    public static final String CHANGE_TYPE_PRECISE = "precise";
    // 简单兑换
    public static final String CHANGE_TYPE_simple = "simple";
    // 高级兑换
    public static final String CHANGE_TYPE_advanced = "advanced";
    // 限价兑换
    public static final String CHANGE_TYPE_limited = "limited";
    public static final String CHANGE_TYPE_limit = "limit";
    // 限价兑换兑回
    public static final String CHANGE_TYPE_round_limited = "round_limited";
    // 团购
    public static final String CHANGE_TYPE_purchase = "purchase";
    // 利息
    public static final String CHANGE_TYPE_interest = "interest";
    // 借贷
    public static final String CHANGE_TYPE_loan = "loan";
    // OTC
    public static final String CHANGE_TYPE_otc = "otc";
    // 活动
    public static final String CHANGE_TYPE_activity = "activity";
    // 锁定
    public static final String CHANGE_TYPE_lock = "lock";
    // 解锁
    public static final String CHANGE_TYPE_unlock = "unlock";
    // 利润
    public static final String CHANGE_TYPE_profit = "profit";
    // 锁仓账户
    public static final String CHANGE_TYPE_finance = "finance";
    public static final String DETAIL_STATE_wait_limited_complete = "wait_limited_complete";
    public static final String ORDER_STATE_WAIT_PENDING = "wait_pending";
    public static final String ORDER_STATE_CANCEL = "cancel";
    public static final String DETAIL_STATE_cancel_complete = "cancel_complete";

    public static final String DETAIL_STATE_wait_cancel = "wait_cancel";



    /**
     * 理财类型
     */
    public static final String TRANS_TYPE_tender_deduct = "tender_deduct"; // 理财扣币
    public static final String TRANS_TYPE_tender_receive = "tender_receive"; // 理财赎回
    /**
     * 聚合交易
     */
    public static final String TRANS_TYPE_trade_deduct = "trade_deduct"; // 聚合交易扣币
    public static final String TRANS_TYPE_trade_cancel = "trade_cancel"; // 聚合交易撤销
    public static final String TRANS_TYPE_trade_receive = "trade_receive"; // 聚合交易收币
    public static final String TRANS_TYPE_trade_refund = "trade_refund"; // 聚合交易退币
    /**
     * 团购
     */
    public static final String TRANS_TYPE_purchase_deduct = "purchase_deduct"; // 团购扣币
    public static final String TRANS_TYPE_purchase_refund = "purchase_refund"; // 团购退币
    public static final String TRANS_TYPE_purchase_send = "purchase_send"; // 团购退币

    public static final String TRANS_TYPE_interest_send = "interest_send"; // 利息发币
    /**
     * 账户内转账类型
     */
    public static final String TRANS_TYPE_intra_transfer = "intra_transfer";
    /**
     * 支付转账
     */
    public static final String TRANS_TYPE_pay_transfer = "pay_transfer";
    public static final String TRANS_TYPE_pay_refund = "pay_refund";
    /**
     * 红包
     */
    // 发红包
    public static final String TRANS_TYPE_redpacket_deduct = "redpacket_deduct";
    // 退红包
    public static final String TRANS_TYPE_redpacket_refund = "redpacket_refund";
    // 抢红包
    public static final String TRANS_TYPE_redpacket_receive = "redpacket_receive";
    // 红包
    public static final String TRANS_TYPE_redpacket = "redpacket";
    /**
     * 商城内转账类型
     */
    public static final String TRANS_TYPE_SHOP_TRANSFER = "shop_transfer";

    // 内部转账等待状态
    public static final String TX_STATUS_TRANSFER_WAIT = "TRANSFER_WAIT";
    public static final String TX_STATUS_TRANSFER_DELAY = "TRANSFER_DELAY";
    public static final String TX_STATUS_TRANSFER_SUCCESS = "TRANSFER_SUCCESS";
    public static final String TX_STATUS_TRANSFER_ERROR = "TRANSFER_ERROR";

    // 支付状态：
    public static final String TX_STATUS_TRANSFER_WAIT_RECEIVE = "TRANSFER_WAIT_RECEIVE";// 等待对方收款
    public static final String TX_STATUS_TRANSFER_PAY_DELAY_SEND = "TRANSFER_DELAY_SEND";// 延迟发送到账 todo
    // 新增两个状态，需要在对账和前端查询的时候进行解析
    public static final String TX_STATUS_TRANSFER_WAIT_PAY = "TRANSFER_WAIT_PAY";// 等待放款
    public static final String TX_STATUS_TRANSFER_WAIT_REFUND = "TRANSFER_WAIT_REFUND";// 等待退款（收款人撤销交易，付款人等待退款）
    public static final String TX_STATUS_TRANSFER_CANCEL_PAY = "TRANSFER_CANCEL_PAY";// 撤销交易（取消支付）
    public static final String TX_STATUS_TRANSFER_REFUND = "TRANSFER_REFUND";// 退款
    public static final String REFUND_SUCCESS = "REFUND_SUCCESS";
    public static final String TX_STATUS_PAY_FREEZE = "PAY_FREEZE";// 人工协商处理

    // 商城购物转账等待状态
    public static final String SHOP_STATUS_TRANSFER_SUCCESS = "TRANSFER_SUCCESS";

    // 领红包等待发币、延时、成功
    public static final String TX_STATUS_PACKET_WAIT = "PACKET_WAIT";
    public static final String TX_STATUS_PACKET_DELAY = "PACKET_DELAY";
    public static final String TX_STATUS_PACKET_SUCCESS = "PACKET_SUCCESS";

    public static final String SHOP_STATUS_TRANSFER_FAIL = "TRANSFER_FAIL";
    public static final String SHOP_STATUS_TRANSFER_REFUND = "TRANSFER_REFUND";

    // 提币一审
    public static final String APPROVAL_TB_ONE = "APPROVAL_ONE";
    // 提币二审
    public static final String APPROVAL_TB_TWO = "APPROVAL_TWO";
    // 延时提币，人工处理
    public static final String TB_DELAY = "TB_DELAY";
    // 流水异常，人工处理
    public static final String TB_ERROR = "TB_ERROR";
    // 等待退回提币
    public static final String TB_WAIT_REFUND = "TB_WAIT_REFUND";
    // 提币退回成功
    public static final String TB_wait_enough_send = "tb_wait_enough_send";

    // 放刷子程序相关
    public static final String TB_BRUSH_FORBIDEN = "TB_BRUSH_FORBIDEN";
    public static final String TRANSFER_BRUSH_FORBIDEN = "TRANSFER_BRUSH_FORBIDEN";


    /**
     * 简单兑换-流水状态
     */
    // 兑换扣币
    public static final String TRANS_TYPE_ex_deduct = "ex_deduct";
    // 兑换退币
    public static final String TRANS_TYPE_ex_refund = "ex_refund";
    // 兑换发币
    public static final String TRANS_TYPE_ex_send = "ex_send";
    /**
     * 限价兑换-流水状态
     */
    // 限价扣币
    public static final String TRANS_TYPE_limit_deduct = "limit_deduct";
    // 限价退币
    public static final String TRANS_TYPE_limit_refund = "limit_refund";
    // 限价发币
    public static final String TRANS_TYPE_limit_send = "limit_send";
    // 限价兑回扣币
    public static final String TRANS_TYPE_round_limit_deduct = "round_limit_deduct";
    // 限价兑回退币
    public static final String TRANS_TYPE_round_limit_refund = "round_limit_refund";
    // 限价兑回发币
    public static final String TRANS_TYPE_round_limit_send = "round_limit_send";

    // 利息状态
    public static final String INTEREST_STATUS_wait_lock = "wait_lock";
    // 利息账户资产
    public static final String GROUP_TYPE_interest = "interest";
    public static final String GROUP_TYPE_finance = "finance";
    public static final String FINANCE_TYPE_lock = "lock";

    // 收益模式
    public static final String PROFIT_MODEL_rate = "rate";
    public static final String PROFIT_MODEL_amount = "amount";

    // 主网类型
    public static final String MAIN_NETWORK_ERC20= "ETH";
    public static final String MAIN_NETWORK_BSC20= "BSC";
    public static final String MAIN_NETWORK_HECO20= "HECO";
    // 流动性
    public static final String TYPE_add = "add";
    public static final String TYPE_remove = "remove";

    public static final String LIQUID_wait_add = "wait_add";
    public static final String LIQUID_wait_remove = "wait_remove";
    public static final String LIQUID_fail = "fail";
    public static final String LIQUID_success = "success";

    public static final String SOURCE_TYPE_IOS = "IOS";
    public static final String SOURCE_TYPE_ANDROID = "ANDROID";
    public static final String SOURCE_TYPE_H5 = "H5";
    // IOS苹果商店版本
    public static final String IOS_STORE_VERSION = "IOS_STORE_VERSION";

    /**
     * 标示：Y-是,N-否
     */
    public static final String FLAG_OPEN = "open";
    public static final String FLAG_CLOSE = "close";

    /**
     * OTC类型
     */
    public static final String TRANS_TYPE_otc_buy = "otc_buy"; // OTC买入
    public static final String TRANS_TYPE_otc_sell = "otc_sell"; // OTC卖出
    public static final String TRANS_TYPE_otc_refund = "otc_refund"; // OTC退回
    public static final String CHECK_DEPTH_EXCHANGE = "CHECK_DEPTH_EXCHANGE_";
    public static final String CHECK_DEPTH_EXCHANGE_COIN = "CHECK_DEPTH_EXCHANGE_COIN_";

    public static final String IS_THIRD_PARTY = "IS_THIRD_PARTY_";

    public static final String ONLY_THIRD_PARTY_TRADR = "ONLY_THIRD_PARTY_TRADR";

    //CUBE 每日兑换量
    public static final String EXCHANGE_LIMIT_CUBE_TO_USDT ="EXCHANGE_LIMIT_CUBE_TO_USDT";

    // 公共节点前缀
    public static final String NODE_PUBLIC ="NODE_PUBLIC_";
    // widget公共节点前缀
    public static final String WIDGET_NODE_PUBLIC ="WIDGET_NODE_PUBLIC_";
    // 公共节点后缀
    public static final String VISITURLS ="_VISITURLS";
    // 修改GA前缀
    public static final String UPDATE_GA_CODE ="UPDATE_GA_CODE_";

    // 修改GA接口使用type类型
    public static final String createGaCode ="createGaCode";
    // 修改GA接口使用type类型
    public static final String updateGaCode ="updateGaCode";
    // widget 分区
    public static final String WIDGET_PATH_SWAP_SUBAREA_SORTORD="WIDGET_PATH_SWAP_SUBAREA_SORTORD";
    // path-swap 分区
    public static final String PATH_SWAP_SUBAREA_SORTORD="PATH_SWAP_SUBAREA_SORTORD";
    // 小额兑换分区
    public static final String SMALL_AMOUNT_PLATFORM_SCAN_CONFIRM = "SMALL_AMOUNT_PLATFORM_SCAN_CONFIRM";
    // 币安相同币种
    public static final String BINANCE_SAME_COIN = "BINANCE_SAME_COIN_";

    // 攻击者IP拦截
    public static final String ATTACKER_IP_INTERCEPTION = "ATTACKER_IP_INTERCEPTION";
    // 域名拦截
    public static final String DOMAIN_INTERCEPTION = "DOMAIN_INTERCEPTION";
    // 无手续费减半的域名
    public static final String DOMAIN_NOT_DISCOUNTS = "DOMAIN_NOT_DISCOUNTS";
    // 交易所充币
    public static final String EX_ALLOW_RECHARGE = "EX_ALLOW_RECHARGE_";
    // 交易所提币
    public static final String EX_ALLOW_WITHDRAW = "EX_ALLOW_WITHDRAW_";
    // 交易所充提币缓存时间
    public static final String EX_CHARGE_WITHDRAW_CACHE_TIME = "EX_CHARGE_WITHDRAW_CACHE_TIME";

    // swap Bridgers 支持的币种
    public static final String SWAP_BRIDGERS_SUPPORT_COINS = "SWAP_BRIDGERS_SUPPORT_COINS";

    // 忘记密码的前缀
    public static final String FORGET_PASS = "FORGET_PASS_";
    // 额外额度币种
    public static final String CURRENCY_OF_ADDITIONAL_LIMIT = "CURRENCY_OF_ADDITIONAL_LIMIT";
    public static final String THIRD_KYC_ADDITIONAL_AMT_USDT = "THIRD_KYC_ADDITIONAL_AMT_USDT";

    // 对冲配置
    public static final String DEDUCT_ACCOUNT_COIN = "DEDUCT_ACCOUNT_COIN_";

    // 不能是源币种
    public static final String NOT_BE_SOURCE_COIN = "NOT_BE_SOURCE_COIN";
    // 不能是目标币种
    public static final String NOT_BE_TARGET_COIN = "NOT_BE_TARGET_COIN";
    //登录校验白名单
    public static final String LOGIN_WHITELIST = "LOGIN_WHITELIST";

    //ETHF链使用DEX兑换币种
    public static final String DEX_COIN_ETHF_ORISWAP = "DEX_COIN_ETHF_ORISWAP";
    //ETHF链使用DEX兑换币种兑换下限
    public static final String DEX_COIN_ETHF_ORISWAP_DEPOSIT_MIN = "DEX_COIN_ETHF_ORISWAP_DEPOSIT_MIN";

    //bridger 币种兑换下限
    public static final String BRIDGER_COIN_DEPOSIT_MIN_ORISWAP = "BRIDGER_COIN_DEPOSIT_MIN_ORISWAP";

    //三方渠道下单黑名单
    public static final String BLACKLIST_THIRD_PARTY = "BLACKLIST_THIRD_PARTY";

    //changenow第三方平台信息
    public static final String CHANGENOW_COINS = "changenow_coins";
    public static final String CHANGENOW_KEY = "changenow_key";

    //源币种需要提高收取手续费的币种
    public static final String SOURCE_COIN_RAISE_FEERATE = "SOURCE_COIN_RAISE_FEERATE";
    public static final String SPECIAL_COIN_RAISE_FEERATE = "SPECIAL_COIN_RAISE_FEERATE";

    public static final String NO_GAS_ADDRESS = "NO_GAS_ADDRESS";

    public static final String NO_GAS_TRON_ADDRESS = "NO_GAS_TRON_ADDRESS";

    public static final String TO_PHONE_USER = "TO_PHONE_USER";
    public static final String TO_PHONE_USER_LOGIN = "TO_PHONE_USER_LOGIN";

    public static final String API_MONITOR_TIME = "API_MONITOR_TIME";

    public static final String INTERFACE_TYPE_ERROR = "ERROR";
    public static final String INTERFACE_TYPE_TIME_OUT = "TIME_OUT";

    // 视频文件常见后缀名
    public static final List<String> VIDEO_FORMAT = new ArrayList<>(Arrays.asList("avi","flv","mpg","mpeg","mpe","m1v","m2v","mpv2","mp2v","dat","ts","tp","tpr","pva","pss","mp4","m4v",
            "m4p","m4b","3gp","3gpp","3g2","3gp2","ogg","mov","qt","amr","rm","ram","rmvb","rpm"));

    public static final String IS_OPEN_TRONIFY = "IS_OPEN_TRONIFY";

    //是否开启dex币种 uniswapv2新算法
    public static final String IS_OPEN_DEX_UNISWAPV2 = "IS_OPEN_DEX_UNISWAPV2";
    public static final String IS_OPEN_DEX_UNISWAPV3 = "IS_OPEN_DEX_UNISWAPV3";
    public static final String IS_OPEN_DEX = "IS_OPEN_DEX";
    public static final String IS_OPEN_NEW_RATE = "IS_OPEN_NEW_RATE";

    public static final String TRANSACTION_RATE = "TRANSACTION_RATE";

    public static final String BATCH_QUERY_BLACK_LIMIT = "BATCH_QUERY_BLACK_LIMIT";

    public static final String BLACK_SLOWMIST = "BLACK-SlowMist";

    public static final String EXPLORE_URL_CODE = "EXPLORE_URL_CODE";

    public static final String SWAP_INNER_COIN_NO_FEE_BY = "SWAP_INNER_COIN_NO_FEE_BY_";

    public static final String CHERRY_SEND_EMAIL = "CHERRY_SEND_EMAIL";

    public static final String BRC20_API = "https://open-api.unisat.io/v1/indexer/address/";
    public static final String BRC20_API_KEY = "Bearer ed6b4a033c1308e3a87833b81ca807fafd7b010fb42c0308d4c5ae364b7b5a4b";

    public static final String AML_API = "https://openapi.misttrack.io/v1/risk_score";
    public static final String AML_API_KEY = "opExAKUXYrC6Vj8dHBS9vDTGcgQ37JwL";

    public static final String ABS_D_VALUE = "ABS_D_VALUE";

    public static final String COLLECT_MARKET_BITREE_ACCOUNT = "COLLECT_MARKET_BITREE_ACCOUNT";
    public static final String ADVANCED_EXCHANGE_WHITELIST = "ADVANCED_EXCHANGE_WHITELIST";
    public static final String GET_INFO_REQ_SIZE = "GET_INFO_REQ_SIZE";
    public static final String GET_INFO_WHITE_SOURCE = "GET_INFO_WHITE_SOURCE";
    public static final String SWFT_APP_SHOW_WHITE_LIST = "SWFT_APP_SHOW_WHITE_LIST";
    public static final String SWFT_APP_DENY_COUNTRY_CODE = "SWFT_APP_DENY_COUNTRY_CODE";


    public static final String EX_NAME_WEIGHT = "EX_NAME_WEIGHT";
    public static final String COLLECT_COIN_LIMIT = "COLLECT_COIN_LIMIT";
    public static final String HIDDEN_COIN_CODES = "HIDDEN_COIN_CODES";
    public static final String TEST_COIN_CODES = "TEST_COIN_CODES";
    public static final String SOURCE_COIN_CODES_SORT = "SOURCE_COIN_CODES_SORT";

    public static final String PARENT_ACCOUNT_CONFIG = "PARENT_ACCOUNT_CONFIG";

    public static final String PROHIBIT_REGISTRATION_FLAG = "PROHIBIT_REGISTRATION_FLAG";
    public static final String PROHIBIT_REGISTRATION_FLAG_WHITE_LIST = "PROHIBIT_REGISTRATION_FLAG_WHITE_LIST";

    public static final String AI_SUPPORT_CHARGE_COINS = "AI_SUPPORT_CHARGE_COINS";

    public static final String BLACK_LIST_USERNO_CONFIG = "BLACK_LIST_USERNO_CONFIG";
    public static final String V3_EXCHANGE_RATE = "V3_EXCHANGE_RATE";
    public static final String DEX_EXCHANGE_RATE = "DEX_EXCHANGE_RATE";
    public static final String DEX_RATE_COIN = "DEX_RATE_COIN";
    public static final String DEX_EXCHANGE_RATE_NAME = "DEX_EXCHANGE_RATE_NAME";
    public static final String BTC_SEND_COIN_FEE = "BTC_SEND_COIN_FEE";
    public static final String QUERY_ORDER_DOMAIN_NAME = "QUERY_ORDER_DOMAIN_NAME";
    public static final String BTC_SOURCE_FLAG = "BTC_SOURCE_FLAG";
    public static final String BTC_MEMO_FLAG = "BTC_MEMO_FLAG";
    public static final String EXCHANGE_DIFFERENCE_FLAG = "EXCHANGE_DIFFERENCE_FLAG";

    public static final String DEX_COIN_DEPOSIT_MIN = "DEX_COIN_DEPOSIT_MIN";

    public static final String DEX_COIN_DEPOSIT_MIN_MULTIPLE = "DEX_COIN_DEPOSIT_MIN_MULTIPLE";
    public static final String NOT_UPDATE_RANGE_COIN = "NOT_UPDATE_RANGE_COIN";
    public static final String COIN_RANGE_FLOAT = "COIN_RANGE_FLOAT";


    public static final String PETTY_SWAP_SOURCE = "PETTY_SWAP_SOURCE_";

    public static final String DAPP_ORDER_LIMIT_DOMAIN_NAME = "DAPP_ORDER_LIMIT_DOMAIN_NAME";
    public static final String DAPP_ORDER_LIMIT_DAYS = "DAPP_ORDER_LIMIT_DAYS";

    //pump tokenInfo status
    public static final String TOKEN_INFO_STATUS_WAIT_CHECK = "wait_check";
    public static final String TOKEN_INFO_STATUS_WAIT_LAUNCH = "wait_launch";
    public static final String TOKEN_INFO_STATUS_LAUNCHED = "launched";
    public static final String TOKEN_INFO_STATUS_INVALID = "invalid";
    public static final String TOKEN_INFO_STATUS_TIMEOUT = "timeout";

    //pump tokenTradeHis status
    public static final String TOKEN_TRADE_HIS_STATUS_WAIT_CHECK = "wait_check";
    public static final String TOKEN_TRADE_HIS_STATUS_CONFIRMED = "confirmed";
    public static final String TOKEN_TRADE_HIS_STATUS_INVALID = "invalid";
    public static final String TOKEN_TRADE_HIS_STATUS_TIMEOUT = "timeout";
    //pump create token bnb
    public static final String TOKEN_INFO_CREATE_BNB = "500000000000000";
    public static final String BOB_PLATFORM = "BOB";
    public static final String MASTER_PLATFORM = "MASTER";
    public static final String DEX_GAS_FEE_LIMIT = "DEX_GAS_FEE_LIMIT";

    public static final String SOL_BRIDGE_ADDRESS = "SOL_BRIDGE_ADDRESS";

    public static final String PETTY_SWAP_BRIDGER_FEE_RATE = "PETTY_SWAP_BRIDGER_FEE_RATE";
    public static final String PETTY_DEPOSIT_COIN_FEE_AMOUNT = "PETTY_DEPOSIT_COIN_FEE_AMOUNT_";

    public static final String THIRD_SERVER_WHITE_IP = "THIRD_SERVER_WHITE_IP";
    public static final String PLATFORM_SCAN_CONFIRM_LIMIT = "PLATFORM_SCAN_CONFIRM_LIMIT";

    public static final String WEB_BLACK_SUPPORT_CHAIN = "WEB_BLACK_SUPPORT_CHAIN";
    public static final String WEB_BLACK_SUPPORT_CHAIN_COINS = "WEB_BLACK_SUPPORT_CHAIN_COINS";
    public static final String WEB_BLACK_TIMEOUT = "WEB_BLACK_TIMEOUT";
    public static final String WEB_BLACK_AMT_RULE = "WEB_BLACK_AMT_RULE";
    public static final String WEB_BLACK_SUPPORT_ENABLE = "WEB_BLACK_SUPPORT_ENABLE";
    public static final String SMALL_AMT_SYMBOLS = "SMALL_AMT_SYMBOLS";
    public static final String SMALL_AMT_RANGE_LOW = "SMALL_AMT_RANGE_LOW";
    public static final String WEB_BLACK_RISK_SOURCE = "WEB_BLACK_RISK_SOURCE";
    public static final String WEB_BLACK_SUPPORT_WHITE_SOURCE = "WEB_BLACK_SUPPORT_WHITE_SOURCE";
    public static final String PLATFORM_SUB_CEX_THIRD_AMT_USDT = "PLATFORM_SUB_CEX_THIRD_AMT_USDT_";
    public static final String PLATFORM_SUB_CEX_TMP_SOURCEFLAG = "PLATFORM_SUB_CEX_TMP_SOURCEFLAG";
    public static final String PLATFORM_SUB_CEX_COIN_AMT_USDT = "PLATFORM_SUB_CEX_COIN_AMT_USDT";
    public static final String PLATFORM_SUB_CEX_SOURCE = "PLATFORM_SUB_CEX_SOURCE";
    public static final String COIN_ORDER_FREQUENCY = "COIN_ORDER_FREQUENCY";
    public static final String BTC_SOURCE_ORDER_COUNT = "BTC_SOURCE_ORDER_COUNT";
    public static final String LOCK_API_PREFIX = "LOCK_API_";
    public static final String POL_CONVERT_CONFIG = "POL_CONVERT_CONFIG";
    public static final String NEW_GET_ADDRESS_USERNO = "NEW_GET_ADDRESS_USERNO";
    public static final String USER_SWAP_ACCOUNT_DIFFERENT_DEPOSIT_COIN = "USER_SWAP_ACCOUNT_DIFFERENT_DEPOSIT_COIN";
    public static final String BLACK_SPIDER_TRANS_RISK = "BLACK_SPIDER_TRANS_RISK";
    public static final String WEB_BLACK_TIMEOUT_SOURCE = "WEB_BLACK_TIMEOUT_SOURCE";

    public static final String SOURCE_OMNI = "omni";
    public static final String SOURCE_BRIDGER = "bridger";
    public static final String SOURCE_TRONIFY = "tronify";

    public static final String SOURCE_FEE = "source_fee";
    public static final String OFFSET_FEE = "offset_fee";

    public static final String RISK_FEE = "risk_fee";
    public static final String SOURCE_SMALL_FEE_SWAP = "small_fee_swap";
    public static final String FEE = "fee";
    public static final String SLIPPAGE_FEE = "slippage_fee";
    public static final String DEDUCT_FEE_TO_USDT = "deduct_fee_to_usdt";
    public static final String DEDUCT_FEE_TO_BNB = "deduct_fee_to_bnb";
    public static final String COMPENSATION_FEE = "compensation_fee";
    public static final String COMPENSATION__USDT_FEE = "compensation_usdt_fee";

    public static final String OMNI_SAME_CURRENCY_EXCHANGE = "OMNI_SAME_CURRENCY_EXCHANGE";
    public static final String LOAN_ALLOW_COIN_CODE = "LOAN_ALLOW_COIN_CODE";// 允许借贷的币种列表
    public static final String LOAN_PERIOD = "LOAN_PERIOD";// 借贷周期
    public static final String LOAN_CONFIG = "LOAN_CONFIG_";// 借贷配置信息
    public static final String LOAN_THRESHOLD = "LOAN_THRESHOLD";// 借贷报警、平仓阈值
    public static final String REFUND_CONTRACT_SOURCE = "REFUND_CONTRACT_SOURCE";// 借贷报警、平仓阈值


    public static final String NO_ADD_ADDRESS_CHAIN = "NO_ADD_ADDRESS_CHAIN";
    public static final String EXPORT_ASSET_USERNAME = "EXPORT_ASSET_USERNAME";
    public static final String PUBLIC_NODE_REFERER = "PUBLIC_NODE_REFERER";
    public static final String ASSET_CERT_WHITE_LIST = "ASSET_CERT_WHITE_LIST";

    public static final String STAKING_REWARD_ADD = "STAKING_REWARD_ADD";
}
