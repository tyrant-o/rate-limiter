package com.ratelimiter.strategy;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

class WindowData {
    long windowStart;
    AtomicInteger count;

    WindowData(long start, AtomicInteger c) {
        windowStart = start;
        count = c;
    }
}

public class FixedWindowStrategy implements LimiterStrategy {
    private final ConcurrentHashMap<String, WindowData> map = new ConcurrentHashMap<>();
    private final int maxRequests;
    private final long windowSize;

    public FixedWindowStrategy(int maxRequests, long windowSize) {
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
    }

    @Override
    public boolean allowRequest(String key) {
        long currentTime = System.currentTimeMillis();
        long currentWindow = (currentTime / windowSize) * windowSize;
        WindowData data = map.computeIfAbsent(key, k -> new WindowData(currentWindow, new AtomicInteger(0)));
        synchronized (data) {
            if (data.windowStart < currentWindow) {
                data.windowStart = currentWindow;
                data.count.set(0);
            }
            if (data.count.get() >= maxRequests) {
                return false;
            }
            data.count.incrementAndGet();
            return true;
        }
    }
}