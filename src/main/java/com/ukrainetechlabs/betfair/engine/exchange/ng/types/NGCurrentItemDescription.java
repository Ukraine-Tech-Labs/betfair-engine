// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Extra data on a current order.
 *
 * @since 6.0.2
 */
public class NGCurrentItemDescription {
    private NGMarketVersion marketVersion;

    private NGCurrentItemDescription() {
    }

    /**
     * {@return the version of the market for the order}
     */
    public NGMarketVersion getMarketVersion() {
        return marketVersion;
    }
}
