package com.zhiguang.common.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisRateLimiter {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 限流检查
     * @param key 限流键
     * @param limit 限制次数
     * @param window 时间窗口
     * @param timeUnit 时间单位
     * @return 是否允许访问
     */
    public boolean tryAcquire(String key, int limit, long window, TimeUnit timeUnit) {
        String redisKey = "rate_limit:" + key;
        Long current = redisTemplate.opsForValue().increment(redisKey);
        if (current == 1) {
            redisTemplate.expire(redisKey, window, timeUnit);
        }
        return current <= limit;
    }
}
