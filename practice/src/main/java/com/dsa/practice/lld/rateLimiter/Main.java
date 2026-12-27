package com.dsa.practice.lld.rateLimiter;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.dsa.practice.lld.rateLimiter.enums.UserTier;
import com.dsa.practice.lld.rateLimiter.model.User;
import com.dsa.practice.lld.rateLimiter.service.RateLimiterService;

public class Main {

    static void checkConcurrency(RateLimiterService rateLimiterService) throws InterruptedException {
        User freeUser1 = new User("user1", UserTier.FREE);

        int threads = 20;
        ExecutorService executorService = Executors.newFixedThreadPool(threads);
        CyclicBarrier barrier = new CyclicBarrier(threads);
        CountDownLatch latch = new CountDownLatch(threads);

        for ( int i = 0; i < threads; i++) {
            final int reqNumber = i;
            executorService.submit(() -> {
                try {
                    // all threads wait until barrier is full
                    barrier.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                boolean allowed = rateLimiterService.allowRequest(freeUser1);
                System.out.println("Request " + reqNumber + " allowed: " + allowed);
                latch.countDown();
            });
        }
        latch.await();
        executorService.shutdown();
    }

    public static void main(String[] args) throws InterruptedException {
        RateLimiterService rateLimiterService = new RateLimiterService();
        checkConcurrency(rateLimiterService);
    }
}
