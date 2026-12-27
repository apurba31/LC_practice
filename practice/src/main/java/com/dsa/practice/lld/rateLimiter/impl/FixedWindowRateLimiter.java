package com.dsa.practice.lld.rateLimiter.impl;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;

public class FixedWindowRateLimiter implements RateLimiter {
    private final int capacity;
    private final long windowMillis;
    private long windowStartMillis;
    private int requests;

    public FixedWindowRateLimiter(RateLimitConfig config) {
        capacity = config.capacity();
        windowMillis = config.windowSeconds() * 1000;
        windowStartMillis = System.nanoTime() / 1_000_000;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.nanoTime() / 1_000_000;
        if (now - windowStartMillis >= windowMillis) {
            windowStartMillis = now;
            requests = 0;
        }
        if (requests >= capacity) {
            return false;
        }
        requests++;
        return true;
    }
}
