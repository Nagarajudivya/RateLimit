package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.entity.AccessControl;
import com.ratelimiting.demoRateLimiting.service.AccessControlService;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/access-control")
public class AccessControlController {

    private final AccessControlService service;

    public AccessControlController(
            AccessControlService service) {

        this.service = service;
    }

    @PostMapping
    public AccessControl create(
            @RequestBody AccessControl entry){

        return service.save(entry);
    }

    @GetMapping
    public List<AccessControl> getAll(){

        return service.getAll();
    }
}