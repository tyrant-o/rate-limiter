package com.ratelimiter;

import com.ratelimiter.model.RateLimitConfig;
import com.ratelimiter.model.RemoteResourceResponse;
import com.ratelimiter.remote_resource.RemoteResourceProxy;

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        List<RateLimitConfig> configs = List.of(
            new RateLimitConfig("sliding", 5, 60000), // 5 per minute
            new RateLimitConfig("fixed", 10, 10000)   // 10 per 10 seconds
        );
        RemoteResourceProxy rr = new RemoteResourceProxy(configs);

        int totalRequests = 1;
        int threadPoolSize = 1;

        ExecutorService executor = Executors.newFixedThreadPool(threadPoolSize);

        AtomicInteger allowed = new AtomicInteger(0);
        AtomicInteger blocked = new AtomicInteger(0);

        CountDownLatch latch = new CountDownLatch(totalRequests);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < totalRequests; i++) {
            executor.submit(() -> {
                try {
                    RemoteResourceResponse result = rr.makeRequest("user1");

                    if (result.isAllowed()) {
                        allowed.incrementAndGet();
                    } else {
                        blocked.incrementAndGet();
                    }

                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();

        long endTime = System.currentTimeMillis();

        executor.shutdown();

        System.out.println("==== Load Test Results ====");
        System.out.println("Total Requests: " + totalRequests);
        System.out.println("Allowed: " + allowed.get());
        System.out.println("Blocked: " + blocked.get());
        System.out.println("Time Taken: " + (endTime - startTime) + " ms");
    }
}