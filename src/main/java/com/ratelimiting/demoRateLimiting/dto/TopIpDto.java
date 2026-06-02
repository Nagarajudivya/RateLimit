package com.ratelimiting.demoRateLimiting.dto;

public class TopIpDto {

    private String ipAddress;

    private Long requestCount;

    public TopIpDto(
            String ipAddress,
            Long requestCount) {

        this.ipAddress = ipAddress;
        this.requestCount = requestCount;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public Long getRequestCount() {
        return requestCount;
    }
}