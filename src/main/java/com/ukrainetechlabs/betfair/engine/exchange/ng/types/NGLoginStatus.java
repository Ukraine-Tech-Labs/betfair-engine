// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SafeEnum;

/**
 * Status of an interactive login through the API login endpoint. The non-interactive login has no
 * status: it gives a session token or an {@link NGLoginError}.
 *
 * @since 6.0.2
 */
public enum NGLoginStatus {
    /**
     * The login succeeded. A session is created.
     */
    SUCCESS,
    /**
     * Access is limited, for example the account can log in but cannot bet because it is suspended.
     * A session is created; the error tells why access is limited.
     */
    LIMITED_ACCESS,
    /**
     * The login is restricted, for example a 2-Step Authentication code is required. No session is
     * created; the error tells why.
     */
    LOGIN_RESTRICTED,
    /**
     * The login failed for any other reason. No session is created; the error tells why.
     */
    FAIL;

    /**
     * Converts a Betfair value to a constant without throwing. A value unknown to this library is
     * logged as a warning.
     *
     * @param s the value sent by Betfair
     * @return the constant named {@code s}, or {@code null} if {@code s} is {@code null} or unknown
     */
    public static NGLoginStatus safeValueOf(String s) {
        return SafeEnum.valueOf(NGLoginStatus.class, s);
    }
}
