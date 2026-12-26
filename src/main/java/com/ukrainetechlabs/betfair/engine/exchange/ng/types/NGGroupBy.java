// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Grouping of the settled orders returned by a cleared orders request.
 *
 * @since 6.0.2
 */
public enum NGGroupBy {
    /**
     * Settled profit and loss, commission paid and number of bets, per event type.
     */
    EVENT_TYPE,
    /**
     * Settled profit and loss, commission paid and number of bets, per event.
     */
    EVENT,
    /**
     * Settled profit and loss, commission paid and number of bets, per market. Lapsed and cancelled
     * bets are left out.
     */
    MARKET,
    /**
     * Averaged settled profit and loss and number of bets, per side of each runner of a market.
     * Settled and voided bets only.
     */
    SIDE,
    /**
     * Each bet on its own. The only grouping that returns lapsed and cancelled bets.
     */
    BET;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGGroupBy safeValueOf(String s) {
        return SafeEnum.valueOf(NGGroupBy.class, s);
    }
}
