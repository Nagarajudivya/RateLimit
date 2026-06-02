package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.algorithms.TokenBucket;
import com.ratelimiting.demoRateLimiting.algorithms.TokenBucketService;
import com.ratelimiting.demoRateLimiting.dto.*;
import org.springframework.stereotype.Service;

@Service
public class SimulationService {

    private final TokenBucketService tokenBucket;

    public SimulationService(
            TokenBucketService tokenBucket) {

        this.tokenBucket = tokenBucket;
    }

    public SimulationResponse simulate(
            SimulationRequest request) {

        int allowed = 0;

        int blocked = 0;

//        int[] tokens = {
//                request.getBucketCapacity()
//        };

        TokenBucket bucket =
                new TokenBucket(
                        request.getBucketCapacity(),
                        request.getRefillRate()
                );

        for(int i=0;
            i<request.getTotalRequests();
            i++) {

            if(bucket.allowRequest()) {

                allowed++;

            } else {

                blocked++;
            }
        }

        return new SimulationResponse(
                allowed,
                blocked
        );
    }
}