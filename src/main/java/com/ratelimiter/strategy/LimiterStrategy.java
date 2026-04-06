package com.ratelimiter.strategy;

public interface LimiterStrategy {
    public boolean allowRequest(String key);
} 
