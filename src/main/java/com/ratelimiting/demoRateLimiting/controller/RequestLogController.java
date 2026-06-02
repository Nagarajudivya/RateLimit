package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.entity.RequestLog;
import com.ratelimiting.demoRateLimiting.service.RequestLogService;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class RequestLogController {

    private final RequestLogService service;

    public RequestLogController(
            RequestLogService service) {

        this.service = service;
    }

    @GetMapping
    public List<RequestLog> getLogs() {

        return service.getAllLogs();
    }
}