package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRuleMappingRepository
        extends JpaRepository<UserRuleMapping, Long> {

    UserRuleMapping findByUserId(
            String userId);
}