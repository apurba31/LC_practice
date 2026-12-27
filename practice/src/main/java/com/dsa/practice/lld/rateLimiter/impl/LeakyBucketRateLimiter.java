package com.dsa.practice.lld.rateLimiter.impl;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;

public class LeakyBucketRateLimiter implements RateLimiter {
    private final int capacity;
    private final long leakIntervalMillis;
    private int queuedRequests;
    private long lastLeakMillis;

    public LeakyBucketRateLimiter(RateLimitConfig config) {
        capacity = config.capacity();
        long calculatedInterval = config.windowSeconds() * 1000 / (long) config.capacity();
        leakIntervalMillis = Math.max(1, calculatedInterval);
        lastLeakMillis = System.nanoTime() / 1_000_000;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.nanoTime() / 1_000_000;
        queuedRequests = Math.max(0, queuedRequests - (int) ((now - lastLeakMillis) / leakIntervalMillis));
        lastLeakMillis = now;
        if (queuedRequests >= capacity) {
            return false;
        }
        queuedRequests++;
        return true;
    }
}
