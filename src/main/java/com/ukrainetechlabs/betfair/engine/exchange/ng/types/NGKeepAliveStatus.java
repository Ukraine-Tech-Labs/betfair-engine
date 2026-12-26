// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Result of a keep-alive call.
 *
 * @since 6.0.2
 */
public enum NGKeepAliveStatus {
    /**
     * The session was extended.
     */
    SUCCESS,
    /**
     * The session was not extended.
     */
    FAIL;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGKeepAliveStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGKeepAliveStatus.class, s);
    }
}
