// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Order of the orders returned by an orders request.
 *
 * @since 6.0.2
 */
public enum NGOrderBy {
    /**
     * By placed time, then bet id. Deprecated by Betfair: use {@link #BY_PLACE_TIME}.
     */
    BY_BET,
    /**
     * By market id, then placed time, then bet id.
     */
    BY_MARKET,
    /**
     * By the time of the last matched fragment, then placed time, then bet id. Leaves out unmatched
     * orders. The date range of the request applies to the matched date.
     */
    BY_MATCH_TIME,
    /**
     * By placed time, then bet id. The date range of the request applies to the placed date.
     */
    BY_PLACE_TIME,
    /**
     * By the time of the last settled fragment, then last matched time, then placed time, then bet
     * id. Leaves out orders that are not settled. The date range of the request applies to the
     * settled date.
     */
    BY_SETTLED_TIME,
    /**
     * By the time of the last voided fragment, then last matched time, then placed time, then bet
     * id. Leaves out orders that are not voided. The date range of the request applies to the
     * voided date.
     */
    BY_VOID_TIME;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGOrderBy safeValueOf(String s) {
        return SafeEnum.valueOf(NGOrderBy.class, s);
    }
}
