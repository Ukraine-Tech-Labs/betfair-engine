// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.google.gson.Gson;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;

/**
 * The id collections the Betfair reference types as Set: an item added twice is sent once, in the
 * order of the first adding.
 */
class RequestSetsTest {

    @Test
    void filterSendsEachIdOnceInAddingOrder() {
        NGMarketFilter filter = new NGMarketFilter();
        filter.addCompetitionId("30");
        filter.addCompetitionId("10");
        filter.addCompetitionId("30");
        filter.addEventTypeId("7");
        filter.addEventTypeId("7");

        assertEquals(List.of("30", "10"), List.copyOf(filter.getCompetitionIds()));
        assertEquals(Set.of("7"), filter.getEventTypeIds());
        assertEquals("{\"eventTypeIds\":[\"7\"],\"competitionIds\":[\"30\",\"10\"]}", new Gson().toJson(filter));
    }

    @Test
    void equalRunnerIdsAreOneItem() {
        NGListClearedOrdersRequest request = new NGListClearedOrdersRequest();
        request.addRunnerId(new NGRunnerId("1.234567890", 47972L, 0.5));
        request.addRunnerId(new NGRunnerId("1.234567890", 47972L, 0.5));
        request.addRunnerId(new NGRunnerId("1.234567890", 47972L));

        assertEquals(2, request.getRunnerIds().size());
    }
}
