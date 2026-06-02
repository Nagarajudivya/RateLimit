package com.ratelimiting.demoRateLimiting.dto;

public class SimulationResponse {

    private int allowed;

    private int blocked;

    public SimulationResponse(
            int allowed,
            int blocked) {

        this.allowed = allowed;
        this.blocked = blocked;
    }

    public int getAllowed() {
        return allowed;
    }

    public int getBlocked() {
        return blocked;
    }
}