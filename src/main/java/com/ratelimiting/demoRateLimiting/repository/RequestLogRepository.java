package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RequestLogRepository
        extends JpaRepository<RequestLog,Long> {

    @Query("""
SELECT COUNT(r)
FROM RequestLog r
""")
    long getTotalRequests();

    @Query("""
SELECT COUNT(r)
FROM RequestLog r
WHERE r.status='ALLOWED'
""")
    long getAllowedRequests();

    @Query("""
SELECT COUNT(r)
FROM RequestLog r
WHERE r.status='BLOCKED'
""")
    long getBlockedRequests();


    long countByStatus(String status);
}