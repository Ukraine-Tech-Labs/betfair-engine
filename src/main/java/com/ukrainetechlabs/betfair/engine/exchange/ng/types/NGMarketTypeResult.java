// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A market type with its number of markets.
 *
 * @since 6.0.2
 */
public class NGMarketTypeResult {
    private int marketCount;
    private String marketType;

    private NGMarketTypeResult() {
    }

    /**
     * {@return the number of markets selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }

    /**
     * {@return the market type, for example {@code MATCH_ODDS}}
     */
    public String getMarketType() {
        return marketType;
    }
}
