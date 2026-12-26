// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLoginError;

/**
 * Result of a non-interactive login. Betfair answers {@code SUCCESS} with a session token, or the
 * reason the login failed; there is no status as for the interactive login.
 *
 * @since 6.0.2
 */
public class NGLoginNonInteractiveResponse extends NGLoginResponse {

    private String sessionToken;
    // SUCCESS, or the reason the login failed
    private String loginStatus;

    private NGLoginNonInteractiveResponse() {
    }

    /**
     * {@return the session token, or {@code null}} Betfair sends one only when the login status is
     * {@code SUCCESS}.
     */
    public String getSessionToken() {
        return sessionToken;
    }

    /**
     * {@return the login status as Betfair sent it: {@code SUCCESS}, or the reason the login failed,
     * such as {@code INVALID_USERNAME_OR_PASSWORD}; {@code null} if absent} The reasons are the values
     * of {@link NGLoginError}.
     *
     * @since 6.0.22
     */
    public String getLoginStatus() {
        return loginStatus;
    }

    // The outcome of the login, for logs; the token is left out on purpose
    @Override
    public String toString() {
        return "NGLoginNonInteractiveResponse{loginStatus=" + loginStatus + '}';
    }
}
