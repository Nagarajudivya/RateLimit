package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.AnalyticsResponse;
import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import com.ratelimiting.demoRateLimiting.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService service;

    public AnalyticsController(
            AnalyticsService service) {

        this.service = service;
    }

    @GetMapping
    public AnalyticsResponse getAnalytics() {

        return service.getAnalytics();
    }

    @GetMapping("/top-users")
    public List<Object[]> topUsers(){

        return service.getTopUsers();
    }

    @GetMapping("/top-ips")
    public List<Object[]> topIps(){

        return service.getTopIps();
    }

    @GetMapping("/algorithms")
    public List<Object[]> algorithms(){

        return service.getAlgorithmUsage();
    }

    @GetMapping("/recent")
    public List<RequestLog>
    recentRequests(){

        return service
                .getRecentRequests();
    }
}