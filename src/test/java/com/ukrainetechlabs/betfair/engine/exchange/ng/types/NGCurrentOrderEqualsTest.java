// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import com.google.gson.Gson;

import org.junit.jupiter.api.Test;

class NGCurrentOrderEqualsTest {

    private static final String JSON = """
            {
              "betId": "12345678900",
              "marketId": "1.234567",
              "selectionId": 47972,
              "handicap": 0.0,
              "priceSize": { "price": 2.0, "size": 10.0 },
              "bspLiability": 0.0,
              "side": "BACK",
              "status": "EXECUTABLE",
              "persistenceType": "LAPSE",
              "orderType": "LIMIT",
              "placedDate": "2014-09-15T15:53:30.000Z",
              "matchedDate": "2014-09-15T15:54:00.000Z",
              "averagePriceMatched": 0.0,
              "sizeMatched": 0.0,
              "sizeRemaining": 10.0,
              "sizeLapsed": 0.0,
              "sizeCancelled": 0.0,
              "sizeVoided": 0.0
            }
            """;

    @Test
    void equalsAndHashCodeMatchAfterLazyDateParse() {
        NGCurrentOrderSummary parsed = order();
        NGCurrentOrderSummary unparsed = order();
        parsed.getPlacedDate();
        parsed.getMatchedDate();

        assertEquals(parsed, unparsed);
        assertEquals(parsed.hashCode(), unparsed.hashCode());

        Set<NGCurrentOrderSummary> set = new HashSet<>();
        set.add(parsed);
        assertTrue(set.contains(unparsed));
    }

    private static NGCurrentOrderSummary order() {
        return new Gson().fromJson(JSON, NGCurrentOrderSummary.class);
    }
}
