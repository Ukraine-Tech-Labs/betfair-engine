// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Data to return in a market catalogue. Data not selected is left out.
 *
 * @since 6.0.2
 */
public enum NGMarketProjection {
    /**
     * The competition.
     */
    COMPETITION,
    /**
     * The event.
     */
    EVENT,
    /**
     * The event type.
     */
    EVENT_TYPE,
    /**
     * The start time.
     */
    MARKET_START_TIME,
    /**
     * The market description.
     */
    MARKET_DESCRIPTION,
    /**
     * The runners.
     */
    RUNNER_DESCRIPTION,
    /**
     * The runner metadata. Also returns the runners, as {@link #RUNNER_DESCRIPTION} does.
     */
    RUNNER_METADATA;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMarketProjection safeValueOf(String s) {
        return SafeEnum.valueOf(NGMarketProjection.class, s);
    }
}
