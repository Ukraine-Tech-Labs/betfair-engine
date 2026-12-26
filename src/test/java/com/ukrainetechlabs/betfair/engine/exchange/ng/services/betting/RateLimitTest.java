// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMatchProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;

import org.junit.jupiter.api.Test;

class RateLimitTest {

    @Test
    void noLimitByDefault() throws InterruptedException {
        assertEquals(0, BetfairGlobalRequestsManager.getMaxInFlight());
        for (int i = 0; i < 5; i++) {
            BetfairGlobalRequestsManager.acquire();
        }
        for (int i = 0; i < 5; i++) {
            BetfairGlobalRequestsManager.release();
        }
        assertEquals(0, BetfairGlobalRequestsManager.inFlight());
    }

    @Test
    void callsOverTheLimitWait() throws InterruptedException {
        BetfairGlobalRequestsManager.setMaxInFlight(3);
        try {
            for (int i = 0; i < 3; i++) {
                BetfairGlobalRequestsManager.acquire();
            }
            Thread fourth = new Thread(() -> {
                try {
                    BetfairGlobalRequestsManager.acquire();
                    BetfairGlobalRequestsManager.release();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            fourth.start();
            fourth.join(200);
            assertTrue(fourth.isAlive(), "the fourth call must wait while 3 are in flight");

            BetfairGlobalRequestsManager.release();
            fourth.join(5000);
            assertFalse(fourth.isAlive(), "the fourth call must go once one finishes");

            BetfairGlobalRequestsManager.release();
            BetfairGlobalRequestsManager.release();
        } finally {
            BetfairGlobalRequestsManager.setMaxInFlight(0);
        }
        assertEquals(0, BetfairGlobalRequestsManager.inFlight());
    }

    @Test
    void listMarketBookWithoutProjectionDoesNotUseSharedPool() {
        NGListMarketBookRequest ng = new NGListMarketBookRequest();
        ng.addMarketId("1.1");
        assertFalse(ListMarketBookService.usesSharedTooManyRequestsPool(ng));
        assertFalse(ListMarketBookService.usesSharedTooManyRequestsPool(null));
    }

    @Test
    void listMarketBookWithOrderOrMatchUsesSharedPool() {
        NGListMarketBookRequest withOrders = new NGListMarketBookRequest();
        withOrders.addMarketId("1.1");
        withOrders.setOrderProjection(NGOrderProjection.ALL);
        assertTrue(ListMarketBookService.usesSharedTooManyRequestsPool(withOrders));

        NGListMarketBookRequest withMatches = new NGListMarketBookRequest();
        withMatches.addMarketId("1.1");
        withMatches.setMatchProjection(NGMatchProjection.ROLLED_UP_BY_PRICE);
        assertTrue(ListMarketBookService.usesSharedTooManyRequestsPool(withMatches));
    }
}
