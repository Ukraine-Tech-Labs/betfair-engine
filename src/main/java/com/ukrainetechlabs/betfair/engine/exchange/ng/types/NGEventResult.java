// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An event with its number of markets.
 *
 * @since 6.0.2
 */
public class NGEventResult {
    private int marketCount;
    private NGEvent event;

    private NGEventResult() {
    }

    /**
     * {@return the number of markets selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }

    /**
     * {@return the event}
     */
    public NGEvent getEvent() {
        return event;
    }
}
