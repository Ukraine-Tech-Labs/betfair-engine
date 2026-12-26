// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Result of an account statement item, in its legacy data.
 *
 * @since 6.0.19
 */
public enum NGWinLose {
    /**
     * The record was affected by an unsettlement. It does not change the balance: it only marks the
     * record as one to be corrected.
     */
    RESULT_ERR,
    /**
     * A correction to the balance that reverses records shown in error. If commission was paid on
     * the original settlement, a second such record reverses the commission.
     */
    RESULT_FIX,
    /**
     * Loss.
     */
    RESULT_LOST,
    /**
     * Amounts relating to commission payments.
     */
    RESULT_NOT_APPLICABLE,
    /**
     * Won.
     */
    RESULT_WON,
    /**
     * Betfair restored to the account the funds it had received from it in commission.
     */
    COMMISSION_REVERSAL;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     * @since 6.0.20
     */
    public static NGWinLose safeValueOf(String s) {
        return SafeEnum.valueOf(NGWinLose.class, s);
    }
}
