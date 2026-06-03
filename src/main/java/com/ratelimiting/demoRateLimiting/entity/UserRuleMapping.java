package com.ratelimiting.demoRateLimiting.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_rule_mapping")
public class UserRuleMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    @ManyToOne
    @JoinColumn(name = "rule_id")
    private RateLimitRule rule;

    public Long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public RateLimitRule getRule() {
        return rule;
    }

    public void setRule(RateLimitRule rule) {
        this.rule = rule;
    }
}