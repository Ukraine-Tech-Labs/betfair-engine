// SPDX-FileCopyrightText: 2012-2027 Ukraine Tech Labs LLC
// SPDX-License-Identifier: LGPL-3.0-only

package com.ukrainetechlabs.betfair.engine.exchange.ng.types;

import static com.ukrainetechlabs.betfair.engine.exchange.ng.types.EngineJson.read;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListClearedOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGListMarketBookRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGPlaceOrdersRequest;
import com.ukrainetechlabs.betfair.engine.exchange.ng.types.request.NGReplaceOrdersRequest;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

/**
 * Field names and shapes as the Betfair API-NG reference gives them. The JSON here is written from
 * the reference, not from the engine, so a wrong field name in the engine fails a test.
 */
class BetfairFieldsTest {

    private static JsonObject write(Object value) {
        return JsonParser.parseString(EngineJson.GSON.toJson(value)).getAsJsonObject();
    }

    @Test
    void runnerMatchesAreReadFromTheMatchesKey() {
        NGRunner runner = read("{'selectionId':47972,'handicap':0.0,'status':'ACTIVE',"
                + "'matches':[{'side':'BACK','price':2.5,'size':10.0}]}", NGRunner.class);
        assertEquals(1, runner.getMatches().size());
        assertEquals(2.5, runner.getMatches().get(0).getPrice());
        assertEquals(10.0, runner.getMatches().get(0).getSize());
    }

    @Test
    void runnerMatchesByStrategyAreRead() {
        NGRunner runner = read("{'selectionId':47972,'handicap':0.0,'status':'ACTIVE',"
                + "'matchesByStrategy':{'strat1':{'matches':[{'side':'LAY','price':3.0,'size':4.0}]}}}",
                NGRunner.class);
        NGMatch match = runner.getMatchesByStrategy().get("strat1").getMatches().get(0);
        assertEquals(NGSide.LAY, match.getSide());
        assertEquals(4.0, match.getSize());
    }

    @Test
    void runnerWithoutMatchesByStrategyHasNone() {
        NGRunner runner = read("{'selectionId':47972,'handicap':0.0,'status':'ACTIVE'}", NGRunner.class);
        assertTrue(runner.getMatchesByStrategy().isEmpty());
    }

    @Test
    void marketBookKeyLineAndBetDelayModelsAreRead() {
        NGMarketBook book = read("{'marketId':'1.234567890','status':'OPEN',"
                + "'keyLineDescription':{'keyLine':[{'selectionId':47972,'handicap':-0.5}]},"
                + "'betDelayModels':['PASSIVE','NO_SUCH_MODEL','DYNAMIC']}", NGMarketBook.class);
        NGKeyLineSelection selection = book.getKeyLineDescription().getKeyLine().get(0);
        assertEquals(47972L, selection.getSelectionId());
        assertEquals(-0.5, selection.getHandicap());
        assertEquals(List.of(NGBetDelayModel.PASSIVE, NGBetDelayModel.DYNAMIC), book.getBetDelayModels());
    }

    // MarketDescription.betDelayModels is a Set<String>, unlike MarketBook's List<BetDelayModel>

    @Test
    void marketDescriptionBetDelayModelsAreASet() {
        NGMarketDescription description = read("{'betDelayModels':['PASSIVE','DYNAMIC','PASSIVE']}",
                NGMarketDescription.class);
        assertEquals(List.of("PASSIVE", "DYNAMIC"), List.copyOf(description.getBetDelayModels()));
    }

    @Test
    void limitOrderWithBetTargetSendsTheTargetAndNoSize() {
        JsonObject json = write(new NGLimitOrder(NGBetTargetType.PAYOUT, 20.0, 3.0));
        assertEquals("PAYOUT", json.get("betTargetType").getAsString());
        assertEquals(20.0, json.get("betTargetSize").getAsDouble());
        assertEquals(3.0, json.get("price").getAsDouble());
        assertFalse(json.has("size"));
    }

    @Test
    void limitOrderWithSizeSendsNoBetTarget() {
        JsonObject json = write(new NGLimitOrder(10.0, 3.0, NGPersistenceType.LAPSE));
        assertEquals(10.0, json.get("size").getAsDouble());
        assertFalse(json.has("betTargetType"));
        assertFalse(json.has("betTargetSize"));
    }

    @Test
    void marketFilterSendsRaceTypesAndBetDelayModels() {
        NGMarketFilter filter = new NGMarketFilter();
        filter.addRaceType("Hurdle");
        filter.addBetDelayModel("DYNAMIC");
        JsonObject json = write(filter);
        assertEquals("[\"Hurdle\"]", json.get("raceTypes").toString());
        assertEquals("[\"DYNAMIC\"]", json.get("betDelayModels").toString());
    }

    @Test
    void emptyMarketFilterSendsNeither() {
        JsonObject json = write(new NGMarketFilter());
        assertFalse(json.has("raceTypes"));
        assertFalse(json.has("betDelayModels"));
    }

    @Test
    void listMarketBookSendsItsOptionalParameters() {
        NGListMarketBookRequest request = new NGListMarketBookRequest();
        request.addBetId("321000000001");
        request.setMatchedSince(LocalDateTime.ofInstant(Instant.parse("2026-01-02T01:04:05Z"), ZoneId.systemDefault()));
        request.setIncludeOverallPosition(false);
        request.setPartitionMatchedByStrategyRef(true);
        JsonObject json = write(request);
        assertEquals("[\"321000000001\"]", json.get("betIds").toString());
        assertEquals("2026-01-02T01:04:05Z", json.get("matchedSince").getAsString());
        assertFalse(json.get("includeOverallPosition").getAsBoolean());
        assertEquals(true, json.get("partitionMatchedByStrategyRef").getAsBoolean());
    }

    @Test
    void listMarketBookLeavesUnsetParametersToBetfair() {
        JsonObject json = write(new NGListMarketBookRequest());
        assertFalse(json.has("betIds"));
        assertFalse(json.has("matchedSince"));
        assertFalse(json.has("includeOverallPosition"));
        assertFalse(json.has("partitionMatchedByStrategyRef"));
    }

    @Test
    void listClearedOrdersSendsOrderAndStrategyRefs() {
        NGListClearedOrdersRequest request = new NGListClearedOrdersRequest();
        request.addCustomerOrderRef("ord1");
        request.addCustomerStrategyRef("strat1");
        JsonObject json = write(request);
        assertEquals("[\"ord1\"]", json.get("customerOrderRefs").toString());
        assertEquals("[\"strat1\"]", json.get("customerStrategyRefs").toString());
    }

    @Test
    void placeOrdersSendsMarketVersionAndAsync() {
        NGPlaceOrdersRequest request = new NGPlaceOrdersRequest("1.234567890");
        request.setMarketVersion(4567890123L);
        request.setAsync(true);
        JsonObject json = write(request);
        assertEquals(4567890123L, json.getAsJsonObject("marketVersion").get("version").getAsLong());
        assertEquals(true, json.get("async").getAsBoolean());
    }

    @Test
    void replaceOrdersSendsMarketVersionAndAsync() {
        NGReplaceOrdersRequest request = new NGReplaceOrdersRequest("1.234567890");
        request.setMarketVersion(4567890123L);
        request.setAsync(true);
        JsonObject json = write(request);
        assertEquals(4567890123L, json.getAsJsonObject("marketVersion").get("version").getAsLong());
        assertEquals(true, json.get("async").getAsBoolean());
    }

    @Test
    void orderRequestsLeaveMarketVersionAndAsyncUnsetByDefault() {
        JsonObject place = write(new NGPlaceOrdersRequest("1.234567890"));
        JsonObject replace = write(new NGReplaceOrdersRequest("1.234567890"));
        assertFalse(place.has("marketVersion"));
        assertFalse(place.has("async"));
        assertFalse(replace.has("marketVersion"));
        assertFalse(replace.has("async"));
    }

    private static NGEventHierarchyRace race(String market) {
        NGEventHierarchyRoot root = read("{'type':'GROUP','name':'ROOT','id':'0','children':["
                + "{'type':'EVENT_TYPE','name':'Horse Racing','id':'7','children':["
                + "{'type':'RACE','name':'1300m 3yo','id':'27247020.1115','venue':'Ascot','countryCode':'GB',"
                + "'startTime':'2026-01-02T14:15:00.000Z','raceNumber':'R1','children':[" + market + "]}]}]}",
                NGEventHierarchyRoot.class);
        return (NGEventHierarchyRace) root.getChildren().get(0).getChildren().get(0);
    }

    @Test
    void navigationRaceNumberAndMarketExchangeIdAreRead() {
        NGEventHierarchyRace race = race("{'type':'MARKET','name':'Win','id':'2.123456','exchangeId':'2',"
                + "'marketType':'WIN','marketStartTime':'2026-01-02T14:15:00.000Z','numberOfWinners':'1'}");
        assertEquals("R1", race.getRaceNumber());
        assertEquals("2", ((NGEventHierarchyMarket) race.getChildren().get(0)).getExchangeId());
    }

    @Test
    void navigationMarketWithoutExchangeIdHasNone() {
        NGEventHierarchyRace race = race("{'type':'MARKET','name':'Win','id':'1.234567890',"
                + "'marketType':'WIN','marketStartTime':'2026-01-02T14:15:00.000Z','numberOfWinners':'1'}");
        NGEventHierarchyMarket market = (NGEventHierarchyMarket) race.getChildren().get(0);
        assertEquals("1.234567890", market.getId());
        assertNull(market.getExchangeId());
    }

    @Test
    void legacyDataEnumsAreRead() {
        NGStatementItem item = read("{'amount':-1.0,'legacyData':{'winLose':'RESULT_FIX','marketType':'O'}}",
                NGStatementItem.class);
        assertEquals(NGWinLose.RESULT_FIX, item.getLegacyData().getWinLose());
        assertEquals(NGMarketType.O, item.getLegacyData().getMarketType());
    }
}
