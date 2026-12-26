// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * How the smaller available amounts of a market book are rolled up.
 *
 * @since 6.0.2
 */
public enum NGRollupModel {
    /**
     * Roll up smaller available amounts by stake.
     */
    STAKE,
    /**
     * Roll up smaller available amounts by payout.
     */
    PAYOUT,
    /**
     * No roll up: all smaller available amounts are displayed.
     */
    NONE;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGRollupModel safeValueOf(String s) {
        return SafeEnum.valueOf(NGRollupModel.class, s);
    }
}
