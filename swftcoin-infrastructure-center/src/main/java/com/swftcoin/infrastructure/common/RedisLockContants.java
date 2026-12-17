package com.swftcoin.infrastructure.common;

public class RedisLockContants {
    public static final Integer REDIS_LOCK_TIME = 3;
    // 分布式锁
    public static final String REDIS_LOCK_DEPLOY_GOOGLE_CODE = "lock:swftcoin_system_center_deploy_google_code:";
    public static final String REDIS_LOCK_UPDATE_GA = "lock:swftcoin_system_center_update_ga:";
}
