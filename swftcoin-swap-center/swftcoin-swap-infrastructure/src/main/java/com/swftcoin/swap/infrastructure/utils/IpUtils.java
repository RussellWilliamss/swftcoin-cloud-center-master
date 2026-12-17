package com.swftcoin.swap.infrastructure.utils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.maxmind.geoip2.DatabaseReader;
import com.maxmind.geoip2.model.CityResponse;
import com.swftcoin.infrastructure.common.RedisKeyContants;
import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import lombok.SneakyThrows;
import org.springframework.util.StringUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IpUtils {

//    private static LookupService geoIp = null;


    private static DatabaseReader reader = null;
    // 正则表达式：用于验证 IPv4 地址格式
    private static final String IPV4_PATTERN = "^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";

    // 正则表达式：用于验证 IPv6 地址格式
    private static final String IPV6_PATTERN = "^([0-9a-fA-F]{1,4}:){7}([0-9a-fA-F]{1,4}|:)$";
    /**
     * 限制 ip 访问
     *
     * @return
     * @throws IOException
     */
    @SneakyThrows
    public static void checkBlackCountryIp(String ip, ManagerUtils managerUtils) throws IOException{

        String ips = DataUtils.getConfig("WHITE_IP", managerUtils);
        if(ObjectUtil.isEmpty(ips) || !Arrays.asList(ips.split(",")).contains(ip)){

            DatabaseReader reader = getGeoIpReader();
            InetAddress ipAddress = InetAddress.getByName(ip);
            String code = reader.city(ipAddress).getCountry().getIsoCode();

            String country = DataUtils.getConfig("REGIEST_DENY_COUNTRY_CODE", managerUtils);
            Optional.ofNullable(country)
                    .ifPresent(x -> {
                        List<String> countryList = Arrays.asList(x.split(","));
                        if(countryList.contains(code)){

                            throw new BusinessException(ResponseErrorCodeEnum.NO_SUPPORT_COUNTRY);
                        }
                    });
        }
    }


    private static DatabaseReader getGeoIpReader() throws IOException {

        if (reader == null) {
            File database = new File(ServiceUtilMS.getManagerUtils().getApplicationUtils().getDbfile2());
            reader = new DatabaseReader.Builder(database).build();
        }
        return reader;
    }
    /** * 百度接口
     * 通过用户ip获取用户所在地
     * @param strIP
     * @return
     */
    public static String getAddressByBD2(String strIP) {
        try {
            URL url = new URL("http://opendata.baidu.com/api.php?query=" +
             strIP+"&co=&resource_id=6006&t=1433920989928&ie=utf8&oe=utf-8&format=json");
            URLConnection conn = url.openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
            String line = null;
            StringBuffer result = new StringBuffer();
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
            reader.close();
            JSONObject jsStr = new JSONObject(result.toString());
            JSONArray jsData = (JSONArray) jsStr.get("data");
            JSONObject data= (JSONObject) jsData.get(0);//位置
            String str=(String) data.get("location");
            if(str.contains("移动")){
                int i = str.indexOf("移动");
                str=str.substring(0, i);
            }
            if(str.contains("联通")){
                int i = str.indexOf("联通");
                str=str.substring(0, i);
            }
            if(str.contains("电信")){
                int i = str.indexOf("电信");
                str=str.substring(0, i);
            }
            return str;
        } catch (IOException e) {
            return "读取失败";
        }
    }


    public static String getCountryCode(String ip) {
        String result = "--";
        try {
            DatabaseReader reader = getGeoIpReader();
            InetAddress ipAddress = InetAddress.getByName(ip);
            CityResponse response = reader.city(ipAddress);
            com.maxmind.geoip2.record.Country country = response.getCountry();
            result = country.getIsoCode();
        } catch (Exception e) {

        }
        return result;
    }


    /**
     * IP白名单
     * @param managerUtils
     * @return
     */
    public static List<String> whiteCountryIp(ManagerUtils managerUtils) {
        List<String> result = new ArrayList<String>();
        String configVal = DataUtils.getConfig(RedisKeyContants.WHITE_COUNTRY_IP, managerUtils);
        if (!StringUtils.isEmpty(configVal)) {
            result = Arrays.asList(configVal.split(","));
        }
        return result;
    }

    /**
     * 阻止充币访问的国家代码
     * @param managerUtils
     * @return
     */
    public static List<String> cbDenyCountryCode(ManagerUtils managerUtils) {
        List<String> result = new ArrayList<String>();
        String configVal = DataUtils.getConfig(RedisKeyContants.CB_DENY_COUNTRY_CODE, managerUtils);
        if (!StringUtils.isEmpty(configVal)) {
            result = Arrays.asList(configVal.split(","));
        }
        return result;
    }

    /**
     * 账号白名单
     * @param managerUtils
     * @return
     */
    public static List<String> whiteCountryUser(ManagerUtils managerUtils) {
        List<String> result = new ArrayList<String>();
        String configVal = DataUtils.getConfig(RedisKeyContants.WHITE_COUNTRY_USERS, managerUtils);
        if (!StringUtils.isEmpty(configVal)) {
            result = Arrays.asList(configVal.split(","));
        }
        return result;
    }



    // 判断是否为内网ip
    public static boolean isPublicIp(String ip) throws UnknownHostException {
//        return ip.startsWith("127.") || ip.startsWith("10.") || ip.startsWith("192.168.")
//                || ip.startsWith("172.16.") || ip.startsWith("172.17.") || ip.startsWith("172.18.") || ip.startsWith("172.19.")
//                || ip.startsWith("172.20.") || ip.startsWith("172.21.") || ip.startsWith("172.22.") || ip.startsWith("172.23.")
//                || ip.startsWith("172.24.") || ip.startsWith("172.25.") || ip.startsWith("172.26.") || ip.startsWith("172.27.")
//                || ip.startsWith("172.28.") || ip.startsWith("172.29.") || ip.startsWith("172.30.") || ip.startsWith("172.31.");
        InetAddress inetAddress = InetAddress.getByName(ip);
        byte[] address = inetAddress.getAddress();

        // IPv4 地址判断
        if (address.length == 4) {
            // 获取地址的前三个字节进行判断
            int firstByte = address[0] & 0xFF;
            int secondByte = address[1] & 0xFF;

            // 判断是否属于私有地址范围
            if ((firstByte == 10) ||  // 10.0.0.0/8
                    (firstByte == 172 && secondByte >= 16 && secondByte <= 31) ||  // 172.16.0.0/12
                    (firstByte == 192 && secondByte == 168) ||  // 192.168.0.0/16
                    (firstByte == 169 && secondByte == 254)) {  // 169.254.0.0/16 (APIPA)

                return false;  // 内网地址
            }

            // 判断是否是回环地址
            if (firstByte == 127) {
                return false;  // 回环地址
            }

            // 判断是否是多播地址
            if (firstByte >= 224 && firstByte <= 239) {
                return false;  // 多播地址
            }

            // 判断是否是广播地址
            if (address[0] == (byte) 255) {
                return false;  // 广播地址
            }

            // 判断是否是链接本地地址（IPv4）
            if (firstByte == 169 && secondByte == 254) {
                return false;  // 链接本地地址
            }

            // 判断是否是保留地址
            if (firstByte == 0 || firstByte == 240) {
                return false;  // 保留地址
            }

            return true;  // 公网地址
        }

        // 处理 IPv6 地址（可以根据需要进行扩展）
        // 对于 IPv6 地址，如果它在链路本地地址或唯一本地地址范围内，返回 false
        if (address.length == 16) {
            // 链接本地地址（Link-Local）
            if ((address[0] & 0xFF) == 0xFE && (address[1] & 0xFF) == 0x80) {
                return false;  // 链接本地地址
            }

            // 唯一本地地址（Unique Local Address）
            if ((address[0] & 0xFF) == 0xFD) {
                return false;  // 唯一本地地址
            }

            return true;  // 公网地址
        }

        return false;  // 无效地址
    }

    // 判断是否为cf ip
    public static boolean isCfIP(String ip) throws UnknownHostException {
        boolean isInRange = false;
        List<String> cidrList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getIpProxyCF();
        for (String cidr : cidrList) {
            if (IpUtils.isIpInCidr(ip, cidr)) {
                isInRange = true;
                break;
            }
        }
        return isInRange;
    }

    // 判断是否ali ip
    public static boolean isAliYunIP(String ip) throws UnknownHostException {
        boolean isInRange = false;
        List<String> cidrList = ServiceUtilMS.getManagerUtils().getApplicationUtils().getIpProxyALIYUN();
        for (String cidr : cidrList) {
            if (IpUtils.isIpInCidr(ip, cidr)) {
                isInRange = true;
                break;
            }
        }
        return isInRange;
    }

    public static boolean isIpInCidr(String ip, String cidr) throws UnknownHostException {
        String[] parts = cidr.split("/");
        String cidrIp = parts[0];
        int prefixLength = Integer.parseInt(parts[1]);

        InetAddress ipAddress = InetAddress.getByName(ip);
        InetAddress networkAddress = InetAddress.getByName(cidrIp);

        // 通过检查 IP 地址字符串格式来判断 IPv4 或 IPv6
        if (isValidIPv6(ip)) {
            byte[] ipBytes = ipAddress.getAddress();
            byte[] networkBytes = networkAddress.getAddress();
            // 将字节数组转换为 BigInteger（用于处理 IPv6 长度）
            BigInteger ipBigInt = new BigInteger(1, ipBytes);
            BigInteger networkBigInt = new BigInteger(1, networkBytes);
            // 创建掩码（以 prefixLength 位为前缀）
            BigInteger mask = BigInteger.valueOf(2).pow(128 - prefixLength).subtract(BigInteger.ONE);
            BigInteger maskComplement = BigInteger.valueOf(2).pow(128).subtract(BigInteger.ONE).subtract(mask);

            // 使用掩码对比 IP 地址和网络地址
            return (ipBigInt.and(maskComplement).equals(networkBigInt.and(maskComplement)));
        } else if (isValidIPv4(ip)) {
            byte[] ipBytes = ipAddress.getAddress();
            byte[] networkBytes = networkAddress.getAddress();

            int mask = 0xFFFFFFFF << (32 - prefixLength);
            int ipInt = byteArrayToInt(ipBytes);
            int networkInt = byteArrayToInt(networkBytes);

            return (ipInt & mask) == (networkInt & mask);
        } else {
            return false;
        }
    }

    // 校验 IPv4 地址格式
    public static boolean isValidIPv4(String ip) {
        Pattern pattern = Pattern.compile(IPV4_PATTERN);
        Matcher matcher = pattern.matcher(ip);
        return matcher.matches();
    }

    // 校验 IPv6 地址格式
    public static boolean isValidIPv6(String ip) {
        Pattern pattern = Pattern.compile(IPV6_PATTERN);
        Matcher matcher = pattern.matcher(ip);
        return matcher.matches();
    }

    private static int byteArrayToInt(byte[] bytes) {
        int result = 0;
        for (int i = 0; i < bytes.length; i++) {
            result |= ((bytes[i] & 0xFF) << (8 * (3 - i)));
        }
        return result;
    }
}
