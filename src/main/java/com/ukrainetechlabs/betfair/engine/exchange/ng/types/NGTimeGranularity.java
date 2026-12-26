// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * The length of the time ranges returned by {@link
 * com.ukrainetechlabs.betfair.engine.exchange.ng.IBettingAPI#listTimeRanges listTimeRanges}.
 *
 * @since 6.0.15
 */
public enum NGTimeGranularity {
    /**
     * Ranges of a day.
     */
    DAYS,
    /**
     * Ranges of an hour.
     */
    HOURS,
    /**
     * Ranges of a minute.
     */
    MINUTES;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGTimeGranularity safeValueOf(String s) {
        return SafeEnum.valueOf(NGTimeGranularity.class, s);
    }
}
