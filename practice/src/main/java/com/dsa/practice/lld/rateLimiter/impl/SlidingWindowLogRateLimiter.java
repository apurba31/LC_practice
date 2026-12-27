package com.dsa.practice.lld.rateLimiter.impl;

import java.util.ArrayDeque;
import java.util.Deque;

import com.dsa.practice.lld.rateLimiter.RateLimitConfig;
import com.dsa.practice.lld.rateLimiter.RateLimiter;

public class SlidingWindowLogRateLimiter implements RateLimiter {
    private final int capacity;
    private final long windowMillis;
    private final Deque<Long> requests = new ArrayDeque<>();

    public SlidingWindowLogRateLimiter(RateLimitConfig config) {
        capacity = config.capacity();
        windowMillis = config.windowSeconds() * 1000;
    }

    @Override
    public synchronized boolean allowRequest() {
        long now = System.nanoTime() / 1_000_000;
        while (!requests.isEmpty() && now - requests.peekFirst() >= windowMillis) {
            requests.removeFirst();
        }
        if (requests.size() >= capacity) {
            return false;
        }
        requests.addLast(now);
        return true;
    }
}
