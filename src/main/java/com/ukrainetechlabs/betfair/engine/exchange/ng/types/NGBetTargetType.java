// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * What the bet target size of a limit order sets. Betfair computes the size of the bet from it.
 * Not allowed on line markets.
 *
 * @see NGLimitOrder#NGLimitOrder(NGBetTargetType, double, double)
 * @since 6.0.3
 */
public enum NGBetTargetType {
    /**
     * The profit of the backer: the payout minus the size. For a lay bet, this is its liability.
     */
    BACKERS_PROFIT,
    /**
     * The total payout: the size plus the profit of the backer.
     */
    PAYOUT;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGBetTargetType safeValueOf(String s) {
        return SafeEnum.valueOf(NGBetTargetType.class, s);
    }
}
