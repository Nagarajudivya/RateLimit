package com.ratelimiting.demoRateLimiting.algorithms;

import org.springframework.data.redis.core.*;
        import org.springframework.stereotype.Service;

@Service
public class RedisTokenBucketService {

    private final RedisTemplate<String,String>
            redisTemplate;

    public RedisTokenBucketService(
            RedisTemplate<String,String>
                    redisTemplate) {

        this.redisTemplate = redisTemplate;
    }

    public boolean allowRequest(
            String userId,
            long capacity) {

        String key =
                "bucket:" + userId;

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