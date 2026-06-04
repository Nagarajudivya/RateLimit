package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.AccessControl;
import com.ratelimiting.demoRateLimiting.repository.AccessControlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccessControlService {

    private final AccessControlRepository repository;

    public AccessControlService(
            AccessControlRepository repository) {

        this.repository = repository;
    }

    public AccessControl save(
            AccessControl accessControl){

        return repository.save(
                accessControl);
    }

    public List<AccessControl> getAll(){

        return repository.findAll();
    }

    public boolean isBlocked(
            String type,
            String value){

        AccessControl entry =
                repository.findByTypeAndValue(
                        type,
                        value);

        return entry != null &&
                "BLACKLIST".equals(
                        entry.getStatus());
    }

    public boolean isWhitelisted(
            String type,
            String value){

        AccessControl entry =
                repository.findByTypeAndValue(
                        type,
                        value);

        return entry != null &&
                "WHITELIST".equals(
                        entry.getStatus());
    }
}