package com.ratelimiting.demoRateLimiting.websocket;

import org.springframework.stereotype.Service;

@Service
public class TrafficEventService {

    private final TrafficWebSocketHandler
            handler;

    public TrafficEventService(
            TrafficWebSocketHandler handler) {

        this.handler = handler;
    }

    public void sendTrafficEvent(
            String message){

        handler.broadcast(
                message);
    }
}