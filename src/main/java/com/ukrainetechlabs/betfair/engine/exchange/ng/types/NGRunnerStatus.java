// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of a runner.
 *
 * @since 6.0.2
 */
public enum NGRunnerStatus {
    /**
     * Active.
     */
    ACTIVE,
    /**
     * Won.
     */
    WINNER,
    /**
     * Placed. Each-way markets only.
     */
    PLACED,
    /**
     * Lost.
     */
    LOSER,
    /**
     * Removed greyhound. Greyhound markets always have the same number of traps, and the trap of a
     * removed dog is shown as vacant.
     */
    REMOVED_VACANT,
    /**
     * Removed.
     */
    REMOVED,
    /**
     * Hidden from the market, in horse racing, when the horse holds no official entry after an
     * entry stage. The prices of matched bets on it are set to 1.0.
     */
    HIDDEN;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGRunnerStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGRunnerStatus.class, s);
    }
}
