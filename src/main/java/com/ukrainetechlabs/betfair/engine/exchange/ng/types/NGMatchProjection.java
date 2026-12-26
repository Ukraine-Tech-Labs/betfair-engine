// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * How the matches of the account's orders are rolled up in a market book.
 *
 * @since 6.0.2
 */
public enum NGMatchProjection {
    /**
     * No rollup: the raw match fragments.
     */
    NO_ROLLUP,
    /**
     * Matched amounts rolled up by distinct matched price, per side.
     */
    ROLLED_UP_BY_PRICE,
    /**
     * Matched amounts rolled up by average matched price, per side.
     */
    ROLLED_UP_BY_AVG_PRICE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMatchProjection safeValueOf(String s) {
        return SafeEnum.valueOf(NGMatchProjection.class, s);
    }
}
