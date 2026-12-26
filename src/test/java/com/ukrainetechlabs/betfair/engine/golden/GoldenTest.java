// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.golden;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import com.ukrainetechlabs.betfair.engine.exchange.ng.BetfairAPINGClient;
import com.ukrainetechlabs.betfair.engine.exchange.ng.ExchangeJurisdiction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.services.helpers.SuperService;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGCancelInstruction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGExBestOffersOverrides;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLimitOnCloseOrder;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGLimitOrder;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketBettingType;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketFilter;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketOnCloseOrder;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPersistenceType;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPlaceInstruction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPriceData;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGPriceProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGReplaceInstruction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRunnerId;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeRange;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGUpdateInstruction;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGBetStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGBetTargetType;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGGroupBy;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGIncludeItem;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMarketSort;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGMatchProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderBy;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderProjection;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGOrderType;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGRollupModel;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSide;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSortDir;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGSubscriptionStatus;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeGranularity;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGTimeInForce;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGWallet;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGActivateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCancelApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGCreateDeveloperAppKeysRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrencyRatesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountFundsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAffiliateRelationRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionHistoryRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetApplicationSubscriptionTokenRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGGetAccountStatementRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCompetitionsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCountriesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListCurrentOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListEventsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListApplicationSubscriptionTokensRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRunnerBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListTimeRangesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListVenuesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketCatalogueRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketProfitAndLossRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketTypesRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListRaceDetailsRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGUpdateApplicationSubscriptionRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.response.NGExecutionReport;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.NGExecutionReportStatus;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import retrofit2.Retrofit;

/**
 * Drives every client operation against a local HTTP server and compares the
 * request sent and the response objects returned with files in
 * {@code src/test/resources/golden/expected}. Regenerate them with
 * {@code mvn test -Dgolden.update=true}.
 */
class GoldenTest {
    private static final Path EXPECTED = Path.of("src/test/resources/golden/expected");
    private static final boolean UPDATE = Boolean.getBoolean("golden.update");
    private static final LocalDateTime FROM = LocalDateTime.of(2026, 1, 2, 3, 4, 5);
    private static final LocalDateTime TO = LocalDateTime.of(2026, 1, 3, 6, 7, 8);

    private static final ExchangeJurisdiction JURISDICTION = ExchangeJurisdiction.INTERNATIONAL;
    private static Map<String, Retrofit> retrofitCache;
    private static final List<String> routedKeys = new ArrayList<>();
    private static HttpServer server;
    private static String baseUrl;
    private static final List<String> requests = new CopyOnWriteArrayList<>();
    private static volatile int status;
    private static volatile byte[] body;
    private static volatile String contentType;

    @FunctionalInterface
    interface Op {
        Object call(BetfairAPINGClient client) throws Exception;
    }

    @BeforeAll
    static void startServer() throws IOException, ReflectiveOperationException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", ex -> {
            String sent = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            requests.add(ex.getRequestMethod() + " " + ex.getRequestURI()
                    + "\nX-Application: " + ex.getRequestHeaders().getFirst("X-Application")
                    + "\nX-Authentication: " + ex.getRequestHeaders().getFirst("X-Authentication")
                    + "\n" + canonical(sent));
            ex.getResponseHeaders().set("Content-Type", contentType);
            ex.sendResponseHeaders(status, body.length == 0 ? -1 : body.length);
            ex.getResponseBody().write(body);
            ex.close();
        });
        server.start();
        baseUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
        routeToLocalServer();
    }

    @AfterAll
    static void stopServer() {
        routedKeys.forEach(retrofitCache::remove);
        server.stop(0);
    }

    // The engine has no switch for its endpoints, by design. It caches one Retrofit per endpoint, so
    // the test puts there, for the endpoints of the client below, Retrofits that call the local server.
    @SuppressWarnings("unchecked")
    private static void routeToLocalServer() throws ReflectiveOperationException {
        Field cache = SuperService.class.getDeclaredField("retrofitCache");
        cache.setAccessible(true);
        retrofitCache = (Map<String, Retrofit>) cache.get(null);
        Retrofit local = new SuperService() { }.getRetrofit(baseUrl);
        for (String endpoint : List.of(JURISDICTION.getExchangeAPIEndPoint(), JURISDICTION.getKeepAliveEndPoint(),
                JURISDICTION.getLogoutEndPoint())) {
            retrofitCache.put(endpoint, local);
            routedKeys.add(endpoint);
        }
    }

    /** A client of the jurisdiction whose endpoints go to the local server. */
    private static BetfairAPINGClient localClient() {
        return new BetfairAPINGClient(JURISDICTION, "app-key", "session-token");
    }

    @Test
    void listEvents() throws Exception {
        check("listEvents", "listEvents.json", 200, c -> c.listEvents(withFilter(new NGListEventsRequest())));
    }

    @Test
    void listEventsEmptyRequest() throws Exception {
        check("listEvents-emptyRequest", "listEvents.json", 200, c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void listEventsEmptyFilter() throws Exception {
        NGListEventsRequest r = new NGListEventsRequest();
        r.setFilter(new NGMarketFilter());
        check("listEvents-emptyFilter", "listEvents.json", 200, c -> c.listEvents(r));
    }

    @Test
    void listEventTypes() throws Exception {
        NGListEventTypesRequest r = new NGListEventTypesRequest();
        r.setFilter(fullFilter());
        r.setLocale("en");
        check("listEventTypes", "listEventTypes.json", 200, c -> c.listEventTypes(r));
    }

    @Test
    void listCompetitions() throws Exception {
        NGListCompetitionsRequest r = new NGListCompetitionsRequest();
        r.setFilter(fullFilter());
        r.setLocale("en");
        check("listCompetitions", "listCompetitions.json", 200, c -> c.listCompetitions(r));
    }

    @Test
    void listMarketTypes() throws Exception {
        NGListMarketTypesRequest r = new NGListMarketTypesRequest();
        r.setFilter(fullFilter());
        r.setLocale("en");
        check("listMarketTypes", "listMarketTypes.json", 200, c -> c.listMarketTypes(r));
    }

    @Test
    void listCountries() throws Exception {
        NGListCountriesRequest r = new NGListCountriesRequest();
        r.setFilter(fullFilter());
        r.setLocale("en");
        check("listCountries", "listCountries.json", 200, c -> c.listCountries(r));
    }

    @Test
    void listTimeRanges() throws Exception {
        NGListTimeRangesRequest r = new NGListTimeRangesRequest();
        r.setFilter(fullFilter());
        r.setGranularity(NGTimeGranularity.HOURS);
        check("listTimeRanges", "listTimeRanges.json", 200, c -> c.listTimeRanges(r));
    }

    @Test
    void listVenues() throws Exception {
        NGListVenuesRequest r = new NGListVenuesRequest();
        r.setFilter(fullFilter());
        r.setLocale("en");
        check("listVenues", "listVenues.json", 200, c -> c.listVenues(r));
    }

    @Test
    void listMarketCatalogue() throws Exception {
        NGListMarketCatalogueRequest r = new NGListMarketCatalogueRequest();
        r.setLocale("en");
        r.setFilter(fullFilter());
        for (NGMarketProjection p : NGMarketProjection.values()) {
            r.addMarketProjection(p);
        }
        r.setSort(NGMarketSort.FIRST_TO_START);
        r.setMaxResults(100);
        check("listMarketCatalogue", "listMarketCatalogue-full.json", 200, c -> c.listMarketCatalogue(r));
    }

    @Test
    void listMarketCatalogueSparse() throws Exception {
        check("listMarketCatalogue-sparse", "listMarketCatalogue-sparse.json", 200,
                c -> c.listMarketCatalogue(new NGListMarketCatalogueRequest()));
    }

    @Test
    void listMarketCatalogueEmptyDescription() throws Exception {
        check("edge-listMarketCatalogue-emptyDescription", "listMarketCatalogue-emptyDescription.json", 200,
                c -> c.listMarketCatalogue(new NGListMarketCatalogueRequest()));
    }

    @Test
    void eventsHierarchy() throws Exception {
        check("eventsHierarchy", "eventsHierarchy.json", 200, c -> c.getBetfairEventsHierarchy("pt"));
    }

    @Test
    void eventsHierarchyUnsupportedLocale() throws Exception {
        check("eventsHierarchy-unsupportedLocale", "navigationInvalidInput.json", 400, c -> c.getBetfairEventsHierarchy("uk"));
    }

    @Test
    void eventsHierarchyBritishEnglish() throws Exception {
        check("eventsHierarchy-enGB", "eventsHierarchy.json", 200, c -> c.getBetfairEventsHierarchy("en_GB"));
    }

    @Test
    void listRaceDetails() throws Exception {
        NGListRaceDetailsRequest r = new NGListRaceDetailsRequest();
        r.addMeetingId("28012345");
        r.addRaceId("28012345.1430");
        check("listRaceDetails", "listRaceDetails.json", 200, c -> c.listRaceDetails(r));
    }

    @Test
    void listMarketBook() throws Exception {
        NGListMarketBookRequest r = new NGListMarketBookRequest();
        r.addMarketId("1.234567890");
        r.addMarketId("2.123456");
        r.addCustomerStrategyRef("strat1");
        r.setLocale("en");
        r.setCurrencyCode("GBP");
        r.setOrderProjection(NGOrderProjection.ALL);
        r.setMatchProjection(NGMatchProjection.ROLLED_UP_BY_PRICE);
        r.setIncludeOverallPosition(false);
        r.setPartitionMatchedByStrategyRef(true);
        r.setMatchedSince(FROM);
        r.addBetId("321000000001");
        r.addBetId("321000000002");
        NGPriceProjection pp = new NGPriceProjection();
        pp.addPriceData(NGPriceData.EX_BEST_OFFERS);
        pp.addPriceData(NGPriceData.SP_TRADED);
        NGExBestOffersOverrides ov = new NGExBestOffersOverrides();
        ov.setBestPricesDepth(3);
        ov.setRollupModel(NGRollupModel.STAKE);
        ov.setRollupLimit(2);
        ov.setRollupLiabilityThreshold(10.5);
        ov.setRollupLiabilityFactor(4);
        pp.setExBestOffersOverrides(ov);
        pp.setVirtualise(true);
        pp.setRolloverStakes(false);
        r.setPriceProjection(pp);
        check("listMarketBook", "listMarketBook-full.json", 200, c -> c.listMarketBook(r));
    }

    @Test
    void listMarketBookSparse() throws Exception {
        NGListMarketBookRequest r = new NGListMarketBookRequest();
        r.addMarketId("1.3");
        check("listMarketBook-sparse", "listMarketBook-sparse.json", 200, c -> c.listMarketBook(r));
    }

    @Test
    void listRunnerBook() throws Exception {
        NGListRunnerBookRequest r = new NGListRunnerBookRequest();
        r.setMarketId("1.234567890");
        r.setSelectionId(47972L);
        r.setHandicap(-1.5);
        r.addCustomerStrategyRef("strat1");
        r.setLocale("en");
        r.setCurrencyCode("GBP");
        r.setOrderProjection(NGOrderProjection.EXECUTABLE);
        r.setMatchProjection(NGMatchProjection.NO_ROLLUP);
        r.setIncludeOverallPosition(true);
        r.setPartitionMatchedByStrategyRef(false);
        r.setMatchedSince(FROM);
        r.addBetId("321000000001");
        r.addBetId("321000000001"); // betIds is a Set in the reference: sent once
        NGPriceProjection pp = new NGPriceProjection();
        pp.addPriceData(NGPriceData.EX_TRADED);
        r.setPriceProjection(pp);
        check("listRunnerBook", "listMarketBook-sparse.json", 200, c -> c.listRunnerBook(r));
    }

    @Test
    void listRunnerBookMinimal() throws Exception {
        NGListRunnerBookRequest r = new NGListRunnerBookRequest();
        r.setMarketId("1.3");
        r.setSelectionId(47972L);
        check("listRunnerBook-minimal", "listMarketBook-sparse.json", 200, c -> c.listRunnerBook(r));
    }

    @Test
    void listMarketBookUnknownEnum() throws Exception {
        NGListMarketBookRequest r = new NGListMarketBookRequest();
        r.addMarketId("1.234567890");
        check("listMarketBook-unknownEnum", "unknownEnum.json", 200, c -> c.listMarketBook(r));
    }

    @Test
    void listMarketProfitAndLoss() throws Exception {
        NGListMarketProfitAndLossRequest r = new NGListMarketProfitAndLossRequest();
        r.addMarketId("1.234567890");
        r.addMarketId("1.2");
        r.setIncludeSettledBets(true);
        r.setIncludeBspBets(true);
        r.setNetOfCommission(true);
        check("listMarketProfitAndLoss", "listMarketProfitAndLoss.json", 200, c -> c.listMarketProfitAndLoss(r));
    }

    @Test
    void listCurrentOrders() throws Exception {
        NGListCurrentOrdersRequest r = new NGListCurrentOrdersRequest();
        r.setIncludeSourceId(true);
        r.setIncludeItemDescription(true);
        r.addCustomerStrategyRef("strat1");
        r.addCustomerOrderRef("ord1");
        r.setFromRecord(10);
        r.setRecordCount(100);
        r.addBetId("321000000001");
        r.addMarketId("1.234567890");
        r.setOrderProjection(NGOrderProjection.EXECUTABLE);
        r.setDateRange(new NGTimeRange(FROM, TO));
        r.setOrderBy(NGOrderBy.BY_PLACE_TIME);
        r.setSortDir(NGSortDir.LATEST_TO_EARLIEST);
        check("listCurrentOrders", "listCurrentOrders-full.json", 200, c -> c.listCurrentOrders(r));
    }

    @Test
    void listCurrentOrdersEmpty() throws Exception {
        check("listCurrentOrders-empty", "listCurrentOrders-empty.json", 200,
                c -> c.listCurrentOrders(new NGListCurrentOrdersRequest()));
    }

    @Test
    void listClearedOrders() throws Exception {
        NGListClearedOrdersRequest r = new NGListClearedOrdersRequest();
        r.setIncludeSourceId(true);
        r.setLocale("en");
        r.setGroupBy(NGGroupBy.BET);
        r.setSide(NGSide.LAY);
        r.addBetId("321000000001");
        r.addRunnerId(new NGRunnerId("1.234567890", 47972L, 0.5));
        r.addMarketId("1.234567890");
        r.addEventId("29512345");
        r.addEventTypeId("7");
        r.setFromRecord(5);
        r.setRecordCount(50);
        r.setSettledDateRange(new NGTimeRange(FROM, TO));
        r.setBetStatus(NGBetStatus.SETTLED);
        r.setIncludeItemDescription(true);
        r.addCustomerOrderRef("ord1");
        r.addCustomerStrategyRef("strat1");
        r.addCustomerStrategyRef("strat2");
        check("listClearedOrders", "listClearedOrders-full.json", 200, c -> c.listClearedOrders(r));
    }

    @Test
    void listClearedOrdersGrouped() throws Exception {
        NGListClearedOrdersRequest r = new NGListClearedOrdersRequest();
        r.setGroupBy(NGGroupBy.MARKET);
        r.setBetStatus(NGBetStatus.SETTLED);
        check("listClearedOrders-grouped", "listClearedOrders-grouped.json", 200, c -> c.listClearedOrders(r));
    }

    @Test
    void placeOrders() throws Exception {
        check("placeOrders", "placeOrders.json", 200, c -> c.placeOrders(placeRequest()));
    }

    @Test
    void placeOrdersBetTarget() throws Exception {
        NGPlaceOrdersRequest r = new NGPlaceOrdersRequest("1.234567890");
        NGPlaceInstruction i = new NGPlaceInstruction(NGOrderType.LIMIT, 47972L, 0.0, NGSide.BACK);
        NGLimitOrder order = new NGLimitOrder(NGBetTargetType.PAYOUT, 25.0, 2.5);
        order.setPersistenceType(NGPersistenceType.LAPSE);
        i.setLimitOrder(order);
        r.addInstruction(i);
        check("placeOrders-betTarget", "placeOrders.json", 200, c -> c.placeOrders(r));
    }

    @Test
    void placeOrdersFailure() throws Exception {
        check("placeOrders-failure", "placeOrders-failure.json", 200, c -> c.placeOrders(placeRequest()));
    }

    @Test
    void cancelOrders() throws Exception {
        NGCancelOrdersRequest r = new NGCancelOrdersRequest("1.234567890");
        r.setCustomerRef("c1");
        r.addInstruction(new NGCancelInstruction("321000000001", 2.5));
        r.addInstruction(new NGCancelInstruction("321000000002"));
        check("cancelOrders", "cancelOrders.json", 200, c -> c.cancelOrders(r));
    }

    @Test
    void cancelAllOrdersInMarket() throws Exception {
        check("cancelOrders-all", "cancelOrders.json", 200, c -> c.cancelOrders(new NGCancelOrdersRequest("1.234567890")));
    }

    @Test
    void replaceOrders() throws Exception {
        NGReplaceOrdersRequest r = new NGReplaceOrdersRequest("1.234567890");
        r.setCustomerRef("r1");
        r.setMarketVersion(4567890123L);
        r.setAsync(true);
        r.addInstruction(new NGReplaceInstruction("321000000001", 3.5));
        check("replaceOrders", "replaceOrders.json", 200, c -> c.replaceOrders(r));
    }

    @Test
    void updateOrders() throws Exception {
        NGUpdateOrdersRequest r = new NGUpdateOrdersRequest("1.234567890");
        r.setCustomerRef("u1");
        r.addInstruction(new NGUpdateInstruction("321000000001", NGPersistenceType.PERSIST));
        r.addInstruction(new NGUpdateInstruction("321000000002", NGPersistenceType.LAPSE));
        check("updateOrders", "updateOrders.json", 200, c -> c.updateOrders(r));
    }

    @Test
    void tooManyInstructionsReportIsReturnedAsIs() throws Exception {
        check("placeOrders-tooManyInstructions", "tooManyInstructions.json", 200, c -> c.placeOrders(placeRequest()));
    }

    @Test
    void placeOrdersAboveTheLimitGoesInOneCall() throws Exception {
        NGPlaceOrdersRequest r = new NGPlaceOrdersRequest("1.234567890");
        for (int i = 0; i < 250; i++) {
            NGPlaceInstruction p = new NGPlaceInstruction(NGOrderType.LIMIT, 47972L + i, 0.0, NGSide.BACK);
            p.setLimitOrder(new NGLimitOrder(2.0, 2.5));
            r.addInstruction(p);
        }
        NGExecutionReport report = sendOnce(c -> c.placeOrders(r));
        assertSentOnce("\"selectionId\":", 250, report);
    }

    @Test
    void cancelOrdersAboveTheLimitGoesInOneCall() throws Exception {
        NGCancelOrdersRequest r = new NGCancelOrdersRequest("1.234567890");
        for (int i = 0; i < 61; i++) {
            r.addInstruction(new NGCancelInstruction("321000000000" + i));
        }
        NGExecutionReport report = sendOnce(c -> c.cancelOrders(r));
        assertSentOnce("\"betId\":", 61, report);
    }

    @Test
    void replaceOrdersAboveTheLimitGoesInOneCall() throws Exception {
        NGReplaceOrdersRequest r = new NGReplaceOrdersRequest("1.234567890");
        for (int i = 0; i < 61; i++) {
            r.addInstruction(new NGReplaceInstruction("321000000000" + i, 3.0));
        }
        NGExecutionReport report = sendOnce(c -> c.replaceOrders(r));
        assertSentOnce("\"newPrice\":", 61, report);
    }

    @Test
    void updateOrdersAboveTheLimitGoesInOneCall() throws Exception {
        NGUpdateOrdersRequest r = new NGUpdateOrdersRequest("1.234567890");
        for (int i = 0; i < 61; i++) {
            r.addInstruction(new NGUpdateInstruction("321000000000" + i, NGPersistenceType.PERSIST));
        }
        NGExecutionReport report = sendOnce(c -> c.updateOrders(r));
        assertSentOnce("\"newPersistenceType\":", 61, report);
    }

    private NGExecutionReport sendOnce(Op op) throws Exception {
        requests.clear();
        status = 200;
        try (InputStream in = GoldenTest.class.getResourceAsStream("/golden/fixtures/tooManyInstructions.json")) {
            body = in.readAllBytes();
        }
        return (NGExecutionReport) op.call(localClient());
    }

    private static void assertSentOnce(String instructionKey, int instructions, NGExecutionReport report) {
        assertEquals(1, requests.size(), "HTTP calls");
        assertEquals(instructions, requests.get(0).split(instructionKey, -1).length - 1, "instructions sent");
        assertEquals(NGExecutionReportStatus.FAILURE, report.getStatus());
        assertEquals("TOO_MANY_INSTRUCTIONS", report.getErrorCode());
    }

    @Test
    void getAccountFunds() throws Exception {
        check("getAccountFunds", "getAccountFunds.json", 200, c -> c.getAccountFunds(new NGGetAccountFundsRequest()));
    }

    @Test
    void getAccountDetails() throws Exception {
        check("getAccountDetails", "getAccountDetails.json", 200, c -> c.getAccountDetails(new NGGetAccountDetailsRequest()));
    }

    @Test
    void getAccountStatement() throws Exception {
        NGGetAccountStatementRequest r = new NGGetAccountStatementRequest();
        r.setLocale("en");
        r.setRecordCount(100);
        r.setFromRecord(10);
        r.setWallet(NGWallet.UK);
        r.setIncludeItem(NGIncludeItem.EXCHANGE);
        r.setItemDateRange(new NGTimeRange(FROM, TO));
        check("getAccountStatement", "getAccountStatement.json", 200, c -> c.getAccountStatement(r));
    }

    @Test
    void getDeveloperAppKeys() throws Exception {
        check("getDeveloperAppKeys", "getDeveloperAppKeys.json", 200, BetfairAPINGClient::getDeveloperAppKeys);
    }

    @Test
    void createDeveloperAppKeys() throws Exception {
        NGCreateDeveloperAppKeysRequest r = new NGCreateDeveloperAppKeysRequest();
        r.setAppName("MyApp");
        check("createDeveloperAppKeys", "createDeveloperAppKeys.json", 200, c -> c.createDeveloperAppKeys(r));
    }

    @Test
    void listCurrencyRates() throws Exception {
        NGListCurrencyRatesRequest r = new NGListCurrencyRatesRequest();
        r.setFromCurrency("GBP");
        check("listCurrencyRates", "listCurrencyRates.json", 200, c -> c.listCurrencyRates(r));
    }

    @Test
    void logout() throws Exception {
        check("logout", "logout.json", 200, BetfairAPINGClient::logout);
    }

    @Test
    void keepAlive() throws Exception {
        check("keepAlive", "keepAlive.json", 200, c -> List.of(c.keepAlive(), c.getSessionToken()));
    }

    @Test
    void keepAliveFail() throws Exception {
        check("keepAlive-fail", "keepAlive-fail.json", 200, c -> List.of(c.keepAlive(), c.getSessionToken()));
    }

    @Test
    void getApplicationSubscriptionToken() throws Exception {
        NGGetApplicationSubscriptionTokenRequest r = new NGGetApplicationSubscriptionTokenRequest();
        r.setSubscriptionLength(12);
        r.setClientReference("client-ref");
        check("getApplicationSubscriptionToken", "quotedString.json", 200,
                c -> c.getApplicationSubscriptionToken(r, "vendor-session"));
    }

    @Test
    void getApplicationSubscriptionTokenOpenEnded() throws Exception {
        check("edge-getApplicationSubscriptionToken-openEnded", "quotedString.json", 200,
                c -> c.getApplicationSubscriptionToken(new NGGetApplicationSubscriptionTokenRequest(), "vendor-session"));
    }

    @Test
    void activateApplicationSubscription() throws Exception {
        NGActivateApplicationSubscriptionRequest r = new NGActivateApplicationSubscriptionRequest();
        r.setSubscriptionToken("sub-token-123");
        check("activateApplicationSubscription", "rawString.json", 200, c -> c.activateApplicationSubscription(r));
    }

    @Test
    void cancelApplicationSubscription() throws Exception {
        NGCancelApplicationSubscriptionRequest r = new NGCancelApplicationSubscriptionRequest();
        r.setSubscriptionToken("sub-token-123");
        check("cancelApplicationSubscription", "rawString.json", 200, c -> c.cancelApplicationSubscription(r));
    }

    @Test
    void updateApplicationSubscription() throws Exception {
        NGUpdateApplicationSubscriptionRequest r = new NGUpdateApplicationSubscriptionRequest();
        r.setVendorClientId("vendor-client-id");
        r.setSubscriptionLength(30);
        check("updateApplicationSubscription", "quotedString.json", 200, c -> c.updateApplicationSubscription(r));
    }

    @Test
    void updateApplicationSubscriptionNoLength() throws Exception {
        NGUpdateApplicationSubscriptionRequest r = new NGUpdateApplicationSubscriptionRequest();
        r.setVendorClientId("vendor-client-id");
        check("edge-updateApplicationSubscription-noLength", "quotedString.json", 200,
                c -> c.updateApplicationSubscription(r));
    }

    @Test
    void listApplicationSubscriptionTokens() throws Exception {
        NGListApplicationSubscriptionTokensRequest r = new NGListApplicationSubscriptionTokensRequest();
        r.setSubscriptionStatus(NGSubscriptionStatus.ALL);
        check("listApplicationSubscriptionTokens", "listApplicationSubscriptionTokens.json", 200,
                c -> c.listApplicationSubscriptionTokens(r));
    }

    @Test
    void getAffiliateRelation() throws Exception {
        NGGetAffiliateRelationRequest r = new NGGetAffiliateRelationRequest();
        r.addVendorClientId("client-1");
        r.addVendorClientId("client-2");
        r.addVendorClientId("bad");
        check("getAffiliateRelation", "getAffiliateRelation.json", 200, c -> c.getAffiliateRelation(r));
    }

    @Test
    void getVendorClientId() throws Exception {
        check("getVendorClientId", "quotedString.json", 200, BetfairAPINGClient::getVendorClientId);
    }

    @Test
    void getApplicationSubscriptionHistory() throws Exception {
        NGGetApplicationSubscriptionHistoryRequest r = new NGGetApplicationSubscriptionHistoryRequest();
        r.setVendorClientId("vendor-client-id");
        r.setApplicationKey("app-key-body");
        check("getApplicationSubscriptionHistory", "getApplicationSubscriptionHistory.json", 200,
                c -> c.getApplicationSubscriptionHistory(r));
    }

    @Test
    void listAccountSubscriptionTokens() throws Exception {
        check("listAccountSubscriptionTokens", "listAccountSubscriptionTokens.json", 200,
                BetfairAPINGClient::listAccountSubscriptionTokens);
    }

    @Test
    void apingError() throws Exception {
        check("error-aping", "apingError.json", 400, c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void accountError() throws Exception {
        check("error-account", "accountError.json", 400, c -> c.getAccountFunds(new NGGetAccountFundsRequest()));
    }

    @Test
    void htmlError() throws Exception {
        check("error-html", "errorHtml.html", 503, c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void htmlErrorByHtmlTag() throws Exception {
        check("error-htmlByTag", "errorHtmlNoDoctype.html", 502, c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void htmlErrorByContentType() throws Exception {
        check("error-htmlByContentType", "errorHtmlNoDoctype.html", 502, "text/html; charset=UTF-8",
                c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void plainTextError() throws Exception {
        check("error-plainText", "errorPlainText.txt", 503, c -> c.getAccountFunds(new NGGetAccountFundsRequest()));
    }

    @Test
    void emptyError() throws Exception {
        check("error-empty", "errorEmpty.txt", 503, c -> c.listEvents(new NGListEventsRequest()));
    }

    @Test
    void eventsHierarchyLenient() throws Exception {
        check("edge-eventsHierarchy-lenient", "eventsHierarchy-lenient.json", 200, c -> c.getBetfairEventsHierarchy("en"));
    }

    @Test
    void eventsHierarchyStrict() throws Exception {
        check("edge-eventsHierarchy-strict", "eventsHierarchy-strict.json", 200, c -> c.getBetfairEventsHierarchy("en"));
    }

    @Test
    void eventsHierarchyUnknownRootChild() throws Exception {
        check("edge-eventsHierarchy-unknownRootChild", "eventsHierarchy-unknownRootChild.json", 200,
                c -> c.getBetfairEventsHierarchy("en"));
    }

    @Test
    void currentOrderUnknownStatus() throws Exception {
        check("edge-listCurrentOrders-unknownStatus", "listCurrentOrders-unknownStatus.json", 200,
                c -> c.listCurrentOrders(new NGListCurrentOrdersRequest()));
    }

    @Test
    void currentOrderNoStatus() throws Exception {
        check("edge-listCurrentOrders-noStatus", "listCurrentOrders-noStatus.json", 200,
                c -> c.listCurrentOrders(new NGListCurrentOrdersRequest()));
    }

    @Test
    void currentOrderPaddedSide() throws Exception {
        check("edge-listCurrentOrders-paddedSide", "listCurrentOrders-paddedSide.json", 200,
                c -> c.listCurrentOrders(new NGListCurrentOrdersRequest()));
    }

    @Test
    void placeOrdersSparse() throws Exception {
        check("edge-placeOrders-sparse", "placeOrders-sparse.json", 200, c -> c.placeOrders(placeRequest()));
    }

    @Test
    void cancelOrdersSparse() throws Exception {
        check("edge-cancelOrders-sparse", "cancelOrders-sparse.json", 200, c -> c.cancelOrders(new NGCancelOrdersRequest("1.234567890")));
    }

    @Test
    void replaceOrdersNoCancelReport() throws Exception {
        NGReplaceOrdersRequest r = new NGReplaceOrdersRequest("1.234567890");
        r.addInstruction(new NGReplaceInstruction("321000000001", 3.5));
        check("edge-replaceOrders-noCancelReport", "replaceOrders-noCancelReport.json", 200, c -> c.replaceOrders(r));
    }

    @Test
    void updateOrdersNoInstruction() throws Exception {
        NGUpdateOrdersRequest r = new NGUpdateOrdersRequest("1.234567890");
        r.addInstruction(new NGUpdateInstruction("321000000001", NGPersistenceType.PERSIST));
        check("edge-updateOrders-noInstruction", "updateOrders-noInstruction.json", 200, c -> c.updateOrders(r));
    }

    @Test
    void keepAliveNoStatus() throws Exception {
        check("edge-keepAlive-noStatus", "keepAlive-noStatus.json", 200, c -> List.of(c.keepAlive(), c.getSessionToken()));
    }

    @Test
    void logoutNoStatus() throws Exception {
        check("edge-logout-noStatus", "logout-noStatus.json", 200, BetfairAPINGClient::logout);
    }

    @Test
    void raceDetailsBadNumbers() throws Exception {
        check("edge-raceDetails-badNumbers", "raceDetails-badNumbers.json", 200, c -> c.listRaceDetails(new NGListRaceDetailsRequest()));
    }

    private static NGMarketFilter fullFilter() {
        NGMarketFilter f = new NGMarketFilter();
        f.addExchangeId("1");
        f.addEventTypeId("7");
        f.addEventTypeId("4339");
        f.addEventId("29512345");
        f.addCompetitionId("10932509");
        f.addMarketId("1.234567890");
        f.addMarketId("2.345");
        f.addVenue("Ascot");
        f.addMarketBettingType(NGMarketBettingType.ODDS);
        f.addMarketCountry("GB");
        f.addMarketTypeCode("WIN");
        f.addWithOrders(NGOrderStatus.EXECUTABLE);
        f.addRaceType("Flat");
        f.addRaceType("Hurdle");
        f.addBetDelayModel("PASSIVE");
        f.setTextQuery("ascot");
        f.setBspOnly(true);
        f.setTurnInPlayEnabled(false);
        f.setInPlayOnly(true);
        f.setMarketStartTime(new NGTimeRange(FROM, TO));
        return f;
    }

    private static NGListEventsRequest withFilter(NGListEventsRequest r) {
        r.setFilter(fullFilter());
        r.setLocale("en");
        return r;
    }

    private static NGPlaceOrdersRequest placeRequest() {
        NGPlaceOrdersRequest r = new NGPlaceOrdersRequest("1.234567890");
        r.setCustomerRef("ref1");
        r.setCustomerStrategyRef("strat1");
        r.setMarketVersion(4567890123L);
        r.setAsync(true);

        NGPlaceInstruction limit = new NGPlaceInstruction(NGOrderType.LIMIT, 47972L, 0.0, NGSide.BACK);
        NGLimitOrder lo = new NGLimitOrder(10.0, 2.5, NGPersistenceType.PERSIST);
        lo.setTimeInForce(NGTimeInForce.FILL_OR_KILL);
        lo.setMinFillSize(2.0);
        limit.setLimitOrder(lo);
        limit.setCustomerOrderRef("ord1");
        r.addInstruction(limit);

        NGPlaceInstruction loc = new NGPlaceInstruction(NGOrderType.LIMIT_ON_CLOSE, 58805L, -0.5, NGSide.LAY);
        loc.setLimitOnCloseOrder(new NGLimitOnCloseOrder(3.0, 20.0));
        r.addInstruction(loc);

        NGPlaceInstruction moc = new NGPlaceInstruction(NGOrderType.MARKET_ON_CLOSE, 58806L, 0.0, NGSide.BACK);
        moc.setMarketOnCloseOrder(new NGMarketOnCloseOrder(15.0));
        r.addInstruction(moc);
        return r;
    }

    private void check(String name, String fixture, int httpStatus, Op op) throws IOException {
        check(name, fixture, httpStatus, "application/json", op);
    }

    private void check(String name, String fixture, int httpStatus, String type, Op op) throws IOException {
        requests.clear();
        status = httpStatus;
        contentType = type;
        try (InputStream in = GoldenTest.class.getResourceAsStream("/golden/fixtures/" + fixture)) {
            body = in.readAllBytes();
        }
        String result;
        try {
            result = Snapshot.of(op.call(localClient()));
        } catch (Exception e) {
            result = "!" + e.getClass().getName() + " " + Snapshot.of(e);
        }
        String actual = String.join("\n", requests) + "\n== response\n" + result;
        Path file = EXPECTED.resolve(name + ".txt");
        if (UPDATE) {
            Files.writeString(file, actual);
        } else {
            assertEquals(Files.readString(file), actual, name);
        }
    }

    /** Sorted keys, so field order in the Java types does not matter; values keep their JSON type. */
    private static String canonical(String text) {
        if (text.isEmpty()) {
            return "<empty>";
        }
        try {
            return sortKeys(JsonParser.parseString(text)).toString();
        } catch (RuntimeException notJson) {
            return text;
        }
    }

    private static JsonElement sortKeys(JsonElement e) {
        if (e.isJsonObject()) {
            Map<String, JsonElement> sorted = new TreeMap<>(e.getAsJsonObject().asMap());
            JsonObject o = new JsonObject();
            sorted.forEach((k, v) -> o.add(k, sortKeys(v)));
            return o;
        }
        if (e.isJsonArray()) {
            JsonArray a = new JsonArray();
            e.getAsJsonArray().forEach(v -> a.add(sortKeys(v)));
            return a;
        }
        return e;
    }
}
