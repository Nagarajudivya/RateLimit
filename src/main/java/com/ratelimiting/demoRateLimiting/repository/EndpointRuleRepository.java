package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.EndpointRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EndpointRuleRepository
        extends JpaRepository<EndpointRule,Long> {

    EndpointRule findByEndpoint(
            String endpoint);
}