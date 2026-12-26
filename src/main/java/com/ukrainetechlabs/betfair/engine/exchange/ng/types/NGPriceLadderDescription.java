// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

/**
 * Price ladder of a market.
 *
 * @since 6.0.2
 */
public class NGPriceLadderDescription {
    // No default: Betfair gives none, so the empty stand-in for a missing description has null
    private NGPriceLadderType type;

    NGPriceLadderDescription() {
    }

    /**
     * {@return the price ladder type, or {@code null} in the empty description that stands in when
     * Betfair did not send one}
     */
    public NGPriceLadderType getType() {
        return type;
    }
}
