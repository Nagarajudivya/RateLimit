package com.ratelimiting.demoRateLimiting.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocket
public class WebSocketConfig
        implements WebSocketConfigurer {

    private final TrafficWebSocketHandler handler;

    public WebSocketConfig(
            TrafficWebSocketHandler handler) {

        this.handler = handler;
    }

    @Override
    public void registerWebSocketHandlers(
            WebSocketHandlerRegistry registry) {

        registry.addHandler(
                handler,
                "/traffic-monitor"
        ).setAllowedOrigins("*");
    }
}