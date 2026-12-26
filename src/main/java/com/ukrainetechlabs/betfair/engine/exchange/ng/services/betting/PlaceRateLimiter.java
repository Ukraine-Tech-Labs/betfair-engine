// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

/**
 * Token bucket for the place instructions of the process. A rate of N per second holds N / 5 tokens
 * and refills 4N / 5 a second, so no second sees more than N instructions. A request larger than
 * the bucket waits for a full bucket and leaves the rest as a debt that later requests wait out.
 */
public final class PlaceRateLimiter {

    public interface Clock {
        long nanoTime();

        void sleep(long millis) throws InterruptedException;
    }

    public static final Clock SYSTEM_CLOCK = new Clock() {
        @Override
        public long nanoTime() {
            return System.nanoTime();
        }

        @Override
        public void sleep(long millis) throws InterruptedException {
            Thread.sleep(millis);
        }
    };

    private final Clock clock;
    // 0 means no limit
    private int perSecond;
    // Negative while a large request is paid off
    private double tokens;
    private long lastRefill;

    public PlaceRateLimiter(Clock clock) {
        this.clock = clock;
    }

    public synchronized void setPerSecond(int instructionsPerSecond) {
        if (instructionsPerSecond < 0) {
            throw new IllegalArgumentException("instructionsPerSecond must not be negative: " + instructionsPerSecond);
        }
        perSecond = instructionsPerSecond;
        tokens = burst();
        lastRefill = clock.nanoTime();
    }

    public synchronized int getPerSecond() {
        return perSecond;
    }

    /**
     * Waits until {@code count} instructions may be sent, then takes them.
     */
    public void acquire(int count) throws InterruptedException {
        while (true) {
            long waitMillis;
            synchronized (this) {
                if (perSecond == 0) {
                    return;
                }
                refill();
                double needed = Math.min(count, burst());
                if (tokens >= needed) {
                    tokens -= count;
                    return;
                }
                waitMillis = (long) Math.ceil((needed - tokens) * 1000.0 / refillPerSecond());
            }
            clock.sleep(Math.max(1L, waitMillis));
        }
    }

    private void refill() {
        long now = clock.nanoTime();
        tokens = Math.min(burst(), tokens + (now - lastRefill) / 1_000_000_000.0 * refillPerSecond());
        lastRefill = now;
    }

    private double burst() {
        return perSecond / 5.0;
    }

    private double refillPerSecond() {
        return perSecond * 4 / 5.0;
    }
}
