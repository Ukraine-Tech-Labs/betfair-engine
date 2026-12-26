// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Items to include in an account statement.
 *
 * @since 6.0.2
 */
public enum NGIncludeItem {
    /**
     * All items.
     */
    ALL,
    /**
     * Payments only.
     */
    DEPOSITS_WITHDRAWALS,
    /**
     * Exchange bets only.
     */
    EXCHANGE,
    /**
     * Poker transactions only.
     */
    POKER_ROOM;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGIncludeItem safeValueOf(String s) {
        return SafeEnum.valueOf(NGIncludeItem.class, s);
    }
}
