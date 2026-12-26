// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * What happens to the unmatched part of an order when the market turns in-play.
 *
 * @since 6.0.2
 */
public enum NGPersistenceType {
    /**
     * Cancel the order.
     */
    LAPSE,
    /**
     * Keep the order in the in-play market until it is matched or cancelled by the customer.
     */
    PERSIST,
    /**
     * Put the order into the Betfair Starting Price auction.
     */
    MARKET_ON_CLOSE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGPersistenceType safeValueOf(String s) {
        return SafeEnum.valueOf(NGPersistenceType.class, s);
    }
}
