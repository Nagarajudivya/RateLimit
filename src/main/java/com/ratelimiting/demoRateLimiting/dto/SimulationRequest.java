package com.ratelimiting.demoRateLimiting.dto;

public class SimulationRequest {

    private int totalRequests;

    private int bucketCapacity;

    public int getTotalRequests() {
        return totalRequests;
    }

    public void setTotalRequests(
            int totalRequests) {

        this.totalRequests = totalRequests;
    }

    public int getBucketCapacity() {
        return bucketCapacity;
    }

    public void setBucketCapacity(
            int bucketCapacity) {

        this.bucketCapacity = bucketCapacity;
    }
}