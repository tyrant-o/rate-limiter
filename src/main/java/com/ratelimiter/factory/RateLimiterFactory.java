package com.ratelimiter.factory;

import com.ratelimiter.core.RateLimiter;
import com.ratelimiter.model.RateLimitConfig;
import com.ratelimiter.strategy.FixedWindowStrategy;
import com.ratelimiter.strategy.LimiterStrategy;
import com.ratelimiter.strategy.SlidingWindowStrategy;
import java.util.ArrayList;
import java.util.List;

public class RateLimiterFactory {
    public static RateLimiter createRateLimiter(List<RateLimitConfig> configs) {
        RateLimiter rateLimiter = new RateLimiter();
        List<LimiterStrategy> strategies = new ArrayList<>();
        for (RateLimitConfig config : configs) {
            LimiterStrategy strategy;
            if ("fixed".equalsIgnoreCase(config.getAlgorithm())) {
                strategy = new FixedWindowStrategy(config.getMaxRequests(), config.getWindowSizeMillis());
            } else if ("sliding".equalsIgnoreCase(config.getAlgorithm())) {
                strategy = new SlidingWindowStrategy(config.getMaxRequests(), config.getWindowSizeMillis());
            } else {
                throw new IllegalArgumentException("Unsupported algorithm: " + config.getAlgorithm());
            }
            strategies.add(strategy);
        }
        rateLimiter.setStrategies(strategies);
        return rateLimiter;
    }

    public static RateLimiter createRateLimiter(String strategyType, int maxRequests, long windowSizeInMillis) {
        List<RateLimitConfig> configs = List.of(new RateLimitConfig(strategyType, maxRequests, windowSizeInMillis));
        return createRateLimiter(configs);
    }
}
