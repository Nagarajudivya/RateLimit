package com.ratelimiting.demoRateLimiting.algorithms;

import org.springframework.stereotype.Service;

@Service
public class TokenBucketService {

    public boolean allowRequest(
            int[] currentTokens) {

        if(currentTokens[0] > 0) {

            currentTokens[0]--;

            return true;
        }

        return false;
    }
}