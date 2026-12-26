// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of activating or cancelling an application subscription: the Betfair {@code Status}. A
 * refused call comes as an exception, not as a status.
 *
 * @since 6.0.2
 */
public enum NGStatus {
    /**
     * The subscription was activated or cancelled.
     */
    SUCCESS;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGStatus.class, s);
    }
}
