// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGKeepAliveResponse;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGLogoutResponse;

import java.io.IOException;

/**
 * The session of a client: its credentials, and the keep-alive and logout operations of
 * the Betfair login and session management.
 * <p>
 * Extend the session of a client made from a session token got elsewhere, then log out:
 * {@snippet :
 * BetfairAPINGClient client = new BetfairAPINGClient(
 *         ExchangeJurisdiction.INTERNATIONAL, appKey, sessionToken);
 * NGKeepAliveResponse keepAlive = client.keepAlive();
 * if (!keepAlive.isSuccessfulKeepAlive()) {
 *     System.out.println("The session is lost: " + keepAlive.getError());
 * }
 *
 * client.logout();
 * }
 *
 * @see IBetfairExchangeAPING
 * @since 6.0.48
 */
public interface ISessionAPI {

    /**
     * {@return the session token sent with each call} Empty after {@link #logout()}.
     */
    String getSessionToken();

    /**
     * Sets the session token sent with each call, for example one got from a login made outside
     * this library.
     *
     * @param token the session token
     */
    void setSessionToken(String token);

    /**
     * {@return the application key sent with each call}
     */
    String getAppKey();

    /**
     * {@return the jurisdiction whose login, keep-alive and logout endpoints this client uses}
     */
    ExchangeJurisdiction getJurisdiction();

    /**
     * Extends the session.
     * <p>
     * On success, the token returned by Betfair replaces the session token of this client. On
     * failure, the client keeps its token.
     *
     * @return the keep-alive result
     * @throws IOException if the call fails, for example on a network error
     */
    NGKeepAliveResponse keepAlive() throws IOException;

    /**
     * Logs out of Betfair and ends the session.
     * <p>
     * The session token of this client is cleared even if Betfair reports a failure, but not if the
     * call throws.
     *
     * @return the logout result
     * @throws IOException if the call fails, for example on a network error
     */
    NGLogoutResponse logout() throws IOException;
}
