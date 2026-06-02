package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.entity.RateLimitRule;
import com.ratelimiting.demoRateLimiting.service.RateLimitRuleService;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/rules")
public class RateLimitRuleController {

    private final RateLimitRuleService service;

    public RateLimitRuleController(
            RateLimitRuleService service) {

        this.service = service;
    }

    @PostMapping
    public RateLimitRule saveRule(
            @RequestBody RateLimitRule rule) {

        return service.saveRule(rule);
    }

    @GetMapping
    public List<RateLimitRule> getAllRules() {

        return service.getAllRules();
    }
}