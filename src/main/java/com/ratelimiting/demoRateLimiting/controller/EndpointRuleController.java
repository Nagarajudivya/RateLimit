package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.entity.EndpointRule;
import com.ratelimiting.demoRateLimiting.service.EndpointRuleService;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/endpoint-rules")
public class EndpointRuleController {

    private final EndpointRuleService service;

    public EndpointRuleController(
            EndpointRuleService service) {

        this.service = service;
    }

    @PostMapping
    public EndpointRule create(
            @RequestBody EndpointRule rule){

        return service.save(rule);
    }

    @GetMapping
    public List<EndpointRule> getAll(){

        return service.getAll();
    }
}