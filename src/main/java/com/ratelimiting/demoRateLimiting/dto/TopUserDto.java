package com.ratelimiting.demoRateLimiting.dto;

public class TopUserDto {

    private String userId;

    private Long requestCount;

    public TopUserDto(
            String userId,
            Long requestCount) {

        this.userId = userId;
        this.requestCount = requestCount;
    }

    public String getUserId() {
        return userId;
    }

    public Long getRequestCount() {
        return requestCount;
    }
}