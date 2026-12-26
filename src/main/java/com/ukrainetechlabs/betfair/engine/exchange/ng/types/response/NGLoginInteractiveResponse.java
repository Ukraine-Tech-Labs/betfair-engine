// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLoginError;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLoginStatus;

/**
 * Result of an interactive login through the API login endpoint.
 *
 * @since 6.0.2
 */
public class NGLoginInteractiveResponse extends NGLoginResponse {
    private String token;
    private NGLoginStatus status;
    private NGLoginError error;
    private String product;
    private String lastLoginDate;

    private NGLoginInteractiveResponse() {
    }

    /**
     * {@return the status of the login, or {@code null} if absent or unknown to this library}
     */
    public NGLoginStatus getStatus() {
        return status;
    }

    /**
     * {@return the session token as Betfair sent it, or {@code null}} Betfair creates a session only with
     * {@link NGLoginStatus#SUCCESS} or {@link NGLoginStatus#LIMITED_ACCESS}.
     *
     * @since 6.0.22
     */
    public String getToken() {
        return token;
    }

    /**
     * {@return why the login failed or, with {@link NGLoginStatus#LIMITED_ACCESS}, why access is
     * limited; {@code null} if Betfair gave no reason or one this library does not know}
     *
     * @since 6.0.8
     */
    public NGLoginError getError() {
        return error;
    }

    /**
     * {@return the application key the login was for}
     */
    public String getProduct() {
        return product;
    }

    /**
     * {@return the date and time of the user's previous login, as Betfair sends it, in the form
     * {@code dd/MM/yyyy HH:mm:ss}, or {@code null}} Betfair returns it for the Italian and Brazilian
     * jurisdictions only.
     *
     * @since 6.0.8
     */
    public String getLastLoginDate() {
        return lastLoginDate;
    }

    // The outcome of the login, for logs; the token is left out on purpose
    @Override
    public String toString() {
        return "NGLoginInteractiveResponse{status=" + status + ", error=" + error + '}';
    }
}
