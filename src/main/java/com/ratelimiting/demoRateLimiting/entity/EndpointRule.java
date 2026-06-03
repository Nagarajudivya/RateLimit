package com.ratelimiting.demoRateLimiting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="endpoint_rules")
public class EndpointRule {

    @Id
    @GeneratedValue(strategy =
            GenerationType.IDENTITY)
    private Long id;

    private String endpoint;

    private int limitCount;

    private int windowSeconds;

    private String algorithm;

}