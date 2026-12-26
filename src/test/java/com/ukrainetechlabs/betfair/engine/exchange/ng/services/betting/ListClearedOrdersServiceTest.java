// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.RequestContext;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import java.io.IOException;
import org.junit.jupiter.api.Test;

class ListClearedOrdersServiceTest {

    @Test
    void interruptedWaitTakesNoPlaceInThePool() {
        RequestContext ctx = new RequestContext("app-key", "session-token", "http://localhost/");
        int before = BetfairGlobalRequestsManager.inFlight();

        // An interrupted thread fails in acquire() at once, before it gets a permit
        Thread.currentThread().interrupt();
        try {
            assertThrows(IOException.class,
                    () -> new ListClearedOrdersService().listClearedOrders(ctx, new NGListClearedOrdersRequest()));
        } finally {
            Thread.interrupted();
        }

        assertEquals(before, BetfairGlobalRequestsManager.inFlight());
    }
}
