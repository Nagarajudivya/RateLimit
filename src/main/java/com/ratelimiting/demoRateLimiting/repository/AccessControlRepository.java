package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.AccessControl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccessControlRepository
        extends JpaRepository<AccessControl, Long> {

    AccessControl findByTypeAndValue(
            String type,
            String value);

    List<AccessControl> findByStatus(
            String status);
}