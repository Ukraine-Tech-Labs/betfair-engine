// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng;

import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventHierarchyRoot;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGExecutionReportStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketCatalogue;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBook;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGEventTypeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketTypeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCompetitionResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCountryCodeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProfitAndLoss;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRaceDetails;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRangeResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGVenueResult;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCompetitionsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCountriesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListTimeRangesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListVenuesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCancelExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGClearedOrderSummaryReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGCurrentOrderSummaryReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGPlaceExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGReplaceExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGUpdateExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.exceptions.LAPINGException;

import java.io.IOException;
import java.util.List;

/**
 * Operations of the Betfair Betting API, with the navigation menu and the Race Status API.
 * Betfair errors are thrown as {@link LAPINGException}.
 * <p>
 * List up to ten football Match Odds markets, then get their best prices:
 * {@snippet :
 * NGMarketFilter filter = new NGMarketFilter();
 * filter.addEventTypeId("1"); // football
 * filter.addMarketTypeCode("MATCH_ODDS");
 * NGListMarketCatalogueRequest catalogueRequest = new NGListMarketCatalogueRequest();
 * catalogueRequest.setFilter(filter);
 * catalogueRequest.setMaxResults(10);
 * List<NGMarketCatalogue> markets = client.listMarketCatalogue(catalogueRequest);
 *
 * NGPriceProjection prices = new NGPriceProjection();
 * prices.addPriceData(NGPriceData.EX_BEST_OFFERS);
 * NGListMarketBookRequest bookRequest = new NGListMarketBookRequest();
 * bookRequest.setPriceProjection(prices);
 * for (NGMarketCatalogue market : markets) {
 *     bookRequest.addMarketId(market.getMarketId());
 * }
 * for (NGMarketBook book : client.listMarketBook(bookRequest)) {
 *     for (NGRunner runner : book.getRunners()) {
 *         System.out.println(runner.getSelectionId() + ": last traded at " + runner.getLastPriceTraded());
 *     }
 * }
 * }
 *
 * @see IBetfairExchangeAPING
 * @since 6.0.48
 */
public interface IBettingAPI {

    /**
     * Lists the event types, that is the sports, that have markets selected by the filter of the
     * request.
     *
     * @param request the market filter
     * @return the event types found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGEventTypeResult> listEventTypes(NGListEventTypesRequest request) throws IOException, LAPINGException;

    /**
     * Lists the competitions, for example a football league, that have markets selected by the
     * filter of the request.
     *
     * @param request the market filter
     * @return the competitions found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGCompetitionResult> listCompetitions(NGListCompetitionsRequest request) throws IOException, LAPINGException;

    /**
     * Lists the time ranges, of the length set in the request, of the markets selected by the
     * filter of the request: for example from 3 PM to 4 PM, or from August 14 to August 15.
     *
     * @param request the market filter and the length of the ranges
     * @return the time ranges found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGTimeRangeResult> listTimeRanges(NGListTimeRangesRequest request) throws IOException, LAPINGException;

    /**
     * Lists the events, for example football matches, that have markets selected by the filter of
     * the request.
     *
     * @param request the market filter
     * @return the events found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGEventResult> listEvents(NGListEventsRequest request) throws IOException, LAPINGException;

    /**
     * Lists the market types, for example {@code MATCH_ODDS}, of the markets selected by the filter
     * of the request.
     *
     * @param request the market filter
     * @return the market types found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGMarketTypeResult> listMarketTypes(NGListMarketTypesRequest request) throws IOException, LAPINGException;

    /**
     * Lists the countries of the markets selected by the filter of the request.
     *
     * @param request the market filter
     * @return the countries found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGCountryCodeResult> listCountries(NGListCountriesRequest request) throws IOException, LAPINGException;

    /**
     * Lists the venues, for example Cheltenham or Ascot, of the markets selected by the filter of
     * the request. Only horse racing and greyhound markets have a venue.
     *
     * @param request the market filter
     * @return the venues found, with their number of markets
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGVenueResult> listVenues(NGListVenuesRequest request) throws IOException, LAPINGException;

    /**
     * Lists the markets selected by the filter of the request, with the information that rarely
     * changes: names, runners, start times.
     * <p>
     * Betfair limits the data one call can ask for: the weight of the market projection times the number of markets must not exceed
     * 200. A call over the limit fails with {@code TOO_MUCH_DATA}.
     *
     * @param request the market filter, the projection and the number of markets to return
     * @return the markets found
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687478/Market+Data+Request+Limits">Market Data Request Limits</a>
     */
    List<NGMarketCatalogue> listMarketCatalogue(NGListMarketCatalogueRequest request) throws IOException, LAPINGException;

    /**
     * Gets the data of markets that changes: prices, traded volume, statuses of the market and
     * its runners, and the orders of the account.
     * <p>
     * A call with an order or match projection counts toward the requests in flight that
     * {@link EngineConfig#maxConcurrentRequestsInFlight(int)} limits; with a limit set,
     * further such calls wait.
     * <p>
     * Betfair limits the data one call can ask for: the weight of the price projection times the number of markets must not exceed
     * 200. A call over the limit fails with {@code TOO_MUCH_DATA}.
     *
     * @param request the market ids and the data to return
     * @return the markets found
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687478/Market+Data+Request+Limits">Market Data Request Limits</a>
     */
    List<NGMarketBook> listMarketBook(NGListMarketBookRequest request) throws IOException, LAPINGException;

    /**
     * Gets the dynamic data of one runner of one market: prices, the status of the market and the
     * runner, the traded volume, and the orders of the account. A runner that is not in the market
     * gives the market data only.
     * <p>
     * Betfair limits the data one call can ask for: the weight of the price projection times the number of markets must not exceed
     * 200. A call over the limit fails with {@code TOO_MUCH_DATA}.
     *
     * @param request the market, the runner and the data to return
     * @return the market found, with the runner
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687478/Market+Data+Request+Limits">Market Data Request Limits</a>
     */
    List<NGMarketBook> listRunnerBook(NGListRunnerBookRequest request) throws IOException, LAPINGException;

    /**
     * Gets the profit and loss of the account on each runner of open markets.
     * <p>
     * Counts toward the requests in flight that {@link EngineConfig#maxConcurrentRequestsInFlight(int)}
     * limits; with a limit set, further calls wait.
     * <p>
     * Betfair limits the data one call can ask for: the weight of the call times the number of markets must not exceed
     * 200. A call over the limit fails with {@code TOO_MUCH_DATA}.
     *
     * @param request the markets and the bets to count
     * @return the profit and loss per market
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     * @see <a href="https://betfair-developer-docs.atlassian.net/wiki/spaces/1smk3cen4v3lu3yomq5qye0ni/pages/2687478/Market+Data+Request+Limits">Market Data Request Limits</a>
     */
    List<NGMarketProfitAndLoss> listMarketProfitAndLoss(NGListMarketProfitAndLossRequest request) throws IOException, LAPINGException;

    /**
     * Lists the orders of the account that are not settled yet.
     * <p>
     * Counts toward the requests in flight that {@link EngineConfig#maxConcurrentRequestsInFlight(int)}
     * limits; with a limit set, further calls wait.
     *
     * @param request the orders to select, their order and the page to return
     * @return a page of the orders found
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGCurrentOrderSummaryReport listCurrentOrders(NGListCurrentOrdersRequest request) throws IOException, LAPINGException;

    /**
     * Lists the settled orders of the account, ordered by settled date.
     * <p>
     * Counts toward the requests in flight that {@link EngineConfig#maxConcurrentRequestsInFlight(int)}
     * limits; with a limit set, further calls wait.
     *
     * @param request the bet status and the orders to select
     * @return a page of the orders found
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGClearedOrderSummaryReport listClearedOrders(NGListClearedOrdersRequest request) throws IOException, LAPINGException;

    /**
     * Places orders on a market. Betfair places all the instructions of the request or none.
     * <p>
     * The request is sent as is, in one call. If it has more instructions than the account may send
     * in one call, Betfair returns a report with the status {@link NGExecutionReportStatus#FAILURE} and the error
     * code {@code TOO_MANY_INSTRUCTIONS}. {@link #maxOrdersToPlace()} gives the usual limit.
     * <p>
     * A call waits if a rate is set with {@link EngineConfig#maxPlaceInstructionsPerSecond(int)}.
     *
     * @param request the market and the place instructions
     * @return the execution report
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGPlaceExecutionReport placeOrders(NGPlaceOrdersRequest request) throws IOException, LAPINGException;

    /**
     * Cancels orders on a market, fully or in part.
     * <p>
     * A request without instructions cancels all unmatched orders of the account on the market.
     * <p>
     * The request is sent as is, in one call. If it has more instructions than the account may send
     * in one call, Betfair returns a report with the status {@link NGExecutionReportStatus#FAILURE} and the error
     * code {@code TOO_MANY_INSTRUCTIONS}. {@link #maxOrdersToCancel()} gives the usual limit.
     *
     * @param request the market and the cancel instructions
     * @return the execution report
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGCancelExecutionReport cancelOrders(NGCancelOrdersRequest request) throws IOException, LAPINGException;

    /**
     * Changes the price of unmatched orders. Betfair cancels each order and places a new one at
     * the new price.
     * <p>
     * The request is sent as is, in one call. If it has more instructions than the account may send
     * in one call, Betfair returns a report with the status {@link NGExecutionReportStatus#FAILURE} and the error
     * code {@code TOO_MANY_INSTRUCTIONS}. {@link #maxOrdersToReplace()} gives the usual limit.
     *
     * @param request the market and the replace instructions
     * @return the execution report
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGReplaceExecutionReport replaceOrders(NGReplaceOrdersRequest request) throws IOException, LAPINGException;

    /**
     * Changes the persistence type of unmatched orders, that is what happens to them when the
     * market turns in-play.
     * <p>
     * The request is sent as is, in one call. If it has more instructions than the account may send
     * in one call, Betfair returns a report with the status {@link NGExecutionReportStatus#FAILURE} and the error
     * code {@code TOO_MANY_INSTRUCTIONS}. {@link #maxOrdersToUpdate()} gives the usual limit.
     *
     * @param request the market and the update instructions
     * @return the execution report
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGUpdateExecutionReport updateOrders(NGUpdateOrdersRequest request) throws IOException, LAPINGException;

    /**
     * {@return the most place instructions Betfair accepts in one call, 200} The value is for the
     * {@link ExchangeJurisdiction#INTERNATIONAL} jurisdiction; other jurisdictions may have their own
     * values. For reference only: this library does not enforce it, and an account may have another
     * limit.
     */
    int maxOrdersToPlace();

    /**
     * {@return the most cancel instructions Betfair accepts in one call, 60} The value is for the
     * {@link ExchangeJurisdiction#INTERNATIONAL} jurisdiction; other jurisdictions may have their own
     * values. For reference only: this library does not enforce it, and an account may have another
     * limit.
     */
    int maxOrdersToCancel();

    /**
     * {@return the most replace instructions Betfair accepts in one call, 60} The value is for the
     * {@link ExchangeJurisdiction#INTERNATIONAL} jurisdiction; other jurisdictions may have their own
     * values. For reference only: this library does not enforce it, and an account may have another
     * limit.
     */
    int maxOrdersToReplace();

    /**
     * {@return the most update instructions Betfair accepts in one call, 60} The value is for the
     * {@link ExchangeJurisdiction#INTERNATIONAL} jurisdiction; other jurisdictions may have their own
     * values. For reference only: this library does not enforce it, and an account may have another
     * limit.
     */
    int maxOrdersToUpdate();

    /**
     * Gets the whole Betfair navigation tree: event types, groups, events, races and markets.
     *
     * @param locale the language of the names: {@code en}, {@code en_GB}, {@code da}, {@code de},
     *               {@code es}, {@code it}, {@code pt}, {@code ru} or {@code sv}, the locales Betfair
     *               supports. Betfair rejects any other with HTTP 400. Betfair requires it.
     * @return the root of the tree
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    NGEventHierarchyRoot getBetfairEventsHierarchy(String locale) throws IOException, LAPINGException;

    /**
     * Gets the progress of horse and greyhound races.
     *
     * @param request the meetings or races
     * @return the race details found
     * @throws LAPINGException if Betfair rejects the request
     * @throws IOException if the call fails for another reason, such as a network error
     */
    List<NGRaceDetails> listRaceDetails(NGListRaceDetailsRequest request) throws IOException, LAPINGException;
}
