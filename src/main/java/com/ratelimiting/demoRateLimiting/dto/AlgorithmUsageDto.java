package com.ratelimiting.demoRateLimiting.dto;

public class AlgorithmUsageDto {

    private String algorithm;

    private Long requestCount;

    public AlgorithmUsageDto(
            String algorithm,
            Long requestCount) {

        this.algorithm = algorithm;
        this.requestCount = requestCount;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public Long getRequestCount() {
        return requestCount;
    }
}