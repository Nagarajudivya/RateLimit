package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.RateLimitRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RateLimitRuleRepository
        extends JpaRepository<RateLimitRule, Long> {
}