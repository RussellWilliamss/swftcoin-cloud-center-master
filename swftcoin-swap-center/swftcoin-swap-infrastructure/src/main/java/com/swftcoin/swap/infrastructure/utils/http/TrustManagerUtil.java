package com.swftcoin.swap.infrastructure.utils.http;

import javax.net.ssl.X509TrustManager;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/**
 * 
 * @author hbc
 *
 */
public class TrustManagerUtil implements X509TrustManager {
    public TrustManagerUtil() {
        // 这里可以进行证书的初始化操作
    }

    // 检查客户端的可信任状态
    public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
        System.out.println("检查客户端的可信任状态...");
    }

    // 检查服务器的可信任状态
    public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
        System.out.println("检查服务器的可信任状态");
    }

    // 返回接受的发行商数组
    public X509Certificate[] getAcceptedIssuers() {
        System.out.println("获取接受的发行商数组...");
        return null;
    }
}