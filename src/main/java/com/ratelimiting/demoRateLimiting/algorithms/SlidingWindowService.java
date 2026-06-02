package com.ratelimiting.demoRateLimiting.algorithms;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SlidingWindowService {

    private final RedisTemplate<String,String>
            redisTemplate;

    public SlidingWindowService(
            RedisTemplate<String,String>
                    redisTemplate) {

        this.redisTemplate = redisTemplate;
    }

    public boolean allowRequest(
            String userId,
            long limit,
            long windowSeconds) {

        String key =
                "sliding:user:" + userId;

        long now =
                Instant.now()
                        .getEpochSecond();

        long windowStart =
                now - windowSeconds;

        redisTemplate.opsForZSet()
                .removeRangeByScore(
                        key,
                        0,
                        windowStart
                );

        Long count =
                redisTemplate.opsForZSet()
                        .count(
                                key,
                                windowStart,
                                now
                        );

        if(count != null
                && count >= limit) {

            return false;
        }

        redisTemplate.opsForZSet()
                .add(
                        key,
                        String.valueOf(now),
                        now
                );

        return true;
    }
}