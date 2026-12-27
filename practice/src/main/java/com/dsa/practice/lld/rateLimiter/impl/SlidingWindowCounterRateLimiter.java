package com.dsa.practice.lld.rateLimiter.impl;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;

public class SlidingWindowCounterRateLimiter implements RateLimiter {
    private final int capacity;
    private final long windowMillis;
    private long previousWindowStart;
    private int previousCount;
    private long currentWindowStart;
    private int currentCount;

    public SlidingWindowCounterRateLimiter(RateLimitConfig config) {
        capacity = config.capacity();
        windowMillis = config.windowSeconds() * 1000;
        currentWindowStart = System.nanoTime() / 1_000_000;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.nanoTime() / 1_000_000;
        long elapsed = now - currentWindowStart;
        if (elapsed >= windowMillis) {
            long windowsElapsed = elapsed / windowMillis;
            if (windowsElapsed == 1) {
                previousCount = currentCount;
                previousWindowStart = currentWindowStart;
            } else {
                previousCount = 0;
                previousWindowStart = now;
            }
            currentCount = 0;
            currentWindowStart += windowsElapsed * windowMillis;
        }
        double positionInWindow = (double) (now - currentWindowStart) / windowMillis;
        double estimatedCount = currentCount + previousCount * (1 - positionInWindow);
        if (estimatedCount >= capacity) {
            return false;
        }
        currentCount++;
        return true;
    }
}
