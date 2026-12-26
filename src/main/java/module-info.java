// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

/**
 * Java client for the Betfair Exchange API-NG.
 * <p>
 * The entry point is {@link com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient}. Log in
 * with one of its static {@code login*} methods to get a client bound to a session, then call the
 * API operations declared in {@link com.ukrainetechlabs.betfair.engine.exchange.ng.IBetfairExchangeAPING}.
 * The client keeps the answer of its login, see
 * {@link com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient#getLoginResponse()}.
 * Requests and responses are the {@code NG*} classes in
 * {@link com.ukrainetechlabs.betfair.engine.exchange.ng.types} and its {@code request} and
 * {@code response} subpackages. Their names follow the Betfair API-NG reference. Responses are
 * read-only: they hold what Betfair sent, and the lists and maps they return cannot be modified.
 * <p>
 * Log in, list the event types, log out:
 * {@snippet :
 * BetfairAPINGClient client = BetfairAPINGClient.loginInteractive(
 *         ExchangeJurisdiction.INTERNATIONAL, appKey, username, password);
 * if (client.getLoginResponse() instanceof NGLoginInteractiveResponse login
 *         && login.getStatus() == NGLoginStatus.LIMITED_ACCESS) {
 *     System.out.println("The account has limited access: " + login.getError());
 * }
 *
 * List<NGEventTypeResult> results = client.listEventTypes(new NGListEventTypesRequest());
 * for (NGEventTypeResult result : results) {
 *     NGEventType eventType = result.getEventType();
 *     System.out.println(eventType.getName() + ": " + result.getMarketCount() + " markets");
 * }
 *
 * client.logout();
 * }
 * <p>
 * The library logs through SLF4J, under the loggers of its classes: add an SLF4J provider to see
 * its output. It does not log the HTTP traffic: add a logging interceptor to the OkHttp client of
 * {@code EngineConfig}.
 *
 * @see <a href="https://docs.developer.betfair.com/">Betfair Developer Program</a>
 * @since 6.0.2
 */
module com.ukrainetechlabs.betfair.engine {
    requires java.base;

    requires com.google.gson;
    requires transitive okhttp3;
    requires retrofit2;
    requires retrofit2.converter.gson;
    requires org.slf4j;

    // The public API. The services packages are internal: not exported, only opened below for reflection
    exports com.ukrainetechlabs.betfair.engine;
    exports com.ukrainetechlabs.betfair.engine.exchange.ng;
    exports com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions;
    exports com.ukrainetechlabs.betfair.engine.exchange.ng.types;
    exports com.ukrainetechlabs.betfair.engine.exchange.ng.types.request;
    exports com.ukrainetechlabs.betfair.engine.exchange.ng.types.response;
    exports com.ukrainetechlabs.betfair.engine.exchange.stream;
    exports com.ukrainetechlabs.betfair.engine.games;

    // Gson and Retrofit reach the NG types and the service interfaces by reflection
    opens com.ukrainetechlabs.betfair.engine to com.google.gson, retrofit2, retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng to com.google.gson, retrofit2, retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions to com.google.gson, retrofit2, retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.account to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.betting to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.login to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.navigation to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.scores to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.services.vendor to com.google.gson, retrofit2,
            retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.types to com.google.gson, retrofit2, retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.types.request to com.google.gson, retrofit2, retrofit2.converter.gson;
    opens com.ukrainetechlabs.betfair.engine.exchange.ng.types.response to com.google.gson, retrofit2, retrofit2.converter.gson;
}
