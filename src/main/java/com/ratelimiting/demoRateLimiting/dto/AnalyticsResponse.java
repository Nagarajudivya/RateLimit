package com.ratelimiting.demoRateLimiting.dto;

public class AnalyticsResponse {

    private long totalRequests;
    private long allowedRequests;
    private long blockedRequests;

    public AnalyticsResponse(
            long totalRequests,
            long allowedRequests,
            long blockedRequests) {

        this.totalRequests = totalRequests;
        this.allowedRequests = allowedRequests;
        this.blockedRequests = blockedRequests;
    }

    public long getTotalRequests() {
        return totalRequests;
    }

    public long getAllowedRequests() {
        return allowedRequests;
    }

    public long getBlockedRequests() {
        return blockedRequests;
    }
}