package com.swftcoin.infrastructure.common;
/**
 * Created by 郑明亮 on 2018/10/15 18:33.
 */

/**
 * <ol>
 * 2018/10/15 18:33 <br>
 *
 * </ol>
 *
 * @author 郑明亮
 * @version 1.0
 */
public class FormatConstants {
    public static final String INNER_TRANSFER_IN_TITLE_SUCCESS_CN = "内部转账转入成功";
    public static final String INNER_TRANSFER_IN_CONTENT_SUCCESS_CN = "%s账户给您转入 %s %s成功";

    public static final String INNER_TRANSFER_IN_TITLE_SUCCESS_EN = "Internal Transfer-in Successful!";
    public static final String INNER_TRANSFER_IN_CONTENT_SUCCESS_EN = "%s %s transferred in successfully from %s";

    public static final String INNER_TRANSFER_OUT_TITLE_SUCCESS_CN = "内部转账转出成功";
    public static final String INNER_TRANSFER_OUT_CONTENT_SUCCESS_CN = "账户转出 %s %s到账户 %s 成功";

    public static final String INNER_TRANSFER_OUT_TITLE_SUCCESS_EN = "Internal Transfer-out Successful!";
    public static final String INNER_TRANSFER_OUT_CONTENT_SUCCESS_EN = "%s %s transferred out successfully to %s";

    public static final String PAY_TRANSFER_IN_TITLE_SUCCESS_CN = "收款到账通知";
    public static final String PAY_TRANSFER_IN_CONTENT_SUCCESS_CN = "%s向您付款 %s %s";

    public static final String PAY_TRANSFER_IN_TITLE_SUCCESS_EN = "Payment received";
    public static final String PAY_TRANSFER_IN_CONTENT_SUCCESS_EN = "%s paid you %s %s";

    public static final String PAY_TRANSFER_OUT_TITLE_SUCCESS_CN = "付款到账通知";
    public static final String PAY_TRANSFER_OUT_CONTENT_SUCCESS_CN = "您向%s账户付款%s %s成功";

    public static final String PAY_TRANSFER_OUT_TITLE_SUCCESS_EN = "Payment confirmation";
    public static final String PAY_TRANSFER_OUT_CONTENT_SUCCESS_EN = "Your payment of %s %s to %s was successful";

    public static final String CHARGE_TITLE_SUCCESS_CN = "充币成功";
    public static final String CHARGE_CONTENT_SUCCESS_CN = "您的%s %s 充值成功";// 1000 SWFTC


    public static final String CHARGE_TITLE_SUCCESS_EN = "Deposit Successful";
    public static final String CHARGE_CONTENT_SUCCESS_EN = "%s %s deposit successful";

    public static final String WITHDRAWL_TITLE_SUCCESS_CN = "提币成功";
    public static final String WITHDRAWL_CONTENT_SUCCESS_CN = "您的%s %s 提币成功";


    public static final String WITHDRAWL_TITLE_SUCCESS_EN = "Withdrawal Successful";
    public static final String WITHDRAWL_CONTENT_SUCCESS_EN = "%s %s withdrawal successful";


    public static final String SIMPLE_TRANSFER_TITLE_SUCCESS_CN = "一键兑换成功";
    public static final String SIMPLE_TRANSFER_CONTENT_SUCCESS_CN = "您的%s %s 一键兑换成功";


    public static final String SIMPLE_TRANSFER_TITLE_SUCCESS_EN = "One-Click exchange successful!";
    public static final String SIMPLE_TRANSFER_CONTENT_SUCCESS_EN = "One-Click exchange successful for %s %s";

    public static final String ADVANCED_TRANSFER_TITLE_SUCCESS_CN = "跨链兑换成功";
    public static final String ADVANCED_TRANSFER_CONTENT_SUCCESS_CN = "您的%s %s 跨链兑换成功";

     public static final String ADVANCED_TRANSFER_TITLE_SUCCESS_EN = "Cross-Chain exchange successful!";
    public static final String ADVANCED_TRANSFER_CONTENT_SUCCESS_EN = "Cross-Chain exchange successful for %s %s";

    public static final String LIMITED_TRANSFER_TITLE_SUCCESS_CN = "限价兑换成功";
    public static final String LIMITED_TRANSFER_CONTENT_SUCCESS_CN = "您的%s %s 限价兑换成功";

    public static final String LIMITED_TRANSFER_TITLE_SUCCESS_EN = "Limit Order exchange successful!";
    public static final String LIMITED_TRANSFER_CONTENT_SUCCESS_EN = "Limit Order exchange successful for %s %s";

    public static final String RED_PACKET_RECEIVE_TITLE_SUCCESS_CN = "您的红包领取成功！";
    public static final String RED_PACKET_RECEIVE_CONTENT_SUCCESS_CN = "您的%s %s 红包已入账";

    public static final String RED_PACKET_RECEIVE_TITLE_SUCCESS_EN = "Your red packet has been received successfully!";
    public static final String RED_PACKET_RECEIVE_CONTENT_SUCCESS_EN = "Your %s %s red packet has been credited";

    public static final String RED_PACKET_RETURN_TITLE_SUCCESS_CN = "您的红包退回成功！";
    public static final String RED_PACKET_RETURN_CONTENT_SUCCESS_CN = "您的%s %s 已退回至您的账户";

    public static final String RED_PACKET_RETURN_TITLE_SUCCESS_EN = "Your red packet has been returned successfully!";
    public static final String RED_PACKET_RETURN_CONTENT_SUCCESS_EN = "Your %s %s has been returned to your account";

    public static final String PAY_RETURN_TITLE_SUCCESS_CN = "付款过期退还通知";
    public static final String PAY_RETURN_CONTENT_SUCCESS_CN = "您的%s %s 已退回至您的账户";

    public static final String PAY_RETURN_TITLE_SUCCESS_EN = "Refund of unclaimed payment";
    public static final String PAY_RETURN_CONTENT_SUCCESS_EN = "Your %s %s has been returned to your account";
    /**
     * OTC订单承兑商通知
     */
    public static final String OTC_ORDER_TITLE_CN = "【布谷鸟】OTC用户订单提醒";
    public static final String OTC_ORDER_BUY_CONTENT_CN = "您有一笔%s %s 的用户买单，订单号%s，请您及时登录SWFT平台处理用户订单";
    public static final String OTC_ORDER_SELL_CONTENT_CN = "您有一笔%s %s 的用户卖单，订单号%s，请您及时登录SWFT平台处理用户订单";
    public static final String OTC_ORDER_PAY_CONTENT_CN = "您的订单号%s用户已标记支付，请及时登录SWFT平台处理用户订单";
    
    public static final String OTC_ORDER_NOTICE_TITLE_CN = "【布谷鸟】OTC余额提醒";
    public static final String OTC_ORDER_NOTICE_CONTENT_CN = "您的%s卖单剩余额度不足人民币%s元，请您及时登录SWFT平台查看并处理订单";
    /**
     * OTC订单用户通知
     */
    public static final String OTC_ORDER_USER_BUY_TITLE_CN = "【布谷鸟】快捷买币买入成功";
    public static final String OTC_ORDER_USER_BUY_CONTENT_CN = "您的订单尾号：%s已完成。承兑商已将%s %s放行至您的账户，请前往SWFT钱包查收。";
    public static final String OTC_ORDER_USER_SELL_TITLE_CN = "【布谷鸟】快捷买币卖出通知";
    public static final String OTC_ORDER_USER_SELL_CONTENT_CN = "您的订单尾号：%s承兑商标记为已支付，请您登录收款账户确认收到此笔转账后，前往SWFT平台完成放行。";
    
}
