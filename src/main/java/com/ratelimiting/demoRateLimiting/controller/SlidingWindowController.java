package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.algorithms.SlidingWindowService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sliding")
public class SlidingWindowController {

    private final SlidingWindowService
            service;

    public SlidingWindowController(
            SlidingWindowService service) {

        this.service = service;
    }

    @GetMapping("/{userId}")
    public String check(
            @PathVariable String userId){

        boolean allowed =
                service.allowRequest(
                        userId,
                        5,
                        60
                );

        return allowed ?
                "ALLOWED" :
                "BLOCKED";
    }
}