package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.dto.AnalyticsResponse;
import com.ratelimiting.demoRateLimiting.repository.RequestLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private final RequestLogRepository repository;

    public AnalyticsService(
            RequestLogRepository repository) {

        this.repository = repository;
    }

    public AnalyticsResponse getAnalytics() {

        long total =
                repository.count();

        long allowed =
                repository.countByStatus(
                        "ALLOWED");

        long blocked =
                repository.countByStatus(
                        "BLOCKED");

        return new AnalyticsResponse(
                total,
                allowed,
                blocked
        );
    }
}