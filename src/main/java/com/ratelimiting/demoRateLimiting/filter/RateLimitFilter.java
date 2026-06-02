package com.ratelimiting.demoRateLimiting.filter;

import com.ratelimiting.demoRateLimiting.algorithms.RedisTokenBucketService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RateLimitFilter
        extends OncePerRequestFilter {

    private final RedisTokenBucketService service;

    public RateLimitFilter(
            RedisTokenBucketService service) {

        this.service = service;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String uri =
                request.getRequestURI();

        /*
         * Do NOT rate limit dashboard APIs
         */
        if(uri.startsWith("/api/analytics")
                || uri.startsWith("/api/logs")
                || uri.startsWith("/dashboard-live.html")
                || uri.startsWith("/js/")) {

            filterChain.doFilter(
                    request,
                    response);

            return;
        }

        /*
         * Apply rate limit only to
         * business APIs
         */

        if(uri.startsWith("/api/sliding")
                || uri.startsWith("/api/rate-limit")
                || uri.startsWith("/api/test")) {

            String ip =
                    request.getRemoteAddr();

            boolean allowed =
                    service.allowRequest(
                            "ip:" + ip,
                            100
                    );

            if(!allowed){

                response.setStatus(429);

                response.getWriter()
                        .write(
                                "Too Many Requests"
                        );

                return;
            }
        }

        filterChain.doFilter(
                request,
                response
        );
    }
}