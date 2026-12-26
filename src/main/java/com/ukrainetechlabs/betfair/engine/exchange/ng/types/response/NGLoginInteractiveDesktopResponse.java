// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLoginError;

/**
 * Result of an interactive login through the Betfair login page: the form the page posts to the
 * redirect URL. It has the session token {@code ssoid} after a login, or {@code errorCode} if the
 * login failed; there is no status as for the interactive login API.
 *
 * @since 6.0.50
 */
public class NGLoginInteractiveDesktopResponse extends NGLoginResponse {
    private String ssoid;
    private NGLoginError errorCode;
    private String lastLoginDate;

    private NGLoginInteractiveDesktopResponse() {
    }

    /**
     * {@return the session token the login page posted as {@code ssoid}, or {@code null}}
     */
    public String getSsoid() {
        return ssoid;
    }

    /**
     * {@return why the login failed, as the login page posted it in {@code errorCode}, or {@code
     * null}}
     */
    public NGLoginError getErrorCode() {
        return errorCode;
    }

    /**
     * {@return the date and time of the user's previous login, as Betfair sends it, or {@code null}}
     * Betfair returns it for the Italian and Brazilian jurisdictions only.
     */
    public String getLastLoginDate() {
        return lastLoginDate;
    }

    // The outcome of the login, for logs; the token is left out on purpose
    @Override
    public String toString() {
        return "NGLoginInteractiveDesktopResponse{errorCode=" + errorCode + '}';
    }
}
