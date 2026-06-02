package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.RateLimitRule;
import com.ratelimiting.demoRateLimiting.repository.RateLimitRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RateLimitRuleService {

    private final RateLimitRuleRepository repository;

    public RateLimitRuleService(
            RateLimitRuleRepository repository) {

        this.repository = repository;
    }

    public RateLimitRule saveRule(
            RateLimitRule rule) {

        return repository.save(rule);
    }

    public List<RateLimitRule> getAllRules() {

        return repository.findAll();
    }
}