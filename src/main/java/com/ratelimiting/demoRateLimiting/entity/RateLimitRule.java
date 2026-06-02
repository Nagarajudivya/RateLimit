package com.ratelimiting.demoRateLimiting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "rate_limit_rules")
public class RateLimitRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ruleName;

    private String algorithm;

    private Integer limitCount;

    private Integer windowSeconds;

    public RateLimitRule() {
    }
}