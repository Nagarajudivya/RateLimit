package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.algorithms.RedisTokenBucketService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rate-limit")
public class RateLimiterController {

    private final RedisTokenBucketService service;

    public RateLimiterController(
            RedisTokenBucketService service) {

        this.service = service;
    }

    @GetMapping("/{userId}")
    public String check(
            @PathVariable String userId){

        boolean allowed =
                service.allowRequest(
                        userId,
                        10);

        return allowed ?
                "ALLOWED" :
                "BLOCKED";
    }
}