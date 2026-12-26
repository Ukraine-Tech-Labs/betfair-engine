// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of a market.
 *
 * @since 6.0.2
 */
public enum NGMarketStatus {
    /**
     * Created but not yet available.
     */
    INACTIVE,
    /**
     * Open for betting.
     */
    OPEN,
    /**
     * Suspended and not available for betting.
     */
    SUSPENDED,
    /**
     * Settled and no longer available for betting.
     */
    CLOSED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGMarketStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGMarketStatus.class, s);
    }
}
