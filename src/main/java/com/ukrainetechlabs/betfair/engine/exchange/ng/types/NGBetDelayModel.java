// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Bet delay model applied to a market.
 *
 * @since 6.0.21
 */
public enum NGBetDelayModel {
    /**
     * On an in-play market with a bet delay, an order that is sure not to match at once is accepted
     * straight away, without the bet delay wait. Only a plain {@code LIMIT} order with the persistence
     * {@code LAPSE} qualifies; {@code timeInForce}, {@code minFillSize} and {@code betTargetType} must
     * be omitted.
     */
    PASSIVE,
    /**
     * The in-play bet delay varies while the market is in play. Betfair currently returns it for
     * tennis markets only.
     */
    DYNAMIC;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGBetDelayModel safeValueOf(String s) {
        return SafeEnum.valueOf(NGBetDelayModel.class, s);
    }
}
