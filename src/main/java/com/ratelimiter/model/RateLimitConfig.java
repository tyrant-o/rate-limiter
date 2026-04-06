package com.ratelimiter.model;

public class RateLimitConfig {
    private String algorithm;
    private int maxRequests;
    private long windowSizeMillis;

    public RateLimitConfig(String algorithm, int maxRequests, long windowSizeMillis) {
        this.algorithm = algorithm;
        this.maxRequests = maxRequests;
        this.windowSizeMillis = windowSizeMillis;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public int getMaxRequests() {
        return maxRequests;
    }

    public long getWindowSizeMillis() {
        return windowSizeMillis;
    }
}