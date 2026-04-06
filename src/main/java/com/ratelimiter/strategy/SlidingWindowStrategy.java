package com.ratelimiter.strategy;

import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SlidingWindowStrategy implements LimiterStrategy {
    private final ConcurrentHashMap<String, Queue<Long>> timestamps = new ConcurrentHashMap<>();
    private final int maxRequests;
    private final long windowSize;

    public SlidingWindowStrategy(int maxRequests, long windowSize) {
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
    }

    @Override
    public boolean allowRequest(String key) {
        Queue<Long> queue = timestamps.computeIfAbsent(key, k -> new ConcurrentLinkedQueue<>());
        long currentTime = System.currentTimeMillis();
        long windowStart = currentTime - windowSize;
        synchronized (queue) {
            while (!queue.isEmpty() && queue.peek() < windowStart) {
                queue.poll();
            }
            if (queue.size() >= maxRequests) {
                return false;
            }
            queue.add(currentTime);
            return true;
        }
    }
}
