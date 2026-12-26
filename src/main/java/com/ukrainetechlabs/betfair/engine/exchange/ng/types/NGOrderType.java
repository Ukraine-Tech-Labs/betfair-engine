// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Type of an order.
 *
 * @since 6.0.2
 */
public enum NGOrderType {
    /**
     * A normal exchange limit order, for immediate execution.
     */
    LIMIT,
    /**
     * A limit order for the Betfair Starting Price auction.
     */
    LIMIT_ON_CLOSE,
    /**
     * A market order for the Betfair Starting Price auction.
     */
    MARKET_ON_CLOSE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGOrderType safeValueOf(String s) {
        return SafeEnum.valueOf(NGOrderType.class, s);
    }
}
