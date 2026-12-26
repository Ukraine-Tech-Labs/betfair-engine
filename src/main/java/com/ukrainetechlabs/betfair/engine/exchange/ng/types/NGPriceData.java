// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Price data to return in a market book.
 *
 * @since 6.0.2
 */
public enum NGPriceData {
    /**
     * Amounts available in the Betfair Starting Price auction.
     */
    SP_AVAILABLE,
    /**
     * Amounts traded in the Betfair Starting Price auction.
     */
    SP_TRADED,
    /**
     * The best prices available for each runner, to the requested depth.
     */
    EX_BEST_OFFERS,
    /**
     * All prices available for each runner. Takes precedence over {@link #EX_BEST_OFFERS}.
     */
    EX_ALL_OFFERS,
    /**
     * Amounts traded on the exchange.
     */
    EX_TRADED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGPriceData safeValueOf(String s) {
        return SafeEnum.valueOf(NGPriceData.class, s);
    }
}
