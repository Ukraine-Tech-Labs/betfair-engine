// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Version of a market. Betfair returns it with a current order, and an order request can send it
 * so that Betfair lapses the orders if the market has changed since.
 *
 * @since 6.0.2
 */
public class NGMarketVersion {
    private long version;

    private NGMarketVersion() {
    }

    /**
     * Creates a market version.
     *
     * @param version the version, for example from
     *                {@link NGMarketBook#getVersion()}
     *
     * @since 6.0.3
     */
    public NGMarketVersion(long version) {
        this.version = version;
    }

    /**
     * {@return the version}
     */
    public long getVersion() {
        return version;
    }
}
