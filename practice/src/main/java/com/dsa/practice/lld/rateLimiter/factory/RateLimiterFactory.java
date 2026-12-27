package com.dsa.practice.lld.rateLimiter.factory;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;
import com.dsa.practice.lld.rateLimiter.enums.RateLimitType;
import com.dsa.practice.lld.rateLimiter.impl.FixedWindowRateLimiter;
import com.dsa.practice.lld.rateLimiter.impl.LeakyBucketRateLimiter;
import com.dsa.practice.lld.rateLimiter.impl.SlidingWindowCounterRateLimiter;
import com.dsa.practice.lld.rateLimiter.impl.SlidingWindowLogRateLimiter;
import com.dsa.practice.lld.rateLimiter.impl.TokenBucketRateLimiter;

public class RateLimiterFactory {

    public static RateLimiter createRateLimiter(RateLimitType algo, RateLimitConfig config) {
        return switch (algo) {
            case TOKEN_BUCKET -> new TokenBucketRateLimiter(config);
            case LEAKY_BUCKET -> new LeakyBucketRateLimiter(config);
            case FIXED_WINDOW -> new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG -> new SlidingWindowLogRateLimiter(config);
            case SLIDING_WINDOW_COUNTER -> new SlidingWindowCounterRateLimiter(config);
        };
    }
}
