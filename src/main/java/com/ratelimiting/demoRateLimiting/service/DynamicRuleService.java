package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
import com.ratelimiting.demoRateLimiting.repository.UserRuleMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class DynamicRuleService {

    private final UserRuleMappingRepository repository;

    public DynamicRuleService(
            UserRuleMappingRepository repository) {

        this.repository = repository;
    }

    public UserRuleMapping getRule(
            String userId) {

        return repository.findByUserId(
                userId);
    }
}