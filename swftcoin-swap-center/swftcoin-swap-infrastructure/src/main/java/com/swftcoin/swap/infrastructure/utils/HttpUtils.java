package com.swftcoin.swap.infrastructure.utils;

import com.alibaba.fastjson.JSONObject;
import com.swftcoin.swap.infrastructure.utils.http.TrustAnyHostnameVerifier;
import com.swftcoin.swap.infrastructure.utils.http.TrustManagerUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

import javax.net.ssl.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 请求类
 *
 * @ClassName:HttpPost
 * @Description:
 * @author: admin
 */
public class HttpUtils {

    private static final Logger log = LoggerFactory.getLogger(HttpUtils.class);

    private static final String proxyHost = "127.0.0.1";
    private static final int proxyPort = 8787;

    /**
     * 发送https的post请求
     *
     * @param url
     * @param content
     * @param charset
     * @return
     * @throws NoSuchAlgorithmException
     * @throws KeyManagementException
     * @throws IOException
     */
    public static byte[] sendHttpsPost(String url, String content, String charset)
            throws NoSuchAlgorithmException, KeyManagementException, IOException {
        // 自定义的管理器
        X509TrustManager xtm = new TrustManagerUtil();
        TrustManager[] mytm = { xtm };
        SSLContext sc = SSLContext.getInstance("SSL");
        sc.init(null, mytm, null);

        URL console = new URL(url);
        HttpsURLConnection conn = (HttpsURLConnection) console.openConnection();
        conn.setSSLSocketFactory(sc.getSocketFactory());
        conn.setHostnameVerifier(new TrustAnyHostnameVerifier());
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        conn.connect();
        DataOutputStream out = new DataOutputStream(conn.getOutputStream());
        out.write(content.getBytes(charset));
        // 刷新、关闭
        out.flush();
        out.close();
        InputStream is = conn.getInputStream();
        if (is != null) {
            ByteArrayOutputStream outStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int len = 0;
            while ((len = is.read(buffer)) != -1) {
                outStream.write(buffer, 0, len);
            }
            is.close();
            return outStream.toByteArray();
        }
        return null;
    }

    /**
     * 发送https的get请求
     *
     * @param host 域名或者ip
     * @param port 端口
     * @param url  路径
     * @return 调用接口返回的数据
     * @throws Exception
     */
    public static String sendHttpsGet(String host, int port, String url) throws Exception {
        // 自定义的管理器
        X509TrustManager xtm = new TrustManagerUtil();
        TrustManager[] mytm = { xtm };
        // 得到上下文
        SSLContext ctx = SSLContext.getInstance("SSL");
        // 初始化
        ctx.init(null, mytm, null);
        // 获得工厂
        SSLSocketFactory factory = ctx.getSocketFactory();

        // 从工厂获得Socket连接
        Socket socket = factory.createSocket(host, port);

        // 剩下的就和普通的Socket操作一样了
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out.write("GET " + url + " HTTP/1.0\n\n");
        out.flush();
        System.out.println("start work!");
        String line;
        StringBuffer sb = new StringBuffer();
        while ((line = in.readLine()) != null) {
            sb.append(line + "\n");
        }
        out.close();
        in.close();
        return sb.toString();
    }

    /**
     * 发送Http请求.
     *
     * @param httpUrl
     * @param method  GET或者POST请求
     * @param object  json数据
     * @return
     */
    public static String sendHttp(String httpUrl, String method, JSONObject object) {
        try {
            URL url = new URL(httpUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod(method);
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

            OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8);

            writer.write(object.toString());
            writer.flush();
            writer.close();

            InputStreamReader reder = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8);

            BufferedReader breader = new BufferedReader(reder);

            String content = null;
            StringBuffer sb = new StringBuffer();
            while ((content = breader.readLine()) != null) {
                sb.append(content);
            }
            breader.close();
            reder.close();
            System.out.println("调用http接口获取的数据:" + sb.toString());

            return sb.toString();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            System.out.println("[MalformedURLException in HttpUtils class]");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("[IOException in HttpUtils class]");
        }
        return "";
    }

    /**
     * 指定内容类型.
     *
     * @param httpUrl
     * @param object
     * @param contentType
     * @return
     * @throws IOException
     */
    public static String sendHttpPost(String httpUrl, JSONObject object, String contentType) throws IOException {
        try {
            URL url = new URL(httpUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("POST");
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("Content-Type", contentType);
            connection.setRequestProperty("connection", "keep-alive");
            connection.setRequestProperty("User-Agent", "Mozilla/4.76");
            connection.setConnectTimeout(60 * 1000);
            connection.setReadTimeout(60 * 1000);

            OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8);

            writer.write(object.toString());
            writer.flush();
            writer.close();

            InputStreamReader reder = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8);

            BufferedReader breader = new BufferedReader(reder);

            String content = null;
            StringBuffer sb = new StringBuffer();
            while ((content = breader.readLine()) != null) {
                sb.append(content);
            }
            breader.close();
            reder.close();
            // System.out.println("visit http data:" + sb.toString());
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public static String sendOklinkHttpPost(String httpUrl, JSONObject object) throws IOException {
        try {
            URL url = new URL(httpUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("POST");
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("x-apiKey", "e4e2597b-8a41-4e54-ae9b-2a269ed1aa96");

            OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8);

            writer.write(object.toString());
            writer.flush();
            writer.close();

            String content = null;
            StringBuffer sb = new StringBuffer();
            sb.append(content);

            System.out.println("visit http data:" + sb.toString());
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public static String sendHttpPostStr(String httpUrl, String objStr, String contentType, int timeout)
            throws IOException {
        try {
            URL url = new URL(httpUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("POST");
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("Content-Type", contentType);
            connection.setConnectTimeout(timeout);
            connection.setReadTimeout(timeout);

            OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), "utf-8");

            writer.write(objStr);
            writer.flush();
            writer.close();

            InputStreamReader reder = new InputStreamReader(connection.getInputStream(), "utf-8");

            BufferedReader breader = new BufferedReader(reder);

            String content = null;
            StringBuffer sb = new StringBuffer();
            while ((content = breader.readLine()) != null) {
                sb.append(content);
            }
            breader.close();
            reder.close();
            // System.out.println("visit http data:" + sb.toString());
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public static String sendHttpPostStr(String httpUrl, String objStr, String contentType,
            Map<String, String> headerMap) throws IOException {
        try {
            URL url = new URL(httpUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setDoInput(true);
            connection.setRequestMethod("POST");
            connection.setUseCaches(false);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("Content-Type", contentType);
            if (!StringUtils.isEmpty(headerMap) && headerMap.size() > 0) {
                for (Map.Entry<String, String> entry : headerMap.entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            connection.setConnectTimeout(30 * 1000);
            connection.setReadTimeout(30 * 1000);

            OutputStreamWriter writer = new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8);

            writer.write(objStr);
            writer.flush();
            writer.close();

            InputStreamReader reder = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8);

            BufferedReader breader = new BufferedReader(reder);

            String content = null;
            StringBuffer sb = new StringBuffer();
            while ((content = breader.readLine()) != null) {
                sb.append(content);
            }
            breader.close();
            reder.close();
            // System.out.println("visit http data:" + sb.toString());
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public static String sendHttpPostStr(String httpUrl, String objStr, String contentType) throws IOException {
        return sendHttpPostStr(httpUrl, objStr, contentType, null);
    }

    /**
     * 请求指定的url地址，返回页面内容
     *
     * @param strURL
     * @return
     */
    public static String getHtmlResult(String strURL) {
        String temp;
        try {
            URL url = new URL(strURL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            InputStreamReader isr = new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(isr);
            StringBuffer sb = new StringBuffer();
            while ((temp = br.readLine()) != null) {
                sb.append(temp);
            }
            br.close();
            isr.close();
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 获取请求字符串
     *
     * @param params
     * @return
     */
    public static String getRequestParamString(Map<String, Object> params) {
        if (params != null && params.size() != 0) {
            StringBuilder urlParam = new StringBuilder();
            Iterator var2 = params.entrySet().iterator();

            while (var2.hasNext()) {
                Map.Entry<String, Object> entry = (Map.Entry) var2.next();
                urlParam.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
            }

            urlParam = urlParam.deleteCharAt(urlParam.length() - 1);
            return urlParam.toString();
        } else {
            return "";
        }
    }

    public static String getHttpsResult(String strURL) {
        String temp;
        try {
            // 自定义的管理器
            X509TrustManager xtm = new TrustManagerUtil();
            TrustManager[] mytm = { xtm };
            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, mytm, null);

            URL console = new URL(strURL);
            HttpsURLConnection conn = (HttpsURLConnection) console.openConnection();
            conn.setSSLSocketFactory(sc.getSocketFactory());
            conn.setHostnameVerifier(new TrustAnyHostnameVerifier());
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setConnectTimeout(20 * 1000);
            conn.setReadTimeout(20 * 1000);
            InputStreamReader isr = new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8);
            BufferedReader br = new BufferedReader(isr);
            StringBuffer sb = new StringBuffer();
            while ((temp = br.readLine()) != null) {
                sb.append(temp);
            }
            br.close();
            isr.close();
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String sendGet(String url, String param, boolean isProxy) {
        String method = "HttpUtils.sendGet";
        String result = "";
        BufferedReader in = null;
        try {
            String urlNameString = url;
            if (param != null && !("".equals(param)))
                urlNameString = url + "?" + param;
            URL realUrl = new URL(urlNameString);
            // 打开和URL之间的连接
            HttpURLConnection connection = null;
            if (isProxy) {// 使用代理模式
                @SuppressWarnings("static-access") Proxy proxy =
                        new Proxy(Proxy.Type.DIRECT.HTTP, new InetSocketAddress(proxyHost, proxyPort));
                connection = (HttpURLConnection) realUrl.openConnection(proxy);
            } else {
                connection = (HttpURLConnection) realUrl.openConnection();
            }

            // https 忽略证书验证
            if (url.startsWith("https")) {
                X509TrustManager xtm = new TrustManagerUtil();
                TrustManager[] mytm = { xtm };
                SSLContext sc = SSLContext.getInstance("SSL");
                sc.init(null, mytm, null);
                ((HttpsURLConnection) connection).setSSLSocketFactory(sc.getSocketFactory());
                ((HttpsURLConnection) connection).setHostnameVerifier(new HostnameVerifier() {
                    @Override
                    public boolean verify(String arg0, SSLSession arg1) {
                        return true;
                    }
                });
            }

            // 设置通用的请求属性
            for (Map.Entry<String, String> entry : setProperty().entrySet()) {
                connection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            System.setProperty("https.protocols", "TLSv1.2");
            // 建立连接
            connection.connect();
            // 定义 BufferedReader输入流来读取URL的响应
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK
                    || connection.getResponseCode() == HttpURLConnection.HTTP_CREATED
                    || connection.getResponseCode() == HttpURLConnection.HTTP_ACCEPTED) {
                in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            } else {
                in = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
            }
            String line;
            while ((line = in.readLine()) != null) {
                result += line;
            }
        } catch (Exception e) {
            log.error(method + " Exception,", e);
        }
        // 使用finally块来关闭输入流
        finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return result;
    }

    // 设置请求头属性
    public static Map<String, String> setProperty() {
        HashMap<String, String> pMap = new HashMap<>();
        // pMap.put("Accept-Encoding", "gzip"); //请求定义gzip,响应也是压缩包
        pMap.put("connection", "Keep-Alive");
        pMap.put("User-Agent",
                "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/41.0.2272.89 Safari/537.36");
        pMap.put("Content-Type", "application/x-www-form-urlencoded");
        return pMap;
    }

    static int MIN_ARRAY_LEN = 2;
    static int DIVIDE_INTO_PAIRS = 2;

    public static Map<String, String> parseRequestParam(String url) {
        Map<String, String> map = new HashMap<String, String>();
        //        if (!url.contains("?")) {
        //            return null;
        //        }
        //        String[] parts = url.split("\\?", DIVIDE_INTO_PAIRS);
        //        if (parts.length < MIN_ARRAY_LEN) {
        //            return null;
        //        }
        //        String parsedStr = parts[1];
        String parsedStr = url;
        if (parsedStr.contains("&")) {
            String[] multiParamObj = parsedStr.split("&");
            for (String obj : multiParamObj) {
                parseBasicParam(map, obj);
            }
            return map;
        }
        parseBasicParam(map, parsedStr);
        return map;

    }

    public static void parseBasicParam(Map<String, String> map, String str) {
        String[] paramObj = str.split("=");
        if (paramObj.length < MIN_ARRAY_LEN) {
            return;
        }
        map.put(paramObj[0], paramObj[1]);
    }
}