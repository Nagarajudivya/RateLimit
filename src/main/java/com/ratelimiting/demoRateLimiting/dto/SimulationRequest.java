package com.ratelimiting.demoRateLimiting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SimulationRequest {

    private int totalRequests;

    private int bucketCapacity;

    private int refillRate;

//    public int getTotalRequests() {
//        return totalRequests;
//    }
//
//    public void setTotalRequests(
//            int totalRequests) {
//
//        this.totalRequests = totalRequests;
//    }
//
//    public int getBucketCapacity() {
//        return bucketCapacity;
//    }
//
//    public void setBucketCapacity(
//            int bucketCapacity) {
//
//        this.bucketCapacity = bucketCapacity;
//    }
}