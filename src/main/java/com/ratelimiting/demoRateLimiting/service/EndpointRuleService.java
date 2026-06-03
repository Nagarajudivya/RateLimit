package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.EndpointRule;
import com.ratelimiting.demoRateLimiting.repository.EndpointRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EndpointRuleService {

    private final EndpointRuleRepository repository;

    public EndpointRuleService(
            EndpointRuleRepository repository) {

        this.repository = repository;
    }

    public EndpointRule save(
            EndpointRule rule){

        return repository.save(rule);
    }

    public List<EndpointRule> getAll(){

        return repository.findAll();
    }

    public EndpointRule getByEndpoint(
            String endpoint){

        return repository.findByEndpoint(
                endpoint);
    }
}