package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.algorithms.SlidingWindowService;
import com.ratelimiting.demoRateLimiting.service.RequestLogService;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/sliding")
public class SlidingWindowController {

    private final SlidingWindowService service;
    private final RequestLogService requestLogService;

    public SlidingWindowController(
            SlidingWindowService service, RequestLogService requestLogService) {

        this.service = service;
        this.requestLogService = requestLogService;
    }

    @GetMapping("/{userId}")
    public String check(
            @PathVariable String userId, HttpServletRequest request){

        boolean allowed =
                service.allowRequest(
                        userId,
                        5,
                        60
                );

        requestLogService.saveLog(
                userId,
                request.getRemoteAddr(),
                "/api/sliding/" + userId,
                "SLIDING_WINDOW",
                allowed ?
                        "ALLOWED" :
                        "BLOCKED"
        );

        return allowed ?
                "ALLOWED" :
                "BLOCKED";
    }
}