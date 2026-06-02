package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.AnalyticsResponse;
import com.ratelimiting.demoRateLimiting.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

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
}