// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of an order request: the Betfair {@code ExecutionReportStatus}.
 *
 * @since 6.0.13
 */
public enum NGExecutionReportStatus {
    /**
     * The order was processed successfully.
     */
    SUCCESS,
    /**
     * The order failed.
     */
    FAILURE,
    /**
     * The order was accepted, but at least one, possibly all, of its instructions failed. Replace,
     * cancel and update orders; place orders too when Best Execution is switched off.
     */
    PROCESSED_WITH_ERRORS,
    /**
     * The order timed out, and the state of the bets is unknown. Check the current orders before
     * placing more: a timed out bet may take up to 15 seconds to appear.
     */
    TIMEOUT;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGExecutionReportStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGExecutionReportStatus.class, s);
    }
}
