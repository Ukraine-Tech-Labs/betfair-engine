// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Execution state of an order.
 *
 * @since 6.0.2
 */
public enum NGOrderStatus {
    /**
     * An asynchronous order not processed yet.
     */
    PENDING,
    /**
     * No unmatched part left.
     */
    EXECUTION_COMPLETE,
    /**
     * An unmatched part is left.
     */
    EXECUTABLE,
    /**
     * No longer available for execution because of its time in force. A fill-or-kill order that
     * could not be filled.
     */
    EXPIRED;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGOrderStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGOrderStatus.class, s);
    }
}
