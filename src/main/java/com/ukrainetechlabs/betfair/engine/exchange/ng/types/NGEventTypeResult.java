// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * An event type with its number of markets.
 *
 * @since 6.0.2
 */
public class NGEventTypeResult {
    private int marketCount;
    private NGEventType eventType;

    private NGEventTypeResult() {
    }

    /**
     * {@return the number of markets selected by the filter}
     */
    public int getMarketCount() {
        return marketCount;
    }

    /**
     * {@return the event type}
     */
    public NGEventType getEventType() {
        return eventType;
    }
}
