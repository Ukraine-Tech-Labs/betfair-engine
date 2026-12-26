// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers;

/**
 * Per-call snapshot of how to talk to Betfair: credentials plus transport
 * settings. Created by {@code BetfairAPINGClient} at the start of each public
 * method; services must not store it.
 *
 * {@code endpoint} is chosen by the caller. Most operations use the exchange
 * API URL; keepAlive, logout and login use a different URL from the same
 * {@code ExchangeJurisdiction}. Use {@link #withEndpoint(String)} for those.
 */
public record RequestContext(
        String appKey,
        String sessionToken,
        String endpoint) {

    public RequestContext withEndpoint(String endpoint) {
        return new RequestContext(appKey, sessionToken, endpoint);
    }
}
