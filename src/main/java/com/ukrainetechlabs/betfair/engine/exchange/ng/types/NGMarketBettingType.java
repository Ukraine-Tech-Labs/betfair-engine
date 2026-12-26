// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Betting type of a market.
 *
 * @since 6.0.2
 */
public enum NGMarketBettingType {
    /**
     * An odds market: any market that is none of the other types.
     */
    ODDS,
    /**
     * A line market. Prices are the line positions in the range of the market, at even-money odds
     * of 2.0. A {@link NGSide#LAY LAY} bet buys the line and a {@link NGSide#BACK BACK} bet sells
     * it.
     */
    LINE,
    /**
     * A traditional Asian handicap market, of the market type {@code ASIAN_HANDICAP}.
     */
    ASIAN_HANDICAP_DOUBLE_LINE,
    /**
     * An Asian single line market, which can have no winners or several, for example of the market
     * type {@code TOTAL_GOALS}.
     */
    ASIAN_HANDICAP_SINGLE_LINE,
    /**
     * A range market. Deprecated by Betfair.
     *
     * @since 6.0.3
     */
    RANGE,
    /**
     * A Sportsbook odds market. Deprecated by Betfair.
     *
     * @since 6.0.3
     */
    FIXED_ODDS;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMarketBettingType safeValueOf(String s) {
        return SafeEnum.valueOf(NGMarketBettingType.class, s);
    }
}
