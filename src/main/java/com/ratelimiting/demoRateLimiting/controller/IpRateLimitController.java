package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.RateLimitResponse;
import com.ratelimiting.demoRateLimiting.service.IpRateLimitService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ip-limit")
public class IpRateLimitController {

    private final IpRateLimitService
            service;

    public IpRateLimitController(
            IpRateLimitService service) {

        this.service = service;
    }

    @GetMapping
    public RateLimitResponse check(
            HttpServletRequest request){

        String ip =
                request.getRemoteAddr();

        boolean allowed =
                service.allowIpRequest(
                        ip,
                        5
                );

        return new RateLimitResponse(
                allowed,
                allowed ?
                        "IP Request Allowed" :
                        "IP Limit Exceeded"
        );
    }
}