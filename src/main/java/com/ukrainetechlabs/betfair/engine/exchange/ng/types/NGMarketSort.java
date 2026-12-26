// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Order of the markets returned by a market catalogue request.
 *
 * @since 6.0.2
 */
public enum NGMarketSort {
    /**
     * Lowest traded volume first.
     */
    MINIMUM_TRADED,
    /**
     * Highest traded volume first.
     */
    MAXIMUM_TRADED,
    /**
     * Lowest amount available to match first.
     */
    MINIMUM_AVAILABLE,
    /**
     * Highest amount available to match first.
     */
    MAXIMUM_AVAILABLE,
    /**
     * Earliest expected start time first.
     */
    FIRST_TO_START,
    /**
     * Latest expected start time first.
     */
    LAST_TO_START;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMarketSort safeValueOf(String s) {
        return SafeEnum.valueOf(NGMarketSort.class, s);
    }
}
