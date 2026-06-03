package com.ratelimiting.demoRateLimiting.dto;

public class AssignRuleRequest {

    private String userId;
    private Long ruleId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Long getRuleId() {
        return ruleId;
    }

    public void setRuleId(Long ruleId) {
        this.ruleId = ruleId;
    }
}