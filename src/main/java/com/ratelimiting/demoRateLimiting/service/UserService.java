package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.dto.UserRequest;
import com.ratelimiting.demoRateLimiting.entity.*;
        import com.ratelimiting.demoRateLimiting.repository.*;
        import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final RateLimitRuleRepository
            ruleRepository;

    public UserService(
            UserRepository userRepository,
            RateLimitRuleRepository ruleRepository) {

        this.userRepository = userRepository;
        this.ruleRepository = ruleRepository;
    }

    public User createUser(
            UserRequest request) {

        RateLimitRule rule =
                ruleRepository.findById(
                                request.getRuleId())
                        .orElseThrow();

        User user = new User();

        user.setUsername(
                request.getUsername());

        user.setEmail(
                request.getEmail());

        user.setRule(rule);

        return userRepository.save(user);
    }

    public List<User> getUsers() {

        return userRepository.findAll();
    }
}