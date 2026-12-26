// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Type of the market of an account statement item, in its legacy data.
 *
 * @since 6.0.19
 */
public enum NGMarketType {
    /**
     * Asian handicap.
     */
    A,
    /**
     * Line market.
     */
    L,
    /**
     * Odds market.
     */
    O,
    /**
     * Range market.
     */
    R,
    /**
     * The market does not have an applicable market type, as for deposits and withdrawals.
     */
    NOT_APPLICABLE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMarketType safeValueOf(String s) {
        return SafeEnum.valueOf(NGMarketType.class, s);
    }
}
