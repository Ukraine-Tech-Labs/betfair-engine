// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A time range with its number of markets.
 *
 * @since 6.0.15
 */
public class NGTimeRangeResult {
    private NGTimeRange timeRange;
    private int marketCount;

    private NGTimeRangeResult() {
    }

    /**
     * {@return a copy of the time range, or {@code null}} Changing the copy does not change this
     * result.
     */
    public NGTimeRange getTimeRange() {
        return timeRange == null ? null : new NGTimeRange(timeRange);
    }

    /**
     * {@return the number of markets in the time range selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }
}
