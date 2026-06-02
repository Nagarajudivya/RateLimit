package com.ratelimiting.demoRateLimiting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "request_logs")
public class RequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    private String ipAddress;

    private String endpoint;

    private String algorithm;

    private LocalDateTime requestTime;

    private String status;

    public RequestLog() {
    }
}