//package com.ratelimiting.demoRateLimiting.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "rate_limit_rules")
//public class RateLimitRule {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String ruleName;
//
//    public RateLimitRule() {
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public String getRuleName() {
//        return ruleName;
//    }
//
//    public void setRuleName(String ruleName) {
//        this.ruleName = ruleName;
//    }
//}


package com.ratelimiting.demoRateLimiting.entity;

import jakarta.persistence.*;

@Entity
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

    public Long getId() {
        return id;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public Integer getLimitCount() {
        return limitCount;
    }

    public void setLimitCount(Integer limitCount) {
        this.limitCount = limitCount;
    }

    public Integer getWindowSeconds() {
        return windowSeconds;
    }

    public void setWindowSeconds(Integer windowSeconds) {
        this.windowSeconds = windowSeconds;
    }
}