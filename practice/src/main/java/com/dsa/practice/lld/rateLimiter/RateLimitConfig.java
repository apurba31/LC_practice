package com.dsa.practice.lld.rateLimiter;

public record RateLimitConfig(int capacity, long windowSeconds) {
    public RateLimitConfig {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        if (windowSeconds <= 0) {
            throw new IllegalArgumentException("windowSeconds must be positive");
        }
    }
}
