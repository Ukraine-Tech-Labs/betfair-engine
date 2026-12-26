// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A market-on-close order: a bet in the Betfair Starting Price auction.
 *
 * @since 6.0.2
 */
public class NGMarketOnCloseOrder {
    private double liability;

    private NGMarketOnCloseOrder() {
    }

    /**
     * Creates a market-on-close order. Betfair requires {@code liability}.
     *
     * @param liability the liability
     */
    public NGMarketOnCloseOrder(double liability) {
        this.liability = liability;
    }

    /**
     * {@return the liability}
     */
    public double getLiability() {
        return liability;
    }
}
