package com.ratelimiting.demoRateLimiting.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class IpRateLimitService {

    private final RedisTemplate<String,String>
            redisTemplate;

    public IpRateLimitService(
            RedisTemplate<String,String>
                    redisTemplate) {

        this.redisTemplate = redisTemplate;
    }

    public boolean allowIpRequest(
            String ipAddress,
            long capacity) {

        String key =
                "bucket:ip:" + ipAddress;

        Object value =
                redisTemplate.opsForValue()
                        .get(key);

        long tokens;

        if(value == null){

            tokens = capacity;

        }else{

            tokens =
                    Long.parseLong(
                            value.toString());
        }

        if(tokens > 0){

            tokens--;

            redisTemplate.opsForValue()
                    .set(key, String.valueOf(tokens));
//            redisTemplate.opsForValue()
//                    .set(key,tokens);

            return true;
        }

        return false;
    }
}