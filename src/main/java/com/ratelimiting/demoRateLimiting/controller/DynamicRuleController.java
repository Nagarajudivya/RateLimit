//package com.ratelimiting.demoRateLimiting.controller;
//
//import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
//import com.ratelimiting.demoRateLimiting.service.DynamicRuleService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/rules")
//public class DynamicRuleController {
//
//    private final DynamicRuleService service;
//
//    public DynamicRuleController(
//            DynamicRuleService service) {
//
//        this.service = service;
//    }
//
//    @GetMapping("/{userId}")
//    public UserRuleMapping getRule(
//            @PathVariable String userId) {
//
//        return service.getRule(
//                userId);
//    }
//}


package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.AssignRuleRequest;
import com.ratelimiting.demoRateLimiting.entity.RateLimitRule;
import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
import com.ratelimiting.demoRateLimiting.service.DynamicRuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dynamic-rules")
public class DynamicRuleController {

    private final DynamicRuleService service;

    public DynamicRuleController(
            DynamicRuleService service) {

        this.service = service;
    }

//    @GetMapping
//    public List<RateLimitRule> getAllRules() {
//
//        return service.getAllRules();
//    }

//    @PostMapping
//    public RateLimitRule createRule(
//            @RequestBody RateLimitRule rule) {
//
//        return service.createRule(rule);
//    }

    @PostMapping("/assign")
    public UserRuleMapping assignRule(
            @RequestBody AssignRuleRequest request) {

        return service.assignRule(
                request.getUserId(),
                request.getRuleId());
    }

    @GetMapping("/{userId}")
    public UserRuleMapping getUserRule(
            @PathVariable String userId) {

        return service.getRule(userId);
    }
}