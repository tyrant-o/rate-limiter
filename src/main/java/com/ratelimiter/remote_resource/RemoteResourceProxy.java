package com.ratelimiter.remote_resource;

import com.ratelimiter.core.RateLimiter;
import com.ratelimiter.factory.RateLimiterFactory;
import com.ratelimiter.model.RateLimitConfig;
import com.ratelimiter.model.RemoteResourceResponse;
import java.util.List;

public class RemoteResourceProxy {
    private final RateLimiter rateLimiter;
    private final RemoteResource remoteResource;

    public RemoteResourceProxy(List<RateLimitConfig> configs) {
        this.rateLimiter = RateLimiterFactory.createRateLimiter(configs);
        this.remoteResource = new RemoteResource();
    }

    public RemoteResourceProxy(String strategyType, int maxRequests, long timeWindowMillis) {
        this(List.of(new RateLimitConfig(strategyType, maxRequests, timeWindowMillis)));
    }

    public RemoteResourceResponse makeRequest(String key) {
        if (rateLimiter.isAllowed(key)) {
            return new RemoteResourceResponse(remoteResource.fetchData(), true);
        } else {
            return new RemoteResourceResponse("Rate limit exceeded", false);
        }
    }
}
