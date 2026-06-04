package com.ratelimiting.demoRateLimiting.filter;

import com.ratelimiting.demoRateLimiting.algorithms.RedisTokenBucketService;
import com.ratelimiting.demoRateLimiting.service.AccessControlService;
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
    private final AccessControlService accessControlService;

    public RateLimitFilter(
            RedisTokenBucketService service, AccessControlService accessControlService) {

        this.service = service;
        this.accessControlService = accessControlService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String uri =
                request.getRequestURI();


        if(uri.startsWith("/api/analytics")
                || uri.startsWith("/api/logs")
                || uri.startsWith("/dashboard-live.html")
                || uri.startsWith("/js/")) {

            filterChain.doFilter(
                    request,
                    response);

            return;
        }


        if(uri.startsWith("/api/sliding")
                || uri.startsWith("/api/rate-limit")
                || uri.startsWith("/api/test")) {

//            String userId =
//                    request.getHeader("userId");

            String userId = null;

            if(uri.startsWith("/api/rate-limit/")) {

                userId =
                        uri.substring(
                                "/api/rate-limit/".length());
            }

            System.out.println(
                    "User Id = " + userId);

            System.out.println(
                    "Blocked = " +
                            accessControlService.isBlocked(
                                    "USER",
                                    userId));

            String ip =
                    request.getRemoteAddr();


            if(userId != null &&
                    accessControlService.isBlocked(
                            "USER",
                            userId)) {

                response.setStatus(403);

                response.getWriter()
                        .write("User Blocked");

                return;
            }


            if(accessControlService.isBlocked(
                    "IP",
                    ip)) {

                response.setStatus(403);

                response.getWriter()
                        .write("IP Blocked");

                return;
            }


            boolean allowed =
                    service.allowRequest(
                            "ip:" + ip,
                            100
                    );

            if(!allowed){

                response.setStatus(429);

                response.getWriter()
                        .write("Too Many Requests");

                return;
            }
        }

//        if(uri.startsWith("/api/sliding")
//                || uri.startsWith("/api/rate-limit")
//                || uri.startsWith("/api/test")) {
//
//            String ip =
//                    request.getRemoteAddr();
//
//            boolean allowed =
//                    service.allowRequest(
//                            "ip:" + ip,
//                            100
//                    );
//
//            if(!allowed){
//
//                response.setStatus(429);
//
//                response.getWriter()
//                        .write(
//                                "Too Many Requests"
//                        );
//
//                return;
//            }
//        }

        filterChain.doFilter(
                request,
                response
        );
    }
}