//package com.ratelimiting.demoRateLimiting.service;
//
//import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
//import com.ratelimiting.demoRateLimiting.repository.UserRuleMappingRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class DynamicRuleService {
//
//    private final UserRuleMappingRepository repository;
//
//    public DynamicRuleService(
//            UserRuleMappingRepository repository) {
//
//        this.repository = repository;
//    }
//
//    public UserRuleMapping getRule(
//            String userId) {
//
//        return repository.findByUserId(
//                userId);
//    }
//}

package com.ratelimiting.demoRateLimiting.service;

import com.ratelimiting.demoRateLimiting.entity.RateLimitRule;
import com.ratelimiting.demoRateLimiting.entity.UserRuleMapping;
import com.ratelimiting.demoRateLimiting.repository.RateLimitRuleRepository;
import com.ratelimiting.demoRateLimiting.repository.UserRuleMappingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DynamicRuleService {

    private final UserRuleMappingRepository mappingRepository;
    private final RateLimitRuleRepository ruleRepository;

    public DynamicRuleService(
            UserRuleMappingRepository mappingRepository,
            RateLimitRuleRepository ruleRepository) {

        this.mappingRepository = mappingRepository;
        this.ruleRepository = ruleRepository;
    }

    public List<RateLimitRule> getAllRules() {

        return ruleRepository.findAll();
    }

    public RateLimitRule createRule(
            RateLimitRule rule) {

        return ruleRepository.save(rule);
    }

    public UserRuleMapping assignRule(
            String userId,
            Long ruleId) {

        RateLimitRule rule =
                ruleRepository.findById(ruleId)
                        .orElseThrow();

        UserRuleMapping mapping =
                mappingRepository.findByUserId(userId);

        if(mapping == null){

            mapping = new UserRuleMapping();
            mapping.setUserId(userId);
        }

        mapping.setRule(rule);

        return mappingRepository.save(mapping);
    }

    public UserRuleMapping getRule(
            String userId) {

        return mappingRepository.findByUserId(userId);
    }
}