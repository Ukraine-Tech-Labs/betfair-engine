// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Caps the Betfair calls in flight that TOO_MANY_REQUESTS counts: listMarketBook (only when
 * OrderProjection or MatchProjection is set), listCurrentOrders, listMarketProfitAndLoss and
 * listClearedOrders, all in one pool. Betfair gives listClearedOrders a pool of its own, so one pool
 * is stricter than Betfair, and simpler.
 *
 * https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions
 * https://support.developer.betfair.com/hc/en-us/articles/360000406111-Why-am-I-receiving-the-TOO-MANY-REQUESTS-error
 *
 * The pool is process-wide (JVM), set by EngineConfig.maxConcurrentRequestsInFlight; 0, the
 * default, means no limit. Waiting calls go in turn (fair lock).
 */
public class BetfairGlobalRequestsManager {
    private static final ReentrantLock LOCK = new ReentrantLock(true);
    private static final Condition FREED = LOCK.newCondition();
    // 0 means no limit
    private static int max;
    // Counted also without a limit, so a limit set while calls run sees them
    private static int inFlight;

    public static void setMaxInFlight(int maxInFlight) {
        if (maxInFlight < 0) {
            throw new IllegalArgumentException("maxInFlight must not be negative: " + maxInFlight);
        }
        LOCK.lock();
        try {
            max = maxInFlight;
            FREED.signalAll();
        } finally {
            LOCK.unlock();
        }
    }

    public static int getMaxInFlight() {
        LOCK.lock();
        try {
            return max;
        } finally {
            LOCK.unlock();
        }
    }

    public static void acquire() throws InterruptedException {
        LOCK.lockInterruptibly();
        try {
            while (max > 0 && inFlight >= max) {
                FREED.await();
            }
            inFlight++;
        } finally {
            LOCK.unlock();
        }
    }

    public static void release() {
        LOCK.lock();
        try {
            inFlight--;
            FREED.signal();
        } finally {
            LOCK.unlock();
        }
    }

    static int inFlight() {
        LOCK.lock();
        try {
            return inFlight;
        } finally {
            LOCK.unlock();
        }
    }
}
