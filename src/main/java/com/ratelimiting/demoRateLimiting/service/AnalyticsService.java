package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.dto.AnalyticsResponse;
import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import com.ratelimiting.demoRateLimiting.repository.RequestLogRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnalyticsService {

    private final RequestLogRepository repository;

    public AnalyticsService(
            RequestLogRepository repository) {

        this.repository = repository;
    }

    public List<Object[]> getTopUsers(){

        return repository.getTopUsers();
    }

    public List<Object[]> getTopIps(){

        return repository.getTopIps();
    }

    public List<Object[]> getAlgorithmUsage(){

        return repository.getAlgorithmUsage();
    }

    public List<RequestLog>
    getRecentRequests(){

        return repository
                .findTop10ByOrderByRequestTimeDesc();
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