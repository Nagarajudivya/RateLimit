package com.ratelimiting.demoRateLimiting.algorithms;

public class TokenBucket {

    private final long capacity;

    private final long refillRate;

    private double tokens;

    private long lastRefillTime;

    public TokenBucket(
            long capacity,
            long refillRate) {

        this.capacity = capacity;
        this.refillRate = refillRate;

        this.tokens = capacity;

        this.lastRefillTime =
                System.currentTimeMillis();
    }

    public synchronized boolean allowRequest() {

        refill();

        if(tokens >= 1) {

            tokens--;

            return true;
        }

        return false;
    }

    private void refill() {

        long now =
                System.currentTimeMillis();

        long elapsed =
                now - lastRefillTime;

        double newTokens =
                (elapsed / 1000.0)
                        * refillRate;

        tokens =
                Math.min(
                        capacity,
                        tokens + newTokens
                );

        lastRefillTime = now;
    }

    public double getTokens() {
        return tokens;
    }
}