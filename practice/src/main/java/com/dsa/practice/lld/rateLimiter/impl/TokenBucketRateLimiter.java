package com.dsa.practice.lld.rateLimiter.impl;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;

public class TokenBucketRateLimiter implements RateLimiter {
    private final int capacity;
    private final long refillPeriodMillis;
    private double tokens;
    private long lastRefillMillis;

    public TokenBucketRateLimiter(RateLimitConfig config) {
        capacity = config.capacity();
        refillPeriodMillis = config.windowSeconds() * 1000;
        tokens = capacity;
        lastRefillMillis = System.nanoTime() / 1_000_000;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.nanoTime() / 1_000_000;
        double tokensPerMillisecond = (double) capacity / refillPeriodMillis;
        tokens = Math.min(capacity, tokens + (now - lastRefillMillis) * tokensPerMillisecond);
        lastRefillMillis = now;
        if (tokens < 1) {
            return false;
        }
        tokens -= 1;
        return true;
    }
}
