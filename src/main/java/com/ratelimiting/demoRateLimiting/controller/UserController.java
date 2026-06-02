package com.ratelimiting.demoRateLimiting.controller;

import com.ratelimiting.demoRateLimiting.dto.UserRequest;
import com.ratelimiting.demoRateLimiting.entity.User;
import com.ratelimiting.demoRateLimiting.service.UserService;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(
            UserService service) {

        this.service = service;
    }

    @PostMapping
    public User createUser(
            @RequestBody
            UserRequest request) {

        return service.createUser(
                request);
    }

    @GetMapping
    public List<User> getUsers() {

        return service.getUsers();
    }
}