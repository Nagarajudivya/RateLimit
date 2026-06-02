package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import com.ratelimiting.demoRateLimiting.repository.RequestLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RequestLogService {

    private final RequestLogRepository repository;

    public RequestLogService(
            RequestLogRepository repository) {

        this.repository = repository;
    }

    public void saveLog(
            String userId,
            String ip,
            String endpoint,
            String algorithm,
            String status) {

        RequestLog log =
                new RequestLog();

        log.setUserId(userId);
        log.setIpAddress(ip);
        log.setEndpoint(endpoint);
        log.setAlgorithm(algorithm);
        log.setRequestTime(
                LocalDateTime.now());
        log.setStatus(status);

        repository.save(log);
    }

    public List<RequestLog> getAllLogs() {

        return repository.findAll();
    }
}