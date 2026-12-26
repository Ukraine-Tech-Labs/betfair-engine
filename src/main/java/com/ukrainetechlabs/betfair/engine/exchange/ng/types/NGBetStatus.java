// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of a settled order, the {@code betStatus} of a cleared orders request.
 *
 * @since 6.0.2
 */
public enum NGBetStatus {
    /**
     * A matched bet that was settled normally.
     */
    SETTLED,
    /**
     * A matched bet that Betfair voided, before, during or after settlement.
     */
    VOIDED,
    /**
     * An unmatched bet that Betfair cancelled, for example when the market turned in-play.
     */
    LAPSED,
    /**
     * An unmatched bet that the customer cancelled.
     */
    CANCELLED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGBetStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGBetStatus.class, s);
    }
}
