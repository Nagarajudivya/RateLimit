package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.*;
        import com.ratelimiting.demoRateLimiting.service.SimulationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulate")
public class SimulationController {

    private final SimulationService service;

    public SimulationController(
            SimulationService service) {

        this.service = service;
    }

    @PostMapping
    public SimulationResponse simulate(

            @RequestBody
            SimulationRequest request) {

        return service.simulate(
                request);
    }
}