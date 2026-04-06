package com.ratelimiter.core;

import com.ratelimiter.strategy.LimiterStrategy;
import java.util.List;

public class RateLimiter {
    private List<LimiterStrategy> strategies;

    public boolean isAllowed(String key) {
        for (LimiterStrategy strategy : strategies) {
            if (!strategy.allowRequest(key)) {
                return false;
            }
        }
        return true;
    }

    public void setStrategies(List<LimiterStrategy> strategies) {
        this.strategies = strategies;
    }
}