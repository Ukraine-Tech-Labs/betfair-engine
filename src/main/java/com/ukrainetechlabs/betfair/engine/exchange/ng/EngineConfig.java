// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import okhttp3.OkHttpClient;

/**
 * The settings of the library for all clients of this process (JVM), applied with
 * {@link BetfairAPINGClient#configure(EngineConfig)}:
 * {@snippet :
 * BetfairAPINGClient.configure(new EngineConfig()
 *         .maxConcurrentRequestsInFlight(3)
 *         .maxPlaceInstructionsPerSecond(1000));
 * }
 * A new config holds the defaults: no limit on the requests in flight, no limit on the place
 * instructions per second, the library's own HTTP client. Each method sets one setting and returns
 * this config.
 *
 * @since 6.0.42
 */
public final class EngineConfig {
    private int maxConcurrentRequestsInFlight;
    private int maxPlaceInstructionsPerSecond;
    private OkHttpClient okHttpClient;

    /**
     * Creates a config with the defaults.
     */
    public EngineConfig() {
    }

    /**
     * Sets the most Betfair requests in flight. A call over the limit waits until an earlier one
     * finishes, instead of failing.
     * <p>
     * Betfair rejects some requests with {@code TOO_MANY_REQUESTS} when too many of them are in
     * flight (sent, not yet answered) for one account: 3 at a time. These calls count, all in one
     * pool:
     * <ul>
     * <li>{@link BetfairAPINGClient#listMarketBook listMarketBook}, only with an order projection or
     * a match projection;</li>
     * <li>{@link BetfairAPINGClient#listCurrentOrders listCurrentOrders};</li>
     * <li>{@link BetfairAPINGClient#listMarketProfitAndLoss listMarketProfitAndLoss};</li>
     * <li>{@link BetfairAPINGClient#listClearedOrders listClearedOrders}.</li>
     * </ul>
     * Betfair counts {@code listClearedOrders} in a pool of its own; one pool is stricter, never
     * looser. Other calls are not counted.
     * <p>
     * The default is 0: no limit. The recommended value is 3, Betfair's limit. The pool is kept per
     * process. Several processes using one account each get the full pool; keeping their sum within
     * the Betfair limit is up to the application.
     *
     * @param maxRequests the most requests in flight, or 0 for no limit, the default
     * @return this config
     * @throws IllegalArgumentException if {@code maxRequests} is negative
     * @see <a href="https://support.developer.betfair.com/hc/en-us/articles/360000406111-Why-am-I-receiving-the-TOO-MANY-REQUESTS-error">Why am I receiving the TOO_MANY_REQUESTS error?</a>
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions">Betting Exceptions: TOO_MANY_REQUESTS</a>
     */
    public EngineConfig maxConcurrentRequestsInFlight(int maxRequests) {
        if (maxRequests < 0) {
            throw new IllegalArgumentException("maxRequests must not be negative: " + maxRequests);
        }
        this.maxConcurrentRequestsInFlight = maxRequests;
        return this;
    }

    /**
     * Sets the most instructions per second that
     * {@link BetfairAPINGClient#placeOrders BetfairAPINGClient.placeOrders} sends. A call waits while
     * sending its instructions would go over the rate.
     * <p>
     * The default is 0: no limit. The recommended value is 1000. Betfair rejects {@code placeOrders},
     * {@code cancelOrders}, {@code replaceOrders} and {@code updateOrders} with
     * {@code TOO_MANY_REQUESTS} when more than 1000 instructions are submitted in one second. Only
     * placing is limited here: cancel, replace and update instructions also count toward the 1000 of
     * Betfair, but are not held back.
     * <p>
     * No second sees more instructions than the rate: up to a fifth of it goes at once, the rest
     * flows at the remaining four fifths. A request larger than a fifth goes when a fifth is free,
     * and the calls after it wait for the excess.
     * <p>
     * The rate is kept per process. Several processes using one account each get the full rate;
     * keeping their sum within the Betfair limit is up to the application.
     *
     * @param instructionsPerSecond the rate, or 0 for no limit, the default
     * @return this config
     * @throws IllegalArgumentException if {@code instructionsPerSecond} is negative
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687450/Betting+Exceptions">Betting Exceptions: TOO_MANY_REQUESTS</a>
     */
    public EngineConfig maxPlaceInstructionsPerSecond(int instructionsPerSecond) {
        if (instructionsPerSecond < 0) {
            throw new IllegalArgumentException("instructionsPerSecond must not be negative: " + instructionsPerSecond);
        }
        this.maxPlaceInstructionsPerSecond = instructionsPerSecond;
        return this;
    }

    /**
     * Sets the OkHttp client the HTTP calls are built on. By default the library makes a client of
     * its own: OkHttp's defaults, gzip included, with a connect, read and write timeout of 15
     * seconds each, longer than the longest in-play bet delay.
     * <p>
     * The calls take the settings of this client: other timeouts, no gzip (an interceptor that
     * sets {@code Accept-Encoding: identity}), a proxy, the TLS. For example a socket factory from a
     * TLS provider that offers the post-quantum key exchange {@code X25519MLKEM768}:
     * {@snippet :
     * BetfairAPINGClient.configure(new EngineConfig().okHttpClient(new OkHttpClient.Builder()
     *         .sslSocketFactory(factory, trustManager)
     *         .build()));
     * }
     * A new client replaces the previous one for the calls that follow, and the library closes the
     * idle connections of the previous one; a call already in flight finishes on its connection.
     * Sessions stay valid: a session token does not depend on the connection.
     * <p>
     * The library builds its calls with {@link OkHttpClient#newBuilder() client.newBuilder()}, so
     * they share with the rest of the application:
     * <ul>
     * <li>the connection pool and the threads;</li>
     * <li>the proxy, the DNS, the TLS settings and the certificate pinning;</li>
     * <li>the interceptors and the event listener;</li>
     * <li>the timeouts and gzip.</li>
     * </ul>
     * Over that the library adds, for its calls only, the {@code Accept: application/json} and
     * {@code Connection: keep-alive} headers, after the interceptors of the client. The client
     * itself does not change.
     * <p>
     * The library does not log the HTTP traffic: add a {@code HttpLoggingInterceptor} of
     * {@code com.squareup.okhttp3:logging-interceptor} to this client. It shows the session token and
     * the application key unless told to hide the {@code X-Authentication} and
     * {@code X-Application} headers; the body of a keep-alive answer holds the session token.
     * <p>
     * The certificate login of {@link BetfairAPINGClient#loginNonInteractive loginNonInteractive} is
     * built on this client too, with its own TLS settings.
     *
     * @param client the client to build the calls on, or {@code null} for a client of the library,
     *               the default
     * @return this config
     */
    public EngineConfig okHttpClient(OkHttpClient client) {
        this.okHttpClient = client;
        return this;
    }

    /**
     * {@return the most Betfair requests in flight, or 0 if there is no limit}
     */
    public int getMaxConcurrentRequestsInFlight() {
        return maxConcurrentRequestsInFlight;
    }

    /**
     * {@return the most place instructions per second, or 0 if there is no limit}
     */
    public int getMaxPlaceInstructionsPerSecond() {
        return maxPlaceInstructionsPerSecond;
    }

    /**
     * {@return the OkHttp client of the calls, or {@code null} for the library's own}
     */
    public OkHttpClient getOkHttpClient() {
        return okHttpClient;
    }
}
