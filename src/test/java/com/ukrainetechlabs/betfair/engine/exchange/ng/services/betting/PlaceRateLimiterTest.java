// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlaceRateLimiterTest {

    // Time moves only when the limiter sleeps
    private static final class FakeClock implements PlaceRateLimiter.Clock {
        long now;
        long slept;

        @Override
        public long nanoTime() {
            return now;
        }

        @Override
        public void sleep(long millis) {
            now += millis * 1_000_000L;
            slept += millis;
        }
    }

    private final FakeClock clock = new FakeClock();
    private final PlaceRateLimiter limiter = new PlaceRateLimiter(clock);

    @Test
    void offByDefault() throws InterruptedException {
        limiter.acquire(10_000);
        limiter.acquire(10_000);
        assertEquals(0, limiter.getPerSecond());
        assertEquals(0, clock.slept);
    }

    @Test
    void aFifthGoesAtOnceThenTheRestWaits() throws InterruptedException {
        limiter.setPerSecond(1000);
        limiter.acquire(200);
        assertEquals(0, clock.slept);
        // 80 more at 800 a second
        limiter.acquire(80);
        assertEquals(100, clock.slept);
    }

    @Test
    void noSecondSeesMoreThanTheRate() throws InterruptedException {
        limiter.setPerSecond(1000);
        for (int i = 0; i < 10; i++) {
            limiter.acquire(100);
        }
        // 200 at once, then 800 at 800 a second
        assertTrue(clock.slept >= 1000 && clock.slept <= 1010, "slept " + clock.slept);
    }

    @Test
    void largeRequestGoesOnAFullBucketAndLeavesADebt() throws InterruptedException {
        limiter.setPerSecond(1000);
        limiter.acquire(250);
        assertEquals(0, clock.slept);
        // The next instruction waits out the 50 owed plus itself: 51 at 800 a second
        limiter.acquire(1);
        assertEquals(64, clock.slept);
    }

    @Test
    void negativeRateIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> limiter.setPerSecond(-1));
    }

    @Test
    void zeroTurnsTheLimitOff() throws InterruptedException {
        limiter.setPerSecond(1000);
        limiter.acquire(200);
        limiter.setPerSecond(0);
        limiter.acquire(10_000);
        assertEquals(0, clock.slept);
    }

    @Test
    void interruptedWaitThrows() {
        PlaceRateLimiter interrupted = new PlaceRateLimiter(new PlaceRateLimiter.Clock() {
            @Override
            public long nanoTime() {
                return 0;
            }

            @Override
            public void sleep(long millis) throws InterruptedException {
                throw new InterruptedException();
            }
        });
        interrupted.setPerSecond(1000);
        assertThrows(InterruptedException.class, () -> {
            interrupted.acquire(200);
            interrupted.acquire(1);
        });
    }
}
