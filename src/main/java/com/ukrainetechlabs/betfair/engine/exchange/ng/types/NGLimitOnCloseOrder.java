// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * A limit-on-close order: a bet in the Betfair Starting Price auction with a price limit.
 *
 * @since 6.0.2
 */
public class NGLimitOnCloseOrder {
    private double liability;
    private double price;

    private NGLimitOnCloseOrder() {
    }

    /**
     * Creates a limit-on-close order. Betfair requires {@code liability} and {@code price}.
     *
     * @param price the limit price
     * @param liability the liability
     */
    public NGLimitOnCloseOrder(double price, double liability) {
        this.liability = liability;
        this.price = price;
    }

    /**
     * {@return the liability}
     */
    public double getLiability() {
        return liability;
    }

    /**
     * {@return the limit price}
     */
    public double getPrice() {
        return price;
    }
}
