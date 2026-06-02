package com.ratelimiting.demoRateLimiting.repository;

import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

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

    @Query("""
SELECT r.userId,
COUNT(r)
FROM RequestLog r
GROUP BY r.userId
ORDER BY COUNT(r) DESC
""")
    List<Object[]> getTopUsers();

    @Query("""
SELECT r.ipAddress,
COUNT(r)
FROM RequestLog r
GROUP BY r.ipAddress
ORDER BY COUNT(r) DESC
""")
    List<Object[]> getTopIps();


    @Query("""
SELECT r.algorithm,
COUNT(r)
FROM RequestLog r
GROUP BY r.algorithm
ORDER BY COUNT(r) DESC
""")
    List<Object[]> getAlgorithmUsage();


    List<RequestLog>
    findTop10ByOrderByRequestTimeDesc();
}