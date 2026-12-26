// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A venue with its number of markets.
 *
 * @since 6.0.15
 */
public class NGVenueResult {
    private String venue;
    private int marketCount;

    private NGVenueResult() {
    }

    /**
     * {@return the venue, for example {@code Cheltenham}}
     */
    public String getVenue() {
        return venue;
    }

    /**
     * {@return the number of markets at the venue selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }
}
