package com.swftcoin.swap.application.aspect;

import com.swftcoin.infrastructure.common.ResponseErrorCodeEnum;
import com.swftcoin.infrastructure.exception.BusinessException;
import com.swftcoin.swap.infrastructure.utils.DataUtils;
import com.swftcoin.swap.infrastructure.utils.IpUtils;
import com.swftcoin.swap.infrastructure.utils.RedisUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

@Aspect
@Component
@Data
@Slf4j
@Order(1)
public class RequestLimitAspect {

    private static final String REQ_TIMES1 = "REQ_TIMES1_";
    private static final String REQ_TIMES2 = "REQ_TIMES2_";
    private static final String FORBID_IP = "FORBID_IP_";
    
    @Resource
    private RedisUtil redisUtil;

    @Before("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(limit)")
    public void requestLimit(final JoinPoint joinPoint, RequestLimit limit) {
        // 获取request对象
        HttpServletRequest request = getRequestObj(joinPoint);
        if (request == null) {
            throw new BusinessException(ResponseErrorCodeEnum.LLEGAL_REQUEST);
        }
        // 请求的ip
        String ip = DataUtils.getRemoteIp(request);
        try {
            // 请求的路径
            String url = request.getRequestURL().toString();
            

            String whiteListIp = redisUtil.get("WHITE_LIST_IP");
            if(!StringUtils.isEmpty(whiteListIp)){
                List<String> list = Arrays.asList(whiteListIp.split(","));

                if(!list.contains(ip)){
                    /**
                     * 1、校验是否为禁止IP
                     */
                    if(isForbidIp(ip)){
                        String msg = "IP[" + ip + "]visit[" + url + "]forbid ip:" + ip;
                        log.warn(msg);
                        throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
                    }
                    // 10秒调用3次
                    rule1(ip, url, limit);
                    // 1分钟调用10次的
                    rule2(ip, url, limit);
                }else {
//                    log.info("WHITE LIST IP [" + ip + "]VISIT[" + url + "]");
                }
            }
        }catch (Exception e) {
            log.error(ip + " RequestLimitException Exception:", e.getMessage());
            throw e;
        }
    }
    
    /**
     * 规则1:10秒调用3次
     * @throws BusinessException
     */
    private void rule1(String ip, String url, RequestLimit limit) throws BusinessException{
        // 请求的次数记录
        String key1 = REQ_TIMES1.concat(url).concat(ip);
        /**
         * 记录请求的数量
         */
        long count1 = redisUtil.incr(key1, 1);
        if (count1 == 1) {
            redisUtil.expire(key1, Integer.valueOf(limit.time1() / 1000 + ""));
        }
        if (count1 > limit.count1()) {
            redisUtil.del(key1);
            setForbidIp(ip);
            log.warn("IP[" + ip + "]VISIT[" + url + "]BEYOND TIMES[" + limit.count1() + "]");
            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }
    }
    /**
     * 规则2:1分钟调用10次的
     * @throws BusinessException
     */
    private void rule2(String ip, String url, RequestLimit limit) throws BusinessException{
        // 请求的次数记录
        String key2 = REQ_TIMES2.concat(url).concat(ip);
        /**
         * 记录请求的数量
         */
        long count2 = redisUtil.incr(key2, 1);
        if (count2 == 1) {
            redisUtil.expire(key2, Integer.valueOf(limit.time2() / 1000 + ""));
        }
        if (count2 > limit.count2()) {
            redisUtil.del(key2);
            setForbidIp(ip);
            log.warn("IP[" + ip + "]VISIT[" + url + "]BEYOND TIMES[" + limit.count2() + "]");
            throw new BusinessException(ResponseErrorCodeEnum.REQUEST_LIMIT);
        }
    }
    
    /**
     * 验证是否为禁止访问的ip
     * @param ip 请求的ip
     * @return true-禁止访问, false-允许访问
     */
    private boolean isForbidIp(String ip){
        String forbidKey = FORBID_IP.concat(ip);
        String forbidVal = redisUtil.get(forbidKey);
        return !StringUtils.isEmpty(forbidVal);
    }
    
    /**
     * 设置禁止的IP
     * @param ip
     */
    private void setForbidIp(String ip){

        //判断 ip 不能是内网地址
        try {
            if(!IpUtils.isPublicIp(ip)){
                log.info("setForbidIp fail, the ip is inner ip, ip = {} ", ip);
                return;
            }
        } catch (UnknownHostException e) {
            log.error("setForbidIp has error ", e);
        }

        String forbidKey = FORBID_IP.concat(ip);
        redisUtil.set(forbidKey, ip,24 *2 * 60 *60);//modify by 郑明亮 2018年9月10日15:48:28 把黑名单时间设置为48小时
    }
    /**
     * 获取request对象
     * @param joinPoint
     */
    private HttpServletRequest getRequestObj(JoinPoint joinPoint){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        return request;
    }
}