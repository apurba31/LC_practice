package com.dsa.practice.lld.rateLimiter.service;

import java.util.HashMap;
import java.util.Map;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;
import com.dsa.practice.lld.rateLimiter.enums.RateLimitType;
import com.dsa.practice.lld.rateLimiter.enums.UserTier;
import com.dsa.practice.lld.rateLimiter.factory.RateLimiterFactory;
import com.dsa.practice.lld.rateLimiter.model.User;

public class RateLimiterService {
    private final Map<UserTier, RateLimiter> rateLimiters = new HashMap<>();

    public RateLimiterService() {
        rateLimiters.put(
            UserTier.FREE,
            RateLimiterFactory.createRateLimiter(
                RateLimitType.TOKEN_BUCKET,
                new RateLimitConfig(10, 60)
            )
        );
        rateLimiters.put(
            UserTier.PREMIUM,
            RateLimiterFactory.createRateLimiter(
                RateLimitType.FIXED_WINDOW,
                new RateLimitConfig(100, 60)
            )
        );
    }

    public boolean allowRequest(User user) {
        RateLimiter rateLimiter = rateLimiters.get(user.getTier());
        if (rateLimiter == null) {
            throw new IllegalArgumentException("No rate limiter configured for user tier: " + user.getTier());
        }
        return rateLimiter.allowRequest();
    }
}
